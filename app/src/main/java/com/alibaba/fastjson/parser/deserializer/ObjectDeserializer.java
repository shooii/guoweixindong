package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.ParserConfig;
import defpackage.hd3;
import defpackage.ri1;
import defpackage.w63;
import defpackage.xf2;
import defpackage.xf2$c;
import defpackage.xf2$d;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ObjectDeserializer extends w63 {
    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default void acceptExtra(Object obj, String str, Object obj2) {
        super.acceptExtra(obj, str, obj2);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default w63 autoType(xf2$c xf2_c, long j) {
        return super.autoType(xf2_c, j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object createInstance() {
        return super.createInstance();
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object createInstanceNoneDefaultConstructor(Map map) {
        return super.createInstanceNoneDefaultConstructor(map);
    }

    <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj);

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Function getBuildFunction() {
        return super.getBuildFunction();
    }

    default int getFastMatchToken() {
        return 0;
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default long getFeatures() {
        return super.getFeatures();
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default ri1 getFieldReader(long j) {
        return super.getFieldReader(j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default ri1 getFieldReaderLCase(long j) {
        return super.getFieldReaderLCase(j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default String getTypeKey() {
        return super.getTypeKey();
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default long getTypeKeyHash() {
        return super.getTypeKeyHash();
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readArrayMappingJSONBObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object readArrayMappingObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readArrayMappingObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readJSONBObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    default Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        return deserialze(new DefaultJSONParser(xf2Var, ParserConfig.global), type, obj);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default boolean setFieldValue(Object obj, String str, long j, int i) {
        return super.setFieldValue(obj, str, j, i);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default w63 autoType(hd3 hd3Var, long j) {
        return super.autoType(hd3Var, j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object createInstance(long j) {
        return super.createInstance(j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default ri1 getFieldReader(String str) {
        return super.getFieldReader(str);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default boolean setFieldValue(Object obj, String str, long j, long j2) {
        return super.setFieldValue(obj, str, j, j2);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object createInstance(Collection collection) {
        return super.createInstance(collection);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object createInstance(Map map, long j) {
        return super.createInstance(map, j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object createInstance(Map map, xf2$d... xf2_dArr) {
        return super.createInstance(map, xf2_dArr);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object readObject(xf2 xf2Var, long j) {
        return super.readObject(xf2Var, j);
    }

    @Override // defpackage.w63
    /* bridge */ /* synthetic */ default Object readObject(xf2 xf2Var) {
        return super.readObject(xf2Var);
    }
}
