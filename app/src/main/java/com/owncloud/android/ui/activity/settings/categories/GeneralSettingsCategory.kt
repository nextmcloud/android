/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Alper Ozturk <alper.ozturk@nextcloud.com>
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.ui.activity.settings.categories

import androidx.core.content.edit
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.PreferenceManager
import com.nextcloud.client.account.User
import com.nextcloud.client.preferences.AppPreferences
import com.nextcloud.client.preferences.AppPreferencesImpl
import com.nextcloud.ui.dialog.chooseStorage.ChooseStorageLocationDialogFragment
import com.owncloud.android.MainApp
import com.owncloud.android.datastorage.DataStorageProvider
import com.owncloud.android.ui.activity.settings.storage.migration.StorageMigration
import com.owncloud.android.ui.activity.settings.storage.migration.model.StorageMigrationProgressListener
import com.owncloud.android.ui.activity.settings.util.findThemedCategory
import com.owncloud.android.ui.activity.settings.util.findThemedPreference
import com.owncloud.android.ui.activity.settings.util.setOnClickAction
import com.owncloud.android.ui.activity.settings.util.showIfAbsent
import com.owncloud.android.utils.theme.ViewThemeUtils
import kotlinx.coroutines.CoroutineScope

class GeneralSettingsCategory(
    private val fragment: PreferenceFragmentCompat,
    private val user: User,
    private val preferences: AppPreferences,
    private val viewThemeUtils: ViewThemeUtils,
    private val migrationScope: CoroutineScope
) : SettingsCategory,
    StorageMigrationProgressListener {

    private val activity = fragment.requireActivity()
    private val sharedPreferences = PreferenceManager.getDefaultSharedPreferences(activity.applicationContext)
    private var storagePath = readStoragePath()

    init {
        val fragmentManager = fragment.childFragmentManager

        fragmentManager.setFragmentResultListener(
            ChooseStorageLocationDialogFragment.REQUEST_KEY,
            fragment
        ) { _, result ->
            result.getString(ChooseStorageLocationDialogFragment.RESULT_STORAGE_PATH)?.let(::onStorageLocationSelected)
        }
    }

    override fun setup() {
        fragment.findThemedCategory(CATEGORY_KEY, viewThemeUtils)

        fragment.findThemedPreference(AppPreferencesImpl.DATA_STORAGE_LOCATION, viewThemeUtils)?.setOnClickAction {
            ChooseStorageLocationDialogFragment().showIfAbsent(
                fragment.childFragmentManager,
                ChooseStorageLocationDialogFragment.TAG
            )
        }
    }

    override fun onStorageMigrationFinished(storagePath: String, succeed: Boolean) {
        if (!succeed) return

        saveStoragePath(storagePath)
    }

    override fun onCancelMigration() = Unit

    private fun onStorageLocationSelected(newPath: String) {
        if (DataStorageProvider.instance.isSameLocation(storagePath, newPath)) return

        StorageMigration(activity, user, storagePath, newPath, viewThemeUtils, migrationScope, this).migrate()
    }

    private fun readStoragePath(): String {
        val defaultPath = activity.applicationContext.filesDir.absolutePath

        return sharedPreferences.getString(AppPreferencesImpl.STORAGE_PATH, defaultPath) ?: defaultPath
    }

    private fun saveStoragePath(newStoragePath: String) {
        storagePath = newStoragePath
        MainApp.setStoragePath(newStoragePath)

        sharedPreferences.edit { putString(AppPreferencesImpl.STORAGE_PATH, newStoragePath) }
    }

    companion object {
        private const val CATEGORY_KEY = "general"
    }
}
