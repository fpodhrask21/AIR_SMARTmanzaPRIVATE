package hr.foi.air.login.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import hr.foi.air.login.data.AuthRepository
import hr.foi.air.login.data.remote.AuthApi
import hr.foi.air.login.data.storage.UserPreferencesRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(
        api: AuthApi,
        prefs: UserPreferencesRepository
    ): AuthRepository = AuthRepository(api, prefs)
}
