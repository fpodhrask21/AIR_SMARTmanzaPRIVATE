package hr.foi.air.login.data.storage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import hr.foi.air.login.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DATASTORE_NAME = "user_prefs"

private val Context.dataStore by preferencesDataStore(name = DATASTORE_NAME)

class UserPreferencesRepository(private val context: Context, private val crypto: CryptoManager) {

    //TOKENI
    private val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token_enc")
    private val REFRESH_TOKEN_KEY = stringPreferencesKey("refresh_token_enc")

    //USER PODACI
    private val USER_ID_KEY = intPreferencesKey("user_id")
    private val USER_ROLE_KEY = stringPreferencesKey("user_role")
    private val USER_EMAIL_KEY = stringPreferencesKey("user_email")
    private val USER_FIRST_NAME_KEY = stringPreferencesKey("user_first_name")
    private val USER_LAST_NAME_KEY = stringPreferencesKey("user_last_name")


    val accessTokenFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[ACCESS_TOKEN_KEY]?.let {
            try {
                crypto.decrypt(it)
            } catch (e: Exception) {
                null
            }
        }
    }

    val refreshTokenFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[REFRESH_TOKEN_KEY]?.let {
            try {
                crypto.decrypt(it)
            } catch (e: Exception) {
                null
            }
        }
    }

    val userFlow: Flow<User?> =
        context.dataStore.data.map { prefs ->
            val id = prefs[USER_ID_KEY] ?: return@map null
            val email = prefs[USER_EMAIL_KEY] ?: return@map null
            val role = prefs[USER_ROLE_KEY] ?: return@map null

            User(
                id = id,
                email = email,
                firstName = prefs[USER_FIRST_NAME_KEY] ?: "",
                lastName = prefs[USER_LAST_NAME_KEY] ?: "",
                role = role
            )
        }

    suspend fun saveSession(
        user: User,
        accessToken: String,
        refreshToken: String? = null
    ) {
        context.dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN_KEY] = crypto.encrypt(accessToken)

            refreshToken?.let {
                prefs[REFRESH_TOKEN_KEY] = crypto.encrypt(it)
            }

            prefs[USER_ID_KEY] = user.id
            prefs[USER_EMAIL_KEY] = user.email
            prefs[USER_FIRST_NAME_KEY] = user.firstName
            prefs[USER_LAST_NAME_KEY] = user.lastName
            prefs[USER_ROLE_KEY] = user.role
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit { it.clear() }
    }
}
