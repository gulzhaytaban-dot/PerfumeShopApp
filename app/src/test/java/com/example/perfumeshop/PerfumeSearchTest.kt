package com.example.perfumeshop

import com.example.perfumeshop.data.Perfume
import com.example.perfumeshop.util.filterByName
import org.junit.Assert.assertEquals
import org.junit.Test

class PerfumeSearchTest {

    private fun perfume(id: Int, name: String) =
        Perfume(id = id, name = name, price = 100.0, notes = "", volumeMl = 50, imageRes = 0)

    private val perfumes = listOf(
        perfume(1, "Chanel No 5"),
        perfume(2, "Dior Sauvage"),
        perfume(3, "Gucci Bloom")
    )

    @Test
    fun emptyQuery_returnsAll() {
        assertEquals(perfumes, perfumes.filterByName(""))
    }

    @Test
    fun blankQuery_returnsAll() {
        assertEquals(perfumes, perfumes.filterByName("   "))
    }

    @Test
    fun matchIsCaseInsensitive() {
        assertEquals(listOf(perfumes[1]), perfumes.filterByName("DIOR"))
    }

    @Test
    fun partialMatchWorks() {
        assertEquals(listOf(perfumes[2]), perfumes.filterByName("bloo"))
    }

    @Test
    fun noMatch_returnsEmpty() {
        assertEquals(emptyList<Perfume>(), perfumes.filterByName("xyz"))
    }
}