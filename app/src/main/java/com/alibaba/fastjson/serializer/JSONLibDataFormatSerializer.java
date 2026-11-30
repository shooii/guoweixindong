package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONObject;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import defpackage.cz3;
import defpackage.ez3;
import defpackage.gm1;
import defpackage.ig2;
import defpackage.m85;
import defpackage.op1;
import defpackage.s33;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONLibDataFormatSerializer implements ObjectSerializer {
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
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        if (obj == null) {
            jSONSerializer.out.writeNull();
            return;
        }
        Date date = (Date) obj;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put2("date", (Object) Integer.valueOf(date.getDate()));
        jSONObject.put2("day", (Object) Integer.valueOf(date.getDay()));
        jSONObject.put2("hours", (Object) Integer.valueOf(date.getHours()));
        jSONObject.put2("minutes", (Object) Integer.valueOf(date.getMinutes()));
        jSONObject.put2("month", (Object) Integer.valueOf(date.getMonth()));
        jSONObject.put2("seconds", (Object) Integer.valueOf(date.getSeconds()));
        jSONObject.put2(DeepLinkPresetEvent.UMEventParamTime, (Object) Long.valueOf(date.getTime()));
        jSONObject.put2("timezoneOffset", (Object) Integer.valueOf(date.getTimezoneOffset()));
        jSONObject.put2("year", (Object) Integer.valueOf(date.getYear()));
        jSONSerializer.write(jSONObject);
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
}
