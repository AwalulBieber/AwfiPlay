package io.github.aedev.flow.platform.memory

import android.app.ActivityManager
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.aedev.flow.player.config.PlayerConfig
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Whether this device's app heap is small. Phones sold with 2 GB RAM often report a 192–256 MB
 * app heap and do not set Android's low-RAM flag, so physical RAM is considered as well.
 */
@Singleton
class DeviceTier
    @Inject
    constructor(
        @ApplicationContext context: Context,
    ) {
        val isSmallHeap: Boolean =
            (context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager).let { manager ->
                val memoryInfo = ActivityManager.MemoryInfo()
                manager?.getMemoryInfo(memoryInfo)
                isSmall(
                    memoryClassMb = manager?.memoryClass ?: UNKNOWN_MEMORY_CLASS_MB,
                    isLowRamDevice = manager?.isLowRamDevice == true,
                    totalRamBytes = memoryInfo.totalMem,
                )
            }

        /** Watch responses kept for the videos in play: the playing one alone on a small heap. */
        val watchCacheEntries: Int get() = if (isSmallHeap) SMALL_HEAP_WATCH_CACHE_ENTRIES else WATCH_CACHE_ENTRIES

        companion object {
            const val WATCH_CACHE_ENTRIES = 3
            const val SMALL_HEAP_WATCH_CACHE_ENTRIES = 1
            private const val UNKNOWN_MEMORY_CLASS_MB = 256

            // Includes nominal 2 GB phones whose usable physical-memory report is below 2 GB.
            private const val LOW_RAM_PHONE_MAX_BYTES = 2_560L * 1024 * 1024
            private const val LOW_END_TV_MAX_RAM_BYTES = 2_560L * 1024 * 1024

            fun isSmall(
                memoryClassMb: Int,
                isLowRamDevice: Boolean,
                totalRamBytes: Long = 0L,
            ): Boolean =
                isLowRamDevice ||
                    memoryClassMb < PlayerConfig.SMALL_HEAP_MB ||
                    totalRamBytes in 1..LOW_RAM_PHONE_MAX_BYTES

            /**
             * An older TV that never sets Android's low-RAM flag (#2311): 2 GB of RAM or less, or a
             * 32-bit-only chip. An unknown RAM size counts only through the chip.
             */
            fun isLowEndTv(
                isTv: Boolean,
                totalRamBytes: Long,
                is32BitOnly: Boolean,
            ): Boolean = isTv && (is32BitOnly || totalRamBytes in 1..LOW_END_TV_MAX_RAM_BYTES)
        }
    }
