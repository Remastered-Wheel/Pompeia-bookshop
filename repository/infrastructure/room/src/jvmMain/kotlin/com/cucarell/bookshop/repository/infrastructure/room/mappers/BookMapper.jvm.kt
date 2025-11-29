package com.cucarell.bookshop.repository.infrastructure.room.mappers

import java.text.Normalizer

actual fun String.normalizeForSearch(): String {
    val normalized = Normalizer.normalize(this, Normalizer.Form.NFKD)
    return """\p{InCombiningDiacriticalMarks}+""".toRegex().replace(normalized, "").lowercase()
}
