package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import defpackage.ig2;
import defpackage.ig2$b;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SerializeWriter implements Cloneable {
    final SerializeWriter$ListWrapper<AfterFilter> afterFilters;
    final SerializeWriter$ListWrapper<BeforeFilter> beforeFilters;
    SerializeConfig config;
    final SerializeWriter$ListWrapper<NameFilter> nameFilters;
    final SerializeWriter$ListWrapper<PropertyFilter> propertyFilters;
    final ig2 raw;
    final SerializeWriter$ListWrapper<ValueFilter> valueFilters;

    public SerializeWriter(ig2 ig2Var) {
        this.raw = ig2Var;
        this.propertyFilters = new SerializeWriter$ListWrapper<>(this);
        this.valueFilters = new SerializeWriter$ListWrapper<>(this);
        this.nameFilters = new SerializeWriter$ListWrapper<>(this);
        this.beforeFilters = new SerializeWriter$ListWrapper<>(this);
        this.afterFilters = new SerializeWriter$ListWrapper<>(this);
    }

    public SerializeWriter append(char c) {
        this.raw.K1(c);
        return this;
    }

    public void close() {
        this.raw.close();
    }

    public List<AfterFilter> getAfterFilters() {
        return this.afterFilters;
    }

    public List<BeforeFilter> getBeforeFilters() {
        return this.beforeFilters;
    }

    public List<NameFilter> getNameFilters() {
        return this.nameFilters;
    }

    public List<PropertyFilter> getPropertyFilters() {
        return this.propertyFilters;
    }

    public List<ValueFilter> getValueFilters() {
        return this.valueFilters;
    }

    public boolean isEnabled(SerializerFeature serializerFeature) {
        ig2$b ig2_b;
        switch (SerializeWriter$1.$SwitchMap$com$alibaba$fastjson$serializer$SerializerFeature[serializerFeature.ordinal()]) {
            case 1:
                ig2_b = ig2$b.BeanToArray;
                break;
            case 2:
                ig2_b = ig2$b.WriteMapNullValue;
                break;
            case 3:
                ig2_b = ig2$b.WriteEnumUsingToString;
                break;
            case 4:
                ig2_b = ig2$b.WriteEnumsUsingName;
                break;
            case 5:
                ig2_b = ig2$b.WriteNullListAsEmpty;
                break;
            case 6:
                ig2_b = ig2$b.WriteNullStringAsEmpty;
                break;
            case 7:
                ig2_b = ig2$b.WriteNullNumberAsZero;
                break;
            case 8:
                ig2_b = ig2$b.WriteNullBooleanAsFalse;
                break;
            case 9:
                ig2_b = ig2$b.WriteClassName;
                break;
            case 10:
                ig2_b = ig2$b.NotWriteRootClassName;
                break;
            case 11:
                ig2_b = ig2$b.WriteNonStringKeyAsString;
                break;
            case 12:
                ig2_b = ig2$b.NotWriteDefaultValue;
                break;
            case 13:
                ig2_b = ig2$b.BrowserCompatible;
                break;
            case 14:
                ig2_b = ig2$b.BrowserSecure;
                break;
            case 15:
                ig2_b = ig2$b.IgnoreNonFieldGetter;
                break;
            case 16:
                ig2_b = ig2$b.WriteNonStringValueAsString;
                break;
            case 17:
                ig2_b = ig2$b.IgnoreErrorGetter;
                break;
            case 18:
                ig2_b = ig2$b.WriteBigDecimalAsPlain;
                break;
            default:
                ig2_b = null;
                break;
        }
        if (ig2_b != null) {
            return this.raw.b0(ig2_b);
        }
        return false;
    }

    public byte[] toBytes(String str) {
        return this.raw.R(Charset.forName(str));
    }

    public String toString() {
        return this.raw.toString();
    }

    public void write(int i) {
        this.raw.K1((char) i);
    }

    public void writeFieldName(String str) {
        this.raw.B1(str);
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

    public void writeString(String str) {
        this.raw.S1(str);
    }

    public void writeTo(Writer writer) throws IOException {
        this.raw.k(writer);
    }

    public void writeNull(SerializerFeature serializerFeature) {
        this.raw.G1();
    }

    public void write(String str) {
        this.raw.L1(str);
    }

    public void write(char c) {
        this.raw.K1(c);
    }

    public byte[] toBytes(Charset charset) {
        return this.raw.R(charset);
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this(ig2.r0(JSON.createWriteContext(SerializeConfig.global, JSON.DEFAULT_PARSER_FEATURE, serializerFeatureArr)));
    }

    public SerializeWriter(SerializeConfig serializeConfig, SerializerFeature... serializerFeatureArr) {
        this(ig2.r0(JSON.createWriteContext(serializeConfig, JSON.DEFAULT_PARSER_FEATURE, serializerFeatureArr)));
        this.config = serializeConfig;
    }

    public SerializeWriter() {
        this(ig2.q0());
    }
}
