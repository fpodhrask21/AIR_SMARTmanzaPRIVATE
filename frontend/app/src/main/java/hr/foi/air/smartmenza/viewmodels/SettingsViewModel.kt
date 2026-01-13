package hr.foi.air.smartmenza.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hr.foi.air.smartmenza.context.SettingsDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(
    context: Context
) : ViewModel() {

    private val _dailyMenuEnabled = MutableStateFlow(false)
    private val _recommendedMealsEnabled = MutableStateFlow(false)
    private val _canteenNotificationsEnabled = MutableStateFlow(false)
    private val _specialOffersEnabled = MutableStateFlow(false)
    private val _darkModeEnabled = MutableStateFlow(false)

    val dailyMenuEnabled: StateFlow<Boolean> = _dailyMenuEnabled
    val recommendedMealsEnabled: StateFlow<Boolean> = _recommendedMealsEnabled
    val canteenNotificationsEnabled: StateFlow<Boolean> = _canteenNotificationsEnabled
    val specialOffersEnabled: StateFlow<Boolean> = _specialOffersEnabled
    val darkModeEnabled: StateFlow<Boolean> = _darkModeEnabled

    init {
        viewModelScope.launch {
            SettingsDataStore.isDarkModeEnabled(context)
                .collect { _darkModeEnabled.value = it }
        }

        viewModelScope.launch {
            SettingsDataStore.isDailyMenuEnabled(context)
                .collect { _dailyMenuEnabled.value = it }
        }

        viewModelScope.launch {
            SettingsDataStore.isRecommendedMealsEnabled(context)
                .collect { _recommendedMealsEnabled.value = it }
        }

        viewModelScope.launch {
            SettingsDataStore.isCanteenNotificationsEnabled(context)
                .collect { _canteenNotificationsEnabled.value = it }
        }

        viewModelScope.launch {
            SettingsDataStore.isSpecialOffersEnabled(context)
                .collect { _specialOffersEnabled.value = it }
        }
    }

    fun setDailyMenu(context: Context, enabled: Boolean) {
        viewModelScope.launch {
            SettingsDataStore.setDailyMenu(context, enabled)
        }
    }

    fun setRecommendedMeals(context: Context, enabled: Boolean) {
        viewModelScope.launch {
            SettingsDataStore.setRecommendedMeals(context, enabled)
        }
    }

    fun setCanteenNotifications(context: Context, enabled: Boolean) {
        viewModelScope.launch {
            SettingsDataStore.setCanteenNotifications(context, enabled)
        }
    }

    fun setSpecialOffers(context: Context, enabled: Boolean) {
        viewModelScope.launch {
            SettingsDataStore.setSpecialOffers(context, enabled)
        }
    }

    fun setDarkMode(context: Context, enabled: Boolean) {
        viewModelScope.launch {
            SettingsDataStore.setDarkMode(context, enabled)
        }
    }
}
