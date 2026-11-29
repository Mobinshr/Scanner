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
}
