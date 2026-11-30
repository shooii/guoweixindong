package com.alibaba.fastjson.serializer;

import defpackage.cz3;
import defpackage.ez3;
import defpackage.gm1;
import defpackage.ig2;
import defpackage.m85;
import defpackage.op1;
import defpackage.s33;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ListSerializer implements ObjectSerializer {
    public static final ListSerializer instance = new ListSerializer();

    private ListSerializer() {
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ long getFeatures() {
        return super.getFeatures();
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ gm1 getFieldWriter(long j) {
        return super.getFieldWriter(j);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ List getFieldWriters() {
        return super.getFieldWriters();
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ boolean hasFilter(ig2 ig2Var) {
        return super.hasFilter(ig2Var);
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
    public final void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        ig2 ig2Var = jSONSerializer.out.raw;
        if (obj == null) {
            ig2Var.K0();
        } else {
            ig2Var.G0((List) obj);
        }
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

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ gm1 getFieldWriter(String str) {
        return super.getFieldWriter(str);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer, defpackage.be3
    public /* bridge */ /* synthetic */ void write(ig2 ig2Var, Object obj) {
        super.write(ig2Var, obj);
    }

    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type) throws IOException {
        ig2 ig2Var = jSONSerializer.out.raw;
        if (obj == null) {
            ig2Var.K0();
        } else {
            ig2Var.G0((List) obj);
        }
    }
}
