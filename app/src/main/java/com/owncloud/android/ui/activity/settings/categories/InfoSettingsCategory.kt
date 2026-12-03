/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.ui.activity.settings.categories

import androidx.preference.PreferenceFragmentCompat
import com.owncloud.android.ui.activity.settings.util.findThemedCategory
import com.owncloud.android.utils.theme.ViewThemeUtils

class InfoSettingsCategory(
    private val fragment: PreferenceFragmentCompat,
    private val viewThemeUtils: ViewThemeUtils
) : SettingsCategory {

    override fun setup() {
        fragment.findThemedCategory(CATEGORY_KEY, viewThemeUtils)
    }

    companion object {
        private const val CATEGORY_KEY = "info"
    }
}

