/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Alper Ozturk <alper.ozturk@nextcloud.com>
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.owncloud.android.ui

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.preference.PreferenceViewHolder
import androidx.preference.SwitchPreferenceCompat
import androidx.core.content.res.ResourcesCompat
import com.google.android.material.materialswitch.MaterialSwitch
import com.owncloud.android.MainApp
import com.owncloud.android.R
import com.owncloud.android.utils.theme.ViewThemeUtils
import javax.inject.Inject

class ThemeableSwitchPreference : SwitchPreferenceCompat {
    @Inject
    lateinit var viewThemeUtils: ViewThemeUtils

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    init {
        MainApp.getAppComponent().inject(this)
        widgetLayoutResource = R.layout.themeable_switch
    }

    override fun onBindViewHolder(holder: PreferenceViewHolder) {
        super.onBindViewHolder(holder)

        val switchWidget = holder.findViewById(R.id.switch_widget) as? MaterialSwitch ?: return

        // NMC Customization
        // region start
        val states = arrayOf<IntArray?>(
            intArrayOf(android.R.attr.state_enabled, android.R.attr.state_checked),  // enabled and checked
            intArrayOf(android.R.attr.state_enabled, -android.R.attr.state_checked),  // enabled and unchecked
            intArrayOf(-android.R.attr.state_enabled) // disabled
        )

        val thumbColorCheckedEnabled = ResourcesCompat.getColor(
            switchWidget.context.resources,
            R.color.switch_thumb_checked_enabled,
            switchWidget.context.theme
        )
        val thumbColorUncheckedEnabled = ResourcesCompat.getColor(
            switchWidget.context.resources,
            R.color.switch_thumb_unchecked_enabled,
            switchWidget.context.theme
        )
        val thumbColorDisabled =
            ResourcesCompat.getColor(
                switchWidget.context.resources,
                R.color.switch_thumb_disabled,
                switchWidget.context.theme
            )

        val thumbColors = intArrayOf(
            thumbColorCheckedEnabled,
            thumbColorUncheckedEnabled,
            thumbColorDisabled
        )

        val thumbColorStateList = ColorStateList(states, thumbColors)

        val trackColorCheckedEnabled = ResourcesCompat.getColor(
            switchWidget.context.resources,
            R.color.switch_track_checked_enabled,
            switchWidget.context.theme
        )
        val trackColorUncheckedEnabled = ResourcesCompat.getColor(
            switchWidget.context.resources,
            R.color.switch_track_unchecked_enabled,
            switchWidget.context.theme
        )
        val trackColorDisabled = ResourcesCompat.getColor(
            switchWidget.context.resources,
            R.color.switch_track_disabled,
            switchWidget.context.theme
        )

        val trackColors = intArrayOf(
            trackColorCheckedEnabled,
            trackColorUncheckedEnabled,
            trackColorDisabled
        )
        val trackColorStateList = ColorStateList(states, trackColors)
        // region end

        switchWidget.isChecked = isChecked
        switchWidget.thumbTintList = thumbColorStateList
        switchWidget.trackTintList = trackColorStateList
    }
}
