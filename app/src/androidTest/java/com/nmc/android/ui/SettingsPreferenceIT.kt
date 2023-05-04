package com.nmc.android.ui

import androidx.preference.Preference
import androidx.preference.PreferenceCategory
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.owncloud.android.AbstractIT
import com.owncloud.android.R
import com.owncloud.android.ui.AppVersionPreference
import com.owncloud.android.ui.PreferenceCustomCategory
import com.owncloud.android.ui.ThemeableSwitchPreference
import com.owncloud.android.ui.activity.SettingsActivity
import com.owncloud.android.ui.activity.settings.SettingsFragment
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class SettingsPreferenceIT : AbstractIT() {

    @get:Rule
    val activityRule = ActivityScenarioRule(SettingsActivity::class.java)

    @Test
    fun verifyPreferenceSectionCustomClass() {
        withSettingsFragment { fragment ->
            val categoryKeys =
                listOf("account_info", "general", "details", "more", "data_protection", "service", "info")

            categoryKeys.forEach { key ->
                val category = fragment.findPreference<PreferenceCategory>(key)
                assertNotNull("Missing category: $key", category)
                assertEquals(PreferenceCustomCategory::class.java, category?.javaClass)
            }
        }
    }

    @Test
    fun verifySwitchPreferenceCustomClass() {
        withSettingsFragment { fragment ->
            val showHiddenFiles = fragment.findPreference<Preference>("show_hidden_files")
            assertNotNull(showHiddenFiles)
            assertEquals(ThemeableSwitchPreference::class.java, showHiddenFiles?.javaClass)
        }
    }

    @Test
    fun verifyAppVersionPreferenceCustomClass() {
        withSettingsFragment { fragment ->
            val aboutApp = fragment.findPreference<Preference>("about_app")
            assertNotNull(aboutApp)
            assertEquals(AppVersionPreference::class.java, aboutApp?.javaClass)
        }
    }

    @Test
    fun verifyPreferenceChildCustomLayout() {
        withSettingsFragment { fragment ->
            val preferenceKeys = listOf(
                "user_name",
                "data_storage_location",
                "lock",
                "show_hidden_files",
                "syncedFolders",
                "backup",
                "mnemonic",
                "privacy_settings",
                "privacy_policy",
                "sourcecode",
                "help",
                "delete_account",
                "imprint",
                "rating"
            )

            preferenceKeys.forEach { key ->
                val preference = fragment.findPreference<Preference>(key)
                assertNotNull("Missing preference: $key", preference)
                assertEquals(R.layout.custom_preference_layout, preference?.layoutResource)
            }

            val aboutApp = fragment.findPreference<Preference>("about_app")
            assertNotNull(aboutApp)
            assertEquals(R.layout.custom_app_preference_layout, aboutApp?.layoutResource)
        }
    }

    @Test
    fun verifyPreferencesTitleText() {
        withSettingsFragment { fragment ->
            assertTitle(fragment, "account_info", R.string.prefs_category_account_info)
            assertTitle(fragment, "user_name", "test")
            assertTitle(fragment, "general", R.string.prefs_category_general)
            assertTitle(fragment, "data_storage_location", R.string.prefs_data_storage_location)
            assertTitle(fragment, "details", R.string.prefs_category_details)
            assertTitle(fragment, "lock", R.string.prefs_lock)
            assertTitle(fragment, "show_hidden_files", R.string.prefs_show_hidden_files)
            assertTitle(fragment, "more", R.string.prefs_category_more)
            assertTitle(fragment, "syncedFolders", R.string.drawer_synced_folders)
            assertTitle(fragment, "backup", R.string.actionbar_contacts)
            assertTitle(fragment, "mnemonic", R.string.prefs_e2e_mnemonic)
            assertTitle(fragment, "data_protection", R.string.prefs_category_data_privacy)
            assertTitle(fragment, "privacy_settings", R.string.privacy_settings)
            assertTitle(fragment, "privacy_policy", R.string.privacy_policy)
            assertTitle(fragment, "sourcecode", R.string.prefs_open_source)
            assertTitle(fragment, "service", R.string.prefs_category_service)
            assertTitle(fragment, "help", R.string.prefs_help)
            assertTitle(fragment, "delete_account", R.string.prefs_delete_account)
            assertTitle(fragment, "imprint", R.string.prefs_imprint)
            assertTitle(fragment, "rating", R.string.prefs_rating)
            assertTitle(fragment, "info", R.string.prefs_category_info)

            val logger = fragment.findPreference<Preference>("logger")
            if (logger != null) {
                assertEquals(fragment.getString(R.string.logs_title), logger.title.toString())
            }
        }
    }

    @Test
    fun verifyPreferencesSummaryText() {
        withSettingsFragment { fragment ->
            assertSummary(fragment, "lock", R.string.prefs_lock_none)
            assertSummary(fragment, "syncedFolders", R.string.prefs_sycned_folders_summary)

            val showCalendarBackup = fragment.resources.getBoolean(R.bool.show_calendar_backup)
            val expectedBackupSummary = if (showCalendarBackup) {
                fragment.getString(R.string.prefs_daily_backup_summary)
            } else {
                fragment.getString(R.string.prefs_daily_contact_backup_summary)
            }
            assertSummary(fragment, "backup", expectedBackupSummary)

            val mnemonic = fragment.findPreference<Preference>("mnemonic")
            assertNotNull(mnemonic)
            val actualSummary = mnemonic?.summary?.toString().orEmpty()
            val expectedSummaries = setOf(
                fragment.getString(R.string.prefs_e2e_no_device_credentials),
                fragment.getString(R.string.prefs_mnemonic_summary)
            )
            assertTrue(expectedSummaries.contains(actualSummary))
        }
    }

    private fun withSettingsFragment(block: (SettingsFragment) -> Unit) {
        activityRule.scenario.onActivity { activity ->
            val fragment = activity.supportFragmentManager.findFragmentById(android.R.id.content) as? SettingsFragment
            assertNotNull(fragment)
            block(checkNotNull(fragment))
        }
    }

    private fun assertTitle(fragment: SettingsFragment, key: String, expectedTitle: String) {
        val preference = fragment.findPreference<Preference>(key)
        assertNotNull("Missing preference: $key", preference)
        assertEquals(expectedTitle, preference?.title?.toString())
    }

    private fun assertTitle(fragment: SettingsFragment, key: String, titleResId: Int) {
        assertTitle(fragment, key, fragment.getString(titleResId))
    }

    private fun assertSummary(fragment: SettingsFragment, key: String, expectedSummary: String) {
        val preference = fragment.findPreference<Preference>(key)
        assertNotNull("Missing preference: $key", preference)
        assertEquals(expectedSummary, preference?.summary?.toString())
    }

    private fun assertSummary(fragment: SettingsFragment, key: String, summaryResId: Int) {
        assertSummary(fragment, key, fragment.getString(summaryResId))
    }
}