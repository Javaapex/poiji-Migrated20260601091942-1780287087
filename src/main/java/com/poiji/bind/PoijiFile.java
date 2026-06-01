package com.poiji.bind;

import java.io.File;
import java.io.InputStream;

/**
 * Created by hakan on 16
 */
public final class PoijiFile<T extends File> {

    private final T t;

    PoijiFile(T t) {
        this.t = t;
    }

    /**
     * the T derived from {@link InputStream}
     * @return T
     */
    public T file() {
        return t;
    }
}
