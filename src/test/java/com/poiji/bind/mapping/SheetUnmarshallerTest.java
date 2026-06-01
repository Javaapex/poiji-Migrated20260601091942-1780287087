package com.poiji.bind.mapping;

import com.poiji.bind.mapping.SheetUnmarshaller;
import com.poiji.exception.PoijiException;
import com.poiji.option.PoijiOptions;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SheetUnmarshallerTest {

    @Mock
    private Sheet sheet;

    @Mock
    private PoijiOptions options;

    @InjectMocks
    private SheetUnmarshaller unmarshaller;

    @BeforeEach
    void setup() {
        unmarshaller = new SheetUnmarshaller(sheet, options);
    }

    @Test
    void testUnmarshalWithHSSFWorkbook() {
        Workbook workbook = new HSSFWorkbook();
        when(sheet.getWorkbook()).thenReturn(workbook);
        Consumer<Object> consumer = mock(Consumer.class);
        unmarshaller.unmarshal(Object.class, consumer);
        verify(consumer, never()).accept(any());
    }

    @Test
    void testUnmarshalWithXSSFWorkbook() {
        Workbook workbook = new XSSFWorkbook();
        when(sheet.getWorkbook()).thenReturn(workbook);
        Consumer<Object> consumer = mock(Consumer.class);
        unmarshaller.unmarshal(Object.class, consumer);
        verify(consumer, never()).accept(any());
    }

    @Test
    void testUnmarshalWithUnsupportedWorkbook() {
        Workbook workbook = mock(Workbook.class);
        when(sheet.getWorkbook()).thenReturn(workbook);
        assertThrows(PoijiException.class, () -> unmarshaller.unmarshal(Object.class, mock(Consumer.class)));
    }

    @Test
    void testGetSheetName() {
        assertEquals(Optional.empty(), unmarshaller.getSheetName(Object.class, options));
    }

    @Test
    void testWorkbook() {
        Workbook workbook = new HSSFWorkbook();
        when(sheet.getWorkbook()).thenReturn(workbook);
        assertEquals(workbook, unmarshaller.workbook());
    }

    @Test
    void testUnmarshalWithNullSheet() {
        assertThrows(NullPointerException.class, () -> new SheetUnmarshaller(null, options));
    }

    @Test
    void testUnmarshalWithNullOptions() {
        assertThrows(NullPointerException.class, () -> new SheetUnmarshaller(sheet, null));
    }

    @Test
    void testUnmarshalWithNullType() {
        assertThrows(NullPointerException.class, () -> unmarshaller.unmarshal(null, mock(Consumer.class)));
    }

    @Test
    void testUnmarshalWithNullConsumer() {
        assertThrows(NullPointerException.class, () -> unmarshaller.unmarshal(Object.class, null));
    }
}