/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Alper Ozturk <alper.ozturk@nextcloud.com>
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.ui.activity.settings.util

import androidx.preference.Preference
import androidx.preference.PreferenceCategory
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.TwoStatePreference
import com.owncloud.android.utils.theme.ViewThemeUtils

fun PreferenceFragmentCompat.findThemedCategory(key: String, viewThemeUtils: ViewThemeUtils): PreferenceCategory? =
    findPreference<PreferenceCategory>(key)?.also(viewThemeUtils.files::themePreferenceCategory)

// NMC region start
fun PreferenceFragmentCompat.findThemedPreference(
    key: String,
    viewThemeUtils: ViewThemeUtils,
    title: String? = null
): Preference? =
    findPreference<Preference>(key)?.also { preference ->
        preference.applyTitleTheme(viewThemeUtils, title)
    }

fun PreferenceCategory.findThemedPreference(
    key: String,
    viewThemeUtils: ViewThemeUtils,
    title: String? = null
): Preference? =
    findPreference<Preference>(key)?.also { preference ->
        preference.applyTitleTheme(viewThemeUtils, title)
    }

fun PreferenceFragmentCompat.findThemedTwoStatePreference(
    key: String,
    viewThemeUtils: ViewThemeUtils,
    title: String? = null
): TwoStatePreference? =
    findPreference<TwoStatePreference>(key)?.also { preference ->
        preference.applyTitleTheme(viewThemeUtils, title)
    }

private fun Preference.applyTitleTheme(viewThemeUtils: ViewThemeUtils, explicitTitle: String?) {
    val titleToTheme = explicitTitle ?: title?.toString()?.takeIf(String::isNotBlank)
    if (titleToTheme != null) {
        viewThemeUtils.files.themePreference(this, titleToTheme)
    }
}
// NMC region end

fun Preference.setOnClickAction(action: () -> Unit) {
    onPreferenceClickListener = Preference.OnPreferenceClickListener {
        action()
        true
    }
}

fun <T : Preference> PreferenceCategory.bindOrRemove(preference: T?, isEnabled: Boolean, onClick: (T) -> Unit): T? {
    if (preference == null) return null

    if (!isEnabled) {
        removePreference(preference)
        return null
    }

    preference.setOnClickAction { onClick(preference) }

    return preference
}
