package com.example.perfumeshop

import com.example.perfumeshop.data.CartItem
import com.example.perfumeshop.data.Perfume
import com.example.perfumeshop.util.CartCsvExporter
import org.junit.Assert.assertEquals
import org.junit.Test

class CartCsvExporterTest {

    private val tomiris = Perfume(
        id = 1, name = "Tomiris", price = 18900.0,
        notes = "", volumeMl = 50, imageRes = 0
    )

    @Test
    fun toCsv_writesHeaderAndOneLinePerItem() {
        val items = listOf(CartItem(perfume = tomiris, quantity = 2))

        val csv = CartCsvExporter.toCsv(items)

        assertEquals("Name,Quantity,Price,Total\nTomiris,2,18900.0,37800.0\n", csv)
    }

    @Test
    fun toCsv_emptyCart_writesOnlyHeader() {
        val csv = CartCsvExporter.toCsv(emptyList())

        assertEquals("Name,Quantity,Price,Total\n", csv)
    }
}