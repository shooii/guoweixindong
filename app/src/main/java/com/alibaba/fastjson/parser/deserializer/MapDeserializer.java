package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import defpackage.hd3;
import defpackage.kp3;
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
public class MapDeserializer implements ObjectDeserializer {
    public static final MapDeserializer instance = new MapDeserializer();

    public static Map parseMap(DefaultJSONParser defaultJSONParser, Map<String, Object> map, Type type, Object obj, int i) {
        kp3 kp3Var = new kp3(Map.class, String.class, type);
        xf2 reader = defaultJSONParser.getLexer().getReader();
        map.putAll((Map) reader.j0(kp3Var).readObject(reader, kp3Var, obj, 0L));
        return map;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ void acceptExtra(Object obj, String str, Object obj2) {
        super.acceptExtra(obj, str, obj2);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ w63 autoType(xf2$c xf2_c, long j) {
        return super.autoType(xf2_c, j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance() {
        return super.createInstance();
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstanceNoneDefaultConstructor(Map map) {
        return super.createInstanceNoneDefaultConstructor(map);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) defaultJSONParser.getRawReader().q1(Map.class);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Function getBuildFunction() {
        return super.getBuildFunction();
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ long getFeatures() {
        return super.getFeatures();
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReader(long j) {
        return super.getFieldReader(j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReaderLCase(long j) {
        return super.getFieldReaderLCase(j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ String getTypeKey() {
        return super.getTypeKey();
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ long getTypeKeyHash() {
        return super.getTypeKeyHash();
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readArrayMappingJSONBObject(xf2Var, type, obj, j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object readArrayMappingObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readArrayMappingObject(xf2Var, type, obj, j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readJSONBObject(xf2Var, type, obj, j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object readObject(xf2 xf2Var) {
        return super.readObject(xf2Var);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ boolean setFieldValue(Object obj, String str, long j, int i) {
        return super.setFieldValue(obj, str, j, i);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ w63 autoType(hd3 hd3Var, long j) {
        return super.autoType(hd3Var, j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReader(String str) {
        return super.getFieldReader(str);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object readObject(xf2 xf2Var, long j) {
        return super.readObject(xf2Var, j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ boolean setFieldValue(Object obj, String str, long j, long j2) {
        return super.setFieldValue(obj, str, j, j2);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(Collection collection) {
        return super.createInstance(collection);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(Map map, long j) {
        return super.createInstance(map, j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(Map map, xf2$d... xf2_dArr) {
        return super.createInstance(map, xf2_dArr);
    }

    public static Map parseMap(DefaultJSONParser defaultJSONParser, Map<String, Object> map, Type type, Object obj) {
        return parseMap(defaultJSONParser, map, type, obj, 0);
    }

    public static Object parseMap(DefaultJSONParser defaultJSONParser, Map<Object, Object> map, Type type, Type type2, Object obj) {
        defaultJSONParser.getRawReader().v1(map, type, type2, 0L);
        return map;
    }
}
