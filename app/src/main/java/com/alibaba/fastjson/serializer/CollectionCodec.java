package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import defpackage.cz3;
import defpackage.ez3;
import defpackage.gm1;
import defpackage.hd3;
import defpackage.ig2;
import defpackage.m85;
import defpackage.op1;
import defpackage.ri1;
import defpackage.s33;
import defpackage.w63;
import defpackage.xf2;
import defpackage.xf2$c;
import defpackage.xf2$d;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CollectionCodec implements ObjectSerializer, ObjectDeserializer {
    public static final CollectionCodec instance = new CollectionCodec();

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
    public Object deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        xf2 reader = defaultJSONParser.getLexer().getReader();
        return reader.b0().j(type).readObject(reader, type, obj, 0L);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ Function getBuildFunction() {
        return super.getBuildFunction();
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public long getFeatures() {
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReader(long j) {
        return super.getFieldReader(j);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer, defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReaderLCase(long j) {
        return super.getFieldReaderLCase(j);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ gm1 getFieldWriter(long j) {
        return super.getFieldWriter(j);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ List getFieldWriters() {
        return super.getFieldWriters();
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

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ boolean hasFilter(ig2 ig2Var) {
        return super.hasFilter(ig2Var);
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

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void setFilter(op1 op1Var) {
        super.setFilter(op1Var);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void setNameFilter(s33 s33Var) {
        super.setNameFilter(s33Var);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void setPropertyFilter(cz3 cz3Var) {
        super.setPropertyFilter(cz3Var);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void setPropertyPreFilter(ez3 ez3Var) {
        super.setPropertyPreFilter(ez3Var);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void setValueFilter(m85 m85Var) {
        super.setValueFilter(m85Var);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        ig2 ig2Var = jSONSerializer.out.raw;
        ig2Var.S().l(obj.getClass()).write(ig2Var, obj, obj2, type, 0L);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void writeArrayMapping(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        super.writeArrayMapping(ig2Var, obj, obj2, type, j);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void writeArrayMappingJSONB(ig2 ig2Var, Object obj) {
        super.writeArrayMappingJSONB(ig2Var, obj);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        super.writeJSONB(ig2Var, obj, obj2, type, j);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ boolean writeTypeInfo(ig2 ig2Var) {
        return super.writeTypeInfo(ig2Var);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void writeWithFilter(ig2 ig2Var, Object obj) {
        super.writeWithFilter(ig2Var, obj);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void writeArrayMappingJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        super.writeArrayMappingJSONB(ig2Var, obj, obj2, type, j);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void writeWithFilter(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        super.writeWithFilter(ig2Var, obj, obj2, type, j);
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

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ gm1 getFieldWriter(String str) {
        return super.getFieldWriter(str);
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

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void write(ig2 ig2Var, Object obj) {
        super.write(ig2Var, obj);
    }
}
