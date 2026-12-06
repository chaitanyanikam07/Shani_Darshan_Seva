package com.example.model

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val shortBadge: String
) {
    EN("en", "English", "EN"),
    MR("mr", "मराठी", "मरा"),
    HI("hi", "हिन्दी", "हिं");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: EN
    }
}

data class LocalizedText(
    val en: String,
    val mr: String,
    val hi: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.EN -> en
        AppLanguage.MR -> mr
        AppLanguage.HI -> hi
    }
}
