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
public class JavaBeanDeserializer implements ObjectDeserializer {
    final w63 objectReader;

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this.objectReader = (parserConfig == null ? ParserConfig.global : parserConfig).getProvider().p(type != null ? type : cls);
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
        return (T) this.objectReader.readObject(defaultJSONParser.getRawReader(), type, obj, 0L);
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
}
