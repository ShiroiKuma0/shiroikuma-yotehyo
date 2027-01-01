package org.fossify.calendar.helpers

import org.fossify.calendar.R
import org.fossify.commons.filedialog.SkFileKind

/** The kinds of file this app saves and opens through the commons' file dialog. */
object FileKinds {
    val EXPORT = SkFileKind(R.string.files_kind_export, setOf("zip"), arrayOf("application/zip", "application/octet-stream", "*/*"))
    val CALENDAR = SkFileKind(R.string.files_kind_calendar, setOf("ics"), arrayOf("text/calendar"))
    val SETTINGS = SkFileKind(R.string.files_kind_settings, setOf("txt"), arrayOf("text/plain"))

    // Narrower than the commons' own FONT: importFont takes no TTC.
    val FONT = SkFileKind(R.string.files_kind_font, setOf("ttf", "otf"), arrayOf("*/*"))
}
