package com.cucarell.bookshop.repository.infrastructure.room.mappers

import android.os.Build
import java.text.Normalizer

actual fun String.normalizeForSearch(): String {
    val normalized: String = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD) {
        Normalizer.normalize(this, Normalizer.Form.NFKD)
    } else {
        TODO("VERSION.SDK_INT < GINGERBREAD")
    }
    return """\p{InCombiningDiacriticalMarks}+""".toRegex().replace(normalized, "").lowercase()
}
