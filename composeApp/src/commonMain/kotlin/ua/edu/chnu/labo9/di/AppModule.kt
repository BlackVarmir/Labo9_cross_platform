package ua.edu.chnu.labo9.di

import com.russhwolf.settings.Settings
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ua.edu.chnu.labo9.Platform
import ua.edu.chnu.labo9.data.AppSettingsRepository
import ua.edu.chnu.labo9.data.PlatformSystemInfoRepository
import ua.edu.chnu.labo9.data.SettingsAppSettingsRepository
import ua.edu.chnu.labo9.data.SystemInfoRepository
import ua.edu.chnu.labo9.ui.about.AboutViewModel

/**
 * The application dependency graph.
 *
 * Describes how each type is built and how the pieces are wired together:
 *
 *   Platform  ->  SystemInfoRepository  --\
 *                                          >-->  AboutViewModel  ->  UI
 *   Settings  ->  AppSettingsRepository  --/
 *
 * Koin reads this graph and resolves the dependencies on demand.
 */
val appModule = module {
    // Platform-specific (expect/actual) system data source.
    single { Platform() }

    // Repository that supplies system information, backed by Platform.
    single<SystemInfoRepository> { PlatformSystemInfoRepository(get()) }

    // Persistent key-value store (Multiplatform Settings, no-arg factory).
    single<Settings> { Settings() }

    // Repository that supplies persistent app state (About-screen visit stats).
    single<AppSettingsRepository> { SettingsAppSettingsRepository(get()) }

    // ViewModel for the About screen; its repositories are injected.
    viewModelOf(::AboutViewModel)
}
