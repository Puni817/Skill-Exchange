package com.skillexchange.util

fun getTrustBadge(score: Int): String {
    return when {
        score >= 15 -> "🥇 Gold"
        score >= 5  -> "🥈 Silver"
        else        -> "🥉 Bronze"
    }
}

fun getTrustBadgeColor(score: Int): String {
    return when {
        score >= 15 -> "#FFD700"
        score >= 5  -> "#C0C0C0"
        else        -> "#CD7F32"
    }
}
