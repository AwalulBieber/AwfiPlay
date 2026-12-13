package io.github.aedev.flow.data.backup

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import io.github.aedev.flow.R

/**
 * The apps a person can move their data from, each with the imports it offers. People look for an
 * import by the app they are leaving, so Settings and onboarding both group them this way.
 */
enum class ImportSource(
    @StringRes val titleRes: Int,
    @StringRes val shortTitleRes: Int,
    @DrawableRes val iconRes: Int?,
    val kinds: List<ImportKind>,
) {
    YOUTUBE(
        R.string.settings_backup_source_youtube,
        R.string.onboarding_import_source_youtube,
        R.drawable.ic_youtube,
        listOf(
            ImportKind.TAKEOUT,
            ImportKind.YOUTUBE_SUBSCRIPTIONS,
            ImportKind.YOUTUBE_HISTORY,
            ImportKind.YOUTUBE_LIKES,
            ImportKind.YOUTUBE_PLAYLIST,
            ImportKind.WATCH_LATER,
            ImportKind.YOUTUBE_MUSIC_PLAYLIST,
        ),
    ),
    SPOTIFY(
        R.string.settings_backup_source_spotify,
        R.string.settings_backup_source_spotify,
        null,
        listOf(ImportKind.SPOTIFY_PLAYLISTS),
    ),
}
