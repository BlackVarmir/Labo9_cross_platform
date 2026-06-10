package ua.edu.chnu.labo9.ui.about

import androidx.lifecycle.ViewModel
import ua.edu.chnu.labo9.data.SystemInfoRepository
import kotlin.math.max
import kotlin.math.min

/** A single title/value row shown on the About screen. */
data class AboutItem(
    val title: String,
    val value: String,
)

/**
 * ViewModel for the About (system info) screen.
 *
 * The data source is no longer created here: a [SystemInfoRepository] is injected
 * by Koin, so the ViewModel only formats the supplied data for the UI.
 */
class AboutViewModel(
    private val repository: SystemInfoRepository,
) : ViewModel() {

    // Collect system info once via the repository and log it.
    private val info = repository.getSystemInfo().also { repository.logSystemInfo() }

    /** Ready-to-render rows for the About screen. */
    val items: List<AboutItem> = buildItems()

    private fun buildItems(): List<AboutItem> {
        val result = mutableListOf(
            AboutItem("Operating System", "${info.osName} ${info.osVersion}"),
            AboutItem("Device", info.deviceModel),
            AboutItem("CPU", info.cpuType),
        )

        val max = max(info.screenWidth, info.screenHeight)
        val min = min(info.screenWidth, info.screenHeight)

        var displayInfo = "${max}×${min}"
        info.screenDensity?.let {
            displayInfo += " @${it}x"
        }
        result.add(AboutItem("Display", displayInfo))

        return result
    }
}
