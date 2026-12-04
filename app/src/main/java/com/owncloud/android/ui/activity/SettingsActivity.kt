/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Alper Ozturk <alper.ozturk@nextcloud.com>
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.annotation.VisibleForTesting
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import com.nmc.android.ui.PrivacySettingsInterface
import androidx.fragment.app.commit
import com.nextcloud.client.di.Injectable
import com.nmc.android.ui.PrivacySettingsInterfaceImpl
import com.owncloud.android.R
import com.owncloud.android.ui.activity.settings.SettingsFragment
import com.owncloud.android.utils.theme.ViewThemeUtils
import javax.inject.Inject
import androidx.core.graphics.drawable.toDrawable

class SettingsActivity :
    AppCompatActivity(),
    Injectable {

    @Inject
    lateinit var viewThemeUtils: ViewThemeUtils

    /**
     * Things to note about both the branches.
     * 1. nmc/1921-settings branch:
     * --> interface won't be initialised
     * -->  calling of interface method will be done here
     * 2. nmc/1878-privacy
     * --> interface will be initialised
     * --> calling of interface method won't be done here
     */
    private var privacySettingsInterface: PrivacySettingsInterface? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setupActionBar()

        // NMC customization will be initialised in nmc/1878-privacy
        privacySettingsInterface = PrivacySettingsInterfaceImpl()

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                replace(android.R.id.content, SettingsFragment())
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()

        return true
    }

    @VisibleForTesting
    fun handleMnemonicRequest(data: Intent?) {
        val fragment = supportFragmentManager.findFragmentById(android.R.id.content) as? SettingsFragment ?: return

        fragment.handleMnemonicRequest(data)
    }

    private fun setupActionBar() {
        val actionBar = supportActionBar ?: return

        viewThemeUtils.platform.themeStatusBar(this)
        actionBar.setDisplayHomeAsUpEnabled(true)
        actionBar.setDisplayShowTitleEnabled(true)

        // custom color for back arrow for NMC
        viewThemeUtils.files.themeActionBar(this, actionBar, resources.getString(R.string.actionbar_settings))
        // required for NMC
        actionBar.setBackgroundDrawable(resources.getColor(R.color.bg_default, null).toDrawable())
    }
}
