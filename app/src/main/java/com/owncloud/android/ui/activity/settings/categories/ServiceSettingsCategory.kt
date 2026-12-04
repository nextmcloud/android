/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.ui.activity.settings.categories

import androidx.preference.PreferenceFragmentCompat
import com.nextcloud.utils.LinkHelper
import com.owncloud.android.R
import com.owncloud.android.ui.activity.settings.util.findThemedCategory
import com.owncloud.android.ui.activity.settings.util.findThemedPreference
import com.owncloud.android.ui.activity.settings.util.setOnClickAction
import com.owncloud.android.ui.activity.settings.util.startExternalSiteWebView
import com.owncloud.android.utils.theme.ViewThemeUtils

class ServiceSettingsCategory(
    private val fragment: PreferenceFragmentCompat,
    private val viewThemeUtils: ViewThemeUtils
) : SettingsCategory {

    private val activity = fragment.requireActivity()

    override fun setup() {
        fragment.findThemedCategory(CATEGORY_KEY, viewThemeUtils) ?: return

        setupPreferenceOpenWebView(HELP_KEY, R.string.url_help, R.string.prefs_help)
        setupPreferenceOpenWebView(DELETE_ACCOUNT_KEY, R.string.url_delete_account, R.string.prefs_delete_account)
        setupPreferenceOpenWebView(IMPRINT_KEY, R.string.url_imprint_nmc, R.string.prefs_imprint)

        fragment.findThemedPreference(RATING_KEY, viewThemeUtils)?.setOnClickAction {
            LinkHelper.openAppStore(activity.packageName, false, activity)
        }
    }

    private fun setupPreferenceOpenWebView(key: String, urlResId: Int, titleResId: Int) {
        fragment.findThemedPreference(key, viewThemeUtils)?.setOnClickAction {
            val url = activity.getString(urlResId)
            if (url.isNotEmpty()) {
                activity.startExternalSiteWebView(activity.getString(titleResId), url)
            }
        }
    }

    companion object {
        private const val CATEGORY_KEY = "service"
        private const val HELP_KEY = "help"
        private const val DELETE_ACCOUNT_KEY = "delete_account"
        private const val IMPRINT_KEY = "imprint"
        private const val RATING_KEY = "rating"
    }
}

