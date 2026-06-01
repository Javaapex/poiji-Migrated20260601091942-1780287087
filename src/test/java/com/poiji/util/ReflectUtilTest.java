```java
package com.poiji.util;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.annotation.ExcelCellRange;
import com.poiji.exception.IllegalCastException;
import com.poiji.exception.PoijiInstantiationException;
import org.apache.commons.collections4.MultiValuedMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static org.apache.commons.collections4.MultiValuedMapBuilder.naturalOrderKeys();
import static org.apache.commons.collections4.MultiValuedMapBuilder.newMultiValuedMap;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReflectUtilTest {

    @Mock
    private Class<?> type;

    @Mock
    private Field field;

    @Mock
    private Annotation annotation;

    @Mock
    private Method getRecordComponentsMethod;

    @Mock
    private Method getNameMethod;

    @Mock
    private Method getTypeMethod;

    @Mock
    private Class<?> recordComponentClass;

    @Mock
    private Object[] components;

    @Mock
    private Object[] args;

    @Mock
    private Constructor<?> constructor;

    @Mock
    private Object instance;

    @BeforeEach
    public void setup() {
        when(type.getDeclaredConstructor()).thenReturn(constructor);
        when(constructor.newInstance()).thenReturn(instance);
        when(getRecordComponentsMethod.invoke(type)).thenReturn(components);
        when(getNameMethod.invoke(components[0])).thenReturn("componentName");
        when(getTypeMethod.invoke(components[0])).thenReturn(String.class);
        when(field.getAnnotation(ExcelCellRange.class)).thenReturn(null);
        when(field.getAnnotation(annotation.getClass())).thenReturn(annotation);
        when(field.get(instance)).thenReturn(null);
    }

    @Test
    public void testNewInstanceOf() {
        when(type.getDeclaredConstructor()).thenReturn(constructor);
        when(constructor.newInstance()).thenReturn(instance);
        assertEquals(instance, ReflectUtil.newInstanceOf(type));
    }

    @Test
    public void testNewInstanceOfThrowsPoijiInstantiationException() {
        when(type.getDeclaredConstructor()).thenThrow(new NoSuchMethodException());
        assertThrows(PoijiInstantiationException.class, () -> ReflectUtil.newInstanceOf(type));
    }

    @Test
    public void testNewRecordInstance() {
        when(isRecord(type)).thenReturn(true);
        when(getRecordComponentsMethod.invoke(type)).thenReturn(components);
        when(getNameMethod.invoke(components[0])).thenReturn("componentName");
        when(getTypeMethod.invoke(components[0])).thenReturn(String.class);
        when(constructor.newInstance(args)).thenReturn(instance);
        assertEquals(instance, ReflectUtil.newRecordInstance(type, Map.of("componentName", "value")));
    }

    @Test
    public void testNewRecordInstanceThrowsPoijiInstantiationException() {
        when(isRecord(type)).thenReturn(false);
        assertThrows(PoijiInstantiationException.class, () -> ReflectUtil.newRecordInstance(type, Map.of()));
    }

    @Test
    public void testIsRecord() {
        when(type.getDeclaredMethod("isRecord")).thenReturn(getRecordComponentsMethod);
        assertEquals(false, ReflectUtil.isRecord(type));
    }

    @Test
    public void testFindRecursivePoijiAnnotations() {
        when(type.getDeclaredFields()).thenReturn(new Field[]{field});
        when(field.getAnnotation(annotation.getClass())).thenReturn(annotation);
        when(field.getType()).thenReturn(type);
        when(findRecursivePoijiAnnotations(type, annotation.getClass())).thenReturn(List.of(annotation));
        assertEquals(List.of(annotation), ReflectUtil.findRecursivePoijiAnnotations(type, annotation.getClass()));
    }

    @Test
    public void testSetFieldData() {
        when(field.set(instance, "value")).thenReturn(null);
        ReflectUtil.setFieldData(field, "value", instance);
    }

    @Test
    public void testPutFieldMultiValueMapData() {
        when(field.set(instance, newMultiValuedMap(naturalOrderKeys()))).thenReturn(null);
        when(field.get(instance)).thenReturn(newMultiValuedMap(naturalOrderKeys()));
        when(field.get(instance).put("key", "value")).thenReturn(null);
        ReflectUtil.putFieldMultiValueMapData(field, "key", "value", instance);
    }
}
```