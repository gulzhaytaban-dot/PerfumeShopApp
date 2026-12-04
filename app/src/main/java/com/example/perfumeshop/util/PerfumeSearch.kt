package com.example.perfumeshop.util

import com.example.perfumeshop.data.Perfume

fun List<Perfume>.filterByName(query: String): List<Perfume> {
    val q = query.trim()
    if (q.isEmpty()) return this
    return filter { it.name.contains(q, ignoreCase = true) }
}