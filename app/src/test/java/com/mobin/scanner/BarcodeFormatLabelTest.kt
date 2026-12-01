package com.mobin.scanner

import com.google.mlkit.vision.barcode.common.Barcode
import org.junit.Assert.assertEquals
import org.junit.Test

class BarcodeFormatLabelTest {
    @Test
    fun labelsCommonLinearAndMatrixFormats() {
        assertEquals("QR Code", barcodeFormatLabel(Barcode.FORMAT_QR_CODE))
        assertEquals("EAN-13", barcodeFormatLabel(Barcode.FORMAT_EAN_13))
        assertEquals("Code 128", barcodeFormatLabel(Barcode.FORMAT_CODE_128))
        assertEquals("Data Matrix", barcodeFormatLabel(Barcode.FORMAT_DATA_MATRIX))
    }

    @Test
    fun unknownFormatGetsSafeFallback() {
        assertEquals("بارکد", barcodeFormatLabel(0))
    }

    @Test
    fun newScansArePlacedFirstAndPreviousDuplicateIsRemoved() {
        val old = ScanRecord(id = "old", value = "https://example.com", timestamp = 1L)
        val other = ScanRecord(id = "other", value = "123456", timestamp = 2L)
        val newest = ScanRecord(id = "new", value = "https://example.com", timestamp = 3L)

        val result = mergeScanHistory(listOf(old, other), newest)

        assertEquals(listOf("new", "other"), result.map { it.id })
    }

    @Test
    fun scanHistoryNeverExceedsRequestedLimitAndPreservesNewestFirstOrder() {
        // The store contract is newest-first; supply existing history in that order.
        val records = (5 downTo 1).map { ScanRecord(id = "$it", value = "code-$it") }
        val incoming = ScanRecord(id = "new", value = "fresh")

        val result = mergeScanHistory(records, incoming, limit = 3)

        assertEquals(listOf("new", "5", "4"), result.map { it.id })
    }

    @Test
    fun zeroLimitProducesAnEmptyHistory() {
        val existing = listOf(ScanRecord(value = "old"))
        val result = mergeScanHistory(existing, ScanRecord(value = "new"), limit = 0)

        assertEquals(emptyList<ScanRecord>(), result)
    }
}
