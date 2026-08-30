package com.galaxywatch.googlewalletremap

import android.content.Context

internal enum class ShortPressAction {
    BACK,
    RECENT_APPS;

    companion object {
        fun fromStoredValue(value: String?): ShortPressAction =
            entries.firstOrNull { it.name == value } ?: BACK
    }
}

internal object RemapPreferences {
    private const val PREFERENCES_NAME = "remap_preferences"
    private const val SHORT_PRESS_ACTION_KEY = "short_press_action"

    fun getShortPressAction(context: Context): ShortPressAction {
        val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)
        return ShortPressAction.fromStoredValue(
            preferences.getString(SHORT_PRESS_ACTION_KEY, null),
        )
    }

    fun setShortPressAction(context: Context, action: ShortPressAction) {
        context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(SHORT_PRESS_ACTION_KEY, action.name)
            .apply()
    }
}
