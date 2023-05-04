package com.owncloud.android.ui

import android.content.Context
import android.content.pm.PackageManager
import android.util.AttributeSet
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.preference.Preference
import androidx.preference.PreferenceViewHolder
import com.owncloud.android.R
import com.owncloud.android.lib.common.utils.Log_OC
import com.owncloud.android.utils.StringUtils

class AppVersionPreference @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
    defStyleRes: Int = 0
) : Preference(context, attrs, defStyleAttr, defStyleRes) {

    override fun onBindViewHolder(holder: PreferenceViewHolder) {
        super.onBindViewHolder(holder)

        // Support both framework and custom IDs to stay compatible with preference layouts.
        val title = holder.findTextView(android.R.id.title) ?: holder.findTextView(R.id.title) ?: return
        val summary = holder.findTextView(android.R.id.summary) ?: holder.findTextView(R.id.summary) ?: return
        updatePreferenceView(title, summary)
    }

    private fun updatePreferenceView(title: TextView, summary: TextView) {
        val titleColor = ContextCompat.getColor(context, R.color.fontAppbar)
        title.text = StringUtils.getColorSpan(
            context.getString(R.string.app_name),
            titleColor
        )
        summary.text = context.getString(R.string.about_version, appVersion)
    }

    private val appVersion: String
        get() {
            return try {
                context.packageManager.getPackageInfo(context.packageName, 0).versionName.orEmpty()
            } catch (e: PackageManager.NameNotFoundException) {
                Log_OC.e(TAG, "Error while showing about dialog", e)
                ""
            }
        }

    private fun PreferenceViewHolder.findTextView(id: Int): TextView? {
        val view: View = findViewById(id) ?: return null
        return view as? TextView
    }

    companion object {
        private val TAG = AppVersionPreference::class.java.simpleName
    }
}