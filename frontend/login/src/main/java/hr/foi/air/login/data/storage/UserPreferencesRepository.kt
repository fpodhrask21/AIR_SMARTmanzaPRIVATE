package hr.foi.air.login.data.storage

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.lang.IllegalStateException

private const val DATASTORE_NAME = "user_prefs"

private val Context.dataStore by preferencesDataStore(name = DATASTORE_NAME)

class UserPreferencesRepository(private val context: Context, private val crypto: CryptoManager) {

    private val TOKEN_KEY = stringPreferencesKey("access_token_enc")
    private val REFRESH_KEY = stringPreferencesKey("refresh_token_enc")
    private val USER_ID_KEY = stringPreferencesKey("user_id")
    private val USER_ROLE_KEY = stringPreferencesKey("user_role")

    val tokenFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        val encrypted = prefs[TOKEN_KEY]
        if (encrypted.isNullOrEmpty()) null else crypto.decrypt(encrypted)
    }

    val refreshTokenFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        val encrypted = prefs[REFRESH_KEY]
        if (encrypted.isNullOrEmpty()) null else crypto.decrypt(encrypted)
    }

    val userIdFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[USER_ID_KEY]
    }

    val userRoleFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[USER_ROLE_KEY]
    }

    suspend fun saveAccessToken(token: String) {
        val enc = crypto.encrypt(token)
        context.dataStore.edit { prefs ->
            prefs[TOKEN_KEY] = enc
        }
    }

    suspend fun saveRefreshToken(refresh: String) {
        val enc = crypto.encrypt(refresh)
        context.dataStore.edit { prefs ->
            prefs[REFRESH_KEY] = enc
        }
    }

    suspend fun saveUser(id: Int, role: String) {
        context.dataStore.edit { prefs ->
            prefs[USER_ID_KEY] = id.toString()
            prefs[USER_ROLE_KEY] = role
        }
    }

    suspend fun clear() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }
}
