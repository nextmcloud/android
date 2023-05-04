/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.ui.activity.settings.categories

import androidx.preference.PreferenceFragmentCompat
import com.nextcloud.client.account.User
import com.owncloud.android.ui.activity.settings.util.findThemedCategory
import com.owncloud.android.ui.activity.settings.util.findThemedPreference
import com.owncloud.android.utils.theme.ViewThemeUtils

class AccountInfoSettingsCategory(
    private val fragment: PreferenceFragmentCompat,
    private val user: User,
    private val viewThemeUtils: ViewThemeUtils
) : SettingsCategory {

    override fun setup() {
        fragment.findThemedCategory(CATEGORY_KEY, viewThemeUtils) ?: return

        fragment.findThemedPreference(USER_NAME_KEY, viewThemeUtils, user.toOwnCloudAccount().displayName)
    }

    companion object {
        private const val CATEGORY_KEY = "account_info"
        private const val USER_NAME_KEY = "user_name"
    }
}

