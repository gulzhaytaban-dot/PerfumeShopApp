package com.example.perfumeshop.util

import kotlin.math.roundToLong
import android.content.Context
import android.net.Uri
import com.example.perfumeshop.data.CartItem

object CartCsvExporter {

    fun toCsv(items: List<CartItem>): String {
        val builder = StringBuilder("Name,Quantity,Price,Total\n")
        for (item in items) {
            builder.append(item.perfume.name).append(",")
                .append(item.quantity).append(",")
                .append(item.perfume.price.roundToLong()).append(",")
                .append(item.totalPrice.roundToLong()).append("\n")
        }
        return builder.toString()
    }

    fun writeToUri(context: Context, uri: Uri, text: String) {
        context.contentResolver.openOutputStream(uri)?.use { stream ->
            stream.write(text.toByteArray())
        }
    }
}