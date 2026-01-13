package hr.foi.air.smartmenza.context

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("settings")

object SettingsDataStore {

    private val DAILY_MENU_KEY = booleanPreferencesKey("daily_menu")
    private val RECOMMENDED_MEALS_KEY = booleanPreferencesKey("recommended_meals")
    private val CANTEEN_NOTIFICATIONS_KEY = booleanPreferencesKey("canteen_notifications")
    private val SPECIAL_OFFERS_KEY = booleanPreferencesKey("special_offers")
    private val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")

    //========== Daily menu =============
    fun isDailyMenuEnabled(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[DAILY_MENU_KEY] ?: false
        }
    }

    suspend fun setDailyMenu(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DAILY_MENU_KEY] = enabled
        }
    }

    //========== RecommendedMeals =============
    fun isRecommendedMealsEnabled(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[RECOMMENDED_MEALS_KEY] ?: false
        }
    }

    suspend fun setRecommendedMeals(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[RECOMMENDED_MEALS_KEY] = enabled
        }
    }

    //========== Canteen =============
    fun isCanteenNotificationsEnabled(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[CANTEEN_NOTIFICATIONS_KEY] ?: false
        }
    }

    suspend fun setCanteenNotifications(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[CANTEEN_NOTIFICATIONS_KEY] = enabled
        }
    }

    //========== Special offers =============
    fun isSpecialOffersEnabled(context: Context): Flow<Boolean> {
        return context.dataStore.data.map {preferences ->
            preferences[SPECIAL_OFFERS_KEY] ?: false
        }
    }

    suspend fun setSpecialOffers(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SPECIAL_OFFERS_KEY] = enabled
        }
    }

    //========== Dark mode =============
    fun isDarkModeEnabled(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[DARK_MODE_KEY] ?: false
        }
    }

    suspend fun setDarkMode(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DARK_MODE_KEY] = enabled
        }
    }
}
