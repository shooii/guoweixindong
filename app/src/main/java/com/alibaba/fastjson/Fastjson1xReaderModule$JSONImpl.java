package com.alibaba.fastjson;

import defpackage.hd3;
import defpackage.ri1;
import defpackage.w63;
import defpackage.xf2;
import defpackage.xf2$c;
import defpackage.xf2$d;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Fastjson1xReaderModule$JSONImpl implements w63 {
    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ void acceptExtra(Object obj, String str, Object obj2) {
        super.acceptExtra(obj, str, obj2);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ w63 autoType(xf2$c xf2_c, long j) {
        return super.autoType(xf2_c, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance() {
        return super.createInstance();
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstanceNoneDefaultConstructor(Map map) {
        return super.createInstanceNoneDefaultConstructor(map);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Function getBuildFunction() {
        return super.getBuildFunction();
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ long getFeatures() {
        return super.getFeatures();
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReader(long j) {
        return super.getFieldReader(j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReaderLCase(long j) {
        return super.getFieldReaderLCase(j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ String getTypeKey() {
        return super.getTypeKey();
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ long getTypeKeyHash() {
        return super.getTypeKeyHash();
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readArrayMappingJSONBObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readArrayMappingObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readArrayMappingObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return super.readJSONBObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.D0()) {
            return xf2Var.q1(JSONObject.class);
        }
        if (xf2Var.t0()) {
            return xf2Var.q1(JSONArray.class);
        }
        throw new JSONException("read json error");
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ boolean setFieldValue(Object obj, String str, long j, int i) {
        return super.setFieldValue(obj, str, j, i);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ w63 autoType(hd3 hd3Var, long j) {
        return super.autoType(hd3Var, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ ri1 getFieldReader(String str) {
        return super.getFieldReader(str);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ boolean setFieldValue(Object obj, String str, long j, long j2) {
        return super.setFieldValue(obj, str, j, j2);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(Map map, long j) {
        return super.createInstance(map, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(Map map, xf2$d... xf2_dArr) {
        return super.createInstance(map, xf2_dArr);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readObject(xf2 xf2Var, long j) {
        return super.readObject(xf2Var, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readObject(xf2 xf2Var) {
        return super.readObject(xf2Var);
    }
}
