package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import defpackage.he2;
import defpackage.ig2;
import defpackage.ig2$a;
import defpackage.ig2$b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONSerializer {
    SerialContext context;
    public final SerializeWriter out;
    final ig2 raw;

    public JSONSerializer(SerializeConfig serializeConfig) {
        this(new SerializeWriter(serializeConfig, new SerializerFeature[0]));
    }

    public void config(SerializerFeature serializerFeature, boolean z) {
        if (!z) {
            he2.a("not support");
            return;
        }
        ig2$a ig2_aS = this.raw.S();
        switch (JSONSerializer$1.$SwitchMap$com$alibaba$fastjson$serializer$SerializerFeature[serializerFeature.ordinal()]) {
            case 1:
                ig2_aS.C("iso8601");
                break;
            case 2:
                ig2_aS.b(ig2$b.WriteNulls);
                break;
            case 3:
                ig2_aS.b(ig2$b.WriteNullListAsEmpty);
                break;
            case 4:
                ig2_aS.b(ig2$b.WriteNullStringAsEmpty);
                break;
            case 5:
                ig2_aS.b(ig2$b.WriteNullNumberAsZero);
                break;
            case 6:
                ig2_aS.b(ig2$b.WriteNullBooleanAsFalse);
                break;
            case 7:
                ig2_aS.b(ig2$b.BrowserCompatible);
                break;
            case 8:
                ig2_aS.b(ig2$b.BrowserSecure);
                break;
            case 9:
                ig2_aS.b(ig2$b.WriteClassName);
                break;
            case 10:
                ig2_aS.b(ig2$b.WriteNonStringValueAsString);
                break;
            case 11:
                ig2_aS.b(ig2$b.WriteEnumUsingToString);
                break;
            case 12:
                ig2_aS.b(ig2$b.NotWriteRootClassName);
                break;
            case 13:
                ig2_aS.b(ig2$b.IgnoreErrorGetter);
                break;
            case 14:
                ig2_aS.C(JSON.DEFFAULT_DATE_FORMAT);
                break;
            case 15:
                ig2_aS.b(ig2$b.BeanToArray);
                break;
            case 16:
                ig2_aS.b(ig2$b.UseSingleQuotes);
                break;
        }
    }

    public List<AfterFilter> getAfterFilters() {
        return this.out.getAfterFilters();
    }

    public List<BeforeFilter> getBeforeFilters() {
        return this.out.getBeforeFilters();
    }

    public SerialContext getContext() {
        return this.context;
    }

    public SerializeConfig getMapping() {
        return this.out.config;
    }

    public List<NameFilter> getNameFilters() {
        return this.out.getNameFilters();
    }

    public ObjectSerializer getObjectWriter(Class<?> cls) {
        return this.out.config.getObjectWriter(cls);
    }

    public List<PropertyFilter> getPropertyFilters() {
        return this.out.getPropertyFilters();
    }

    public List<ValueFilter> getValueFilters() {
        return this.out.getValueFilters();
    }

    public SerializeWriter getWriter() {
        return this.out;
    }

    public void setContext(SerialContext serialContext) {
        this.context = serialContext;
    }

    public String toString() {
        return this.raw.toString();
    }

    public void write(boolean z) {
        this.raw.O0(z);
    }

    public final void writeAs(Object obj, Class cls) {
        this.raw.V(cls).write(this.raw, 0);
    }

    public void writeInt(int i) {
        this.raw.m1(i);
    }

    public void writeLong(long j) {
        this.raw.q1(j);
    }

    public void writeNull() {
        this.raw.G1();
    }

    public void write(String str) {
        this.raw.S1(str);
    }

    public final void write(Object obj) {
        this.raw.J0(obj);
    }

    public static void write(SerializeWriter serializeWriter, Object obj) {
        serializeWriter.raw.J0(obj);
    }

    public JSONSerializer() {
        this(new SerializeWriter());
    }

    public JSONSerializer(ig2 ig2Var) {
        this(new SerializeWriter(ig2Var));
    }

    public JSONSerializer(SerializeWriter serializeWriter) {
        this.out = serializeWriter;
        this.raw = serializeWriter.raw;
    }

    public JSONSerializer(SerializeWriter serializeWriter, SerializeConfig serializeConfig) {
        this.out = serializeWriter;
        this.raw = serializeWriter.raw;
    }
}
