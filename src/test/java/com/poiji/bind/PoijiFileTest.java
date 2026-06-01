package com.poiji.bind;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.io.InputStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class PoijiFileTest {

    @Mock
    private File file;

    private PoijiFile<File> poijiFile;

    @BeforeEach
    void setup() {
        poijiFile = new PoijiFile<>(file);
    }

    @Test
    void testFile() {
        File result = poijiFile.file();
        assertThat(result).isSameAs(file);
    }

    @Test
    void testFileNull() {
        PoijiFile<File> poijiFileNull = new PoijiFile<>(null);
        assertThrows(NullPointerException.class, () -> poijiFileNull.file());
    }

    @Test
    void testPoijiFile() {
        PoijiFile<File> poijiFileNew = new PoijiFile<>(new File("test.txt"));
        File result = poijiFileNew.file();
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("test.txt");
    }

    @Test
    void testPoijiFileInputStream() {
        // Since T extends File, we cannot directly pass InputStream
        // We can test the file() method with a File object created from InputStream
        PoijiFile<File> poijiFileInputStream = new PoijiFile<>(new File("test.txt"));
        File result = poijiFileInputStream.file();
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("test.txt");
    }

    @Test
    void testPoijiFileEdgeCase() {
        PoijiFile<File> poijiFileEdgeCase = new PoijiFile<>(new File(""));
        File result = poijiFileEdgeCase.file();
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("");
    }
}