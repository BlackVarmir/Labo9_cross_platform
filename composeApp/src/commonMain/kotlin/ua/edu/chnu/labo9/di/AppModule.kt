package ua.edu.chnu.labo9.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ua.edu.chnu.labo9.Platform
import ua.edu.chnu.labo9.data.PlatformSystemInfoRepository
import ua.edu.chnu.labo9.data.SystemInfoRepository
import ua.edu.chnu.labo9.ui.about.AboutViewModel

/**
 * The application dependency graph.
 *
 * Describes how each type is built and how the pieces are wired together:
 *
 *   Platform  ->  SystemInfoRepository  ->  AboutViewModel  ->  UI
 *
 * Koin reads this graph and resolves the dependencies on demand.
 */
val appModule = module {
    // Platform-specific (expect/actual) system data source.
    single { Platform() }

    // Repository that supplies system information, backed by Platform.
    single<SystemInfoRepository> { PlatformSystemInfoRepository(get()) }

    // ViewModel for the About screen; its SystemInfoRepository is injected.
    viewModelOf(::AboutViewModel)
}
