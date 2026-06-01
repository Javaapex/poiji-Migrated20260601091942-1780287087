package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.apache.poi.xssf.model.StylesTable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.SortedMap;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.anyShort;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiNumberFormatTest {

    @Mock
    private StylesTable stylesTable;

    private PoijiNumberFormat poijiNumberFormat;

    @BeforeEach
    void setup() {
        poijiNumberFormat = new PoijiNumberFormat();
    }

    @Test
    void testPutNumberFormat() {
        short index = 1;
        String fmt = "fmt";
        poijiNumberFormat.putNumberFormat(index, fmt);
        assertEquals(fmt, poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testPutNumberFormatNull() {
        short index = 1;
        String fmt = null;
        poijiNumberFormat.putNumberFormat(index, fmt);
        assertNull(poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testPutNumberFormatEmpty() {
        short index = 1;
        String fmt = "";
        poijiNumberFormat.putNumberFormat(index, fmt);
        assertEquals(fmt, poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testGetNumberFormatAt() {
        short index = 1;
        String fmt = "fmt";
        poijiNumberFormat.putNumberFormat(index, fmt);
        assertEquals(fmt, poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testGetNumberFormatAtNull() {
        short index = 1;
        assertNull(poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testOverrideExcelNumberFormats() {
        short index = 1;
        String fmt = "fmt";
        poijiNumberFormat.putNumberFormat(index, fmt);
        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);
        verify(stylesTable).putNumberFormat(anyShort(), anyString());
    }

    @Test
    void testOverrideExcelNumberFormatsNull() {
        poijiNumberFormat.overrideExcelNumberFormats(null);
        // no exception expected
    }

    @Test
    void testOverrideExcelNumberFormatsEmpty() {
        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);
        // no exception expected
    }

    @Test
    void testOverrideExcelNumberFormatsMultiple() {
        short index1 = 1;
        String fmt1 = "fmt1";
        short index2 = 2;
        String fmt2 = "fmt2";
        poijiNumberFormat.putNumberFormat(index1, fmt1);
        poijiNumberFormat.putNumberFormat(index2, fmt2);
        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);
        verify(stylesTable).putNumberFormat(anyShort(), anyString());
    }

    @Test
    void testPutNumberFormatSameIndex() {
        short index = 1;
        String fmt1 = "fmt1";
        String fmt2 = "fmt2";
        poijiNumberFormat.putNumberFormat(index, fmt1);
        poijiNumberFormat.putNumberFormat(index, fmt2);
        assertEquals(fmt2, poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testGetNumberFormatAtNonExistingIndex() {
        short index = 1;
        assertNull(poijiNumberFormat.getNumberFormatAt(index));
    }
}