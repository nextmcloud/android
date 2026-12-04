/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package com.owncloud.android.ui.activity.settings.categories

import android.content.Intent
import android.webkit.URLUtil
import androidx.core.net.toUri
import androidx.preference.Preference
import androidx.preference.PreferenceCategory
import androidx.preference.PreferenceFragmentCompat
import com.nextcloud.client.utils.IntentUtil
import com.nmc.android.ui.PrivacySettingsInterface
import com.owncloud.android.R
import com.owncloud.android.lib.common.utils.Log_OC
import com.owncloud.android.ui.activity.settings.util.bindOrRemove
import com.owncloud.android.ui.activity.settings.util.findThemedCategory
import com.owncloud.android.ui.activity.settings.util.findThemedPreference
import com.owncloud.android.ui.activity.settings.util.setOnClickAction
import com.owncloud.android.ui.activity.settings.util.startExternalSiteWebView
import com.owncloud.android.utils.MimeTypeUtil
import com.owncloud.android.utils.theme.ViewThemeUtils

class DataPrivacySettingsCategory(
    private val fragment: PreferenceFragmentCompat,
    private val viewThemeUtils: ViewThemeUtils
) : SettingsCategory {

    private val activity = fragment.requireActivity()

    override fun setup() {
        val category = fragment.findThemedCategory(CATEGORY_KEY, viewThemeUtils) ?: return

        fragment.findThemedPreference(PRIVACY_SETTINGS_KEY, viewThemeUtils)?.setOnClickAction {
            // implementation and logic will be available in nmc/1878-privacy
            (activity as? PrivacySettingsInterface)?.openPrivacySettingsActivity(activity)
        }

        val privacyEnabled = URLUtil.isValidUrl(activity.getString(R.string.privacy_url))
        category.bindOrRemove(fragment.findThemedPreference(PRIVACY_POLICY_KEY, viewThemeUtils), privacyEnabled) {
            openPrivacyPolicy(category, it)
        }

        val sourceCodeEnabled = URLUtil.isValidUrl(activity.getString(R.string.sourcecode_url))
        category.bindOrRemove(fragment.findThemedPreference(SOURCE_CODE_KEY, viewThemeUtils), sourceCodeEnabled) {
            activity.startExternalSiteWebView(
                activity.getString(R.string.prefs_open_source),
                activity.getString(R.string.sourcecode_url)
            )
        }
    }

    private fun openPrivacyPolicy(category: PreferenceCategory, privacyPreference: Preference) {
        val privacyUrl = activity.getString(R.string.privacy_url).toUri()
        val fileName = privacyUrl.lastPathSegment
        if (fileName == null) {
            Log_OC.e(TAG, "Could not parse privacy policy url")
            category.removePreference(privacyPreference)
            return
        }

        if (MimeTypeUtil.isPDF(MimeTypeUtil.getBestMimeTypeByFilename(fileName))) {
            val intent = Intent(Intent.ACTION_VIEW, privacyUrl)
            IntentUtil.startIntentIfAppAvailable(intent, activity, R.string.no_pdf_app_available)
            return
        }

        activity.startExternalSiteWebView(activity.getString(R.string.privacy_policy), privacyUrl.toString())
    }

    companion object {
        private const val TAG = "DataPrivacySettingsCategory"
        private const val CATEGORY_KEY = "data_protection"
        private const val PRIVACY_SETTINGS_KEY = "privacy_settings"
        private const val PRIVACY_POLICY_KEY = "privacy_policy"
        private const val SOURCE_CODE_KEY = "sourcecode"
    }
}

