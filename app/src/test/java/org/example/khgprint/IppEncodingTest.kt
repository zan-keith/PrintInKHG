package org.example.khgprint

import org.junit.Assert.assertArrayEquals
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream

class IppEncodingTest {
    @Test fun copiesAreFourByteIppIntegers() {
        val method = IppClient::class.java.getDeclaredMethod("addInteger", DataOutputStream::class.java, String::class.java, Int::class.javaPrimitiveType)
        method.isAccessible = true
        for (copies in listOf(1, 2, 20, 99)) {
            val bytes = ByteArrayOutputStream()
            method.invoke(IppClient(), DataOutputStream(bytes), "copies", copies)
            val expected = byteArrayOf(0x21, 0, 6, 99, 111, 112, 105, 101, 115, 0, 4, 0, 0, 0, copies.toByte())
            assertArrayEquals(expected, bytes.toByteArray())
        }
    }

    @Test fun pageRangesHaveEightByteValues() {
        val method = IppClient::class.java.getDeclaredMethod("addPageRanges", DataOutputStream::class.java, String::class.java)
        method.isAccessible = true
        val bytes = ByteArrayOutputStream()
        method.invoke(IppClient(), DataOutputStream(bytes), "1-3,5")
        val expected = byteArrayOf(0x33, 0, 11, 112, 97, 103, 101, 45, 114, 97, 110, 103, 101, 115, 0, 8, 0, 0, 0, 1, 0, 0, 0, 3, 0x33, 0, 0, 0, 8, 0, 0, 0, 5, 0, 0, 0, 5)
        assertArrayEquals(expected, bytes.toByteArray())
    }
}
