package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;
import defpackage.ae2;
import defpackage.pd2;
import defpackage.xf2;
import defpackage.xf2$c;
import defpackage.xf2$d;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONReader implements Closeable {
    private final Reader input;
    private final xf2 raw;

    public JSONReader(Reader reader, Feature... featureArr) {
        xf2$c xf2_cCreateReadContext = JSON.createReadContext(JSON.DEFAULT_PARSER_FEATURE, featureArr);
        this.raw = xf2.f1(reader, xf2_cCreateReadContext);
        this.input = reader;
        for (Feature feature : featureArr) {
            if (feature == Feature.SupportArrayToBean) {
                xf2_cCreateReadContext.c(xf2$d.SupportArrayToBean);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.input.close();
    }

    public void config(Feature feature, boolean z) {
        xf2$d xf2_d;
        int i = JSONReader$1.$SwitchMap$com$alibaba$fastjson$parser$Feature[feature.ordinal()];
        if (i == 1) {
            xf2_d = xf2$d.SupportArrayToBean;
        } else if (i != 2) {
            xf2_d = i != 3 ? null : xf2$d.SupportAutoType;
        } else {
            xf2_d = xf2$d.UseNativeObject;
        }
        if (xf2_d == null) {
            return;
        }
        this.raw.b0().b(xf2_d, z);
    }

    public void endArray() {
        if (!this.raw.O0()) {
            throw new JSONException("not support operation");
        }
        this.raw.Q0();
    }

    public void endObject() {
        boolean zB1 = this.raw.b1();
        xf2 xf2Var = this.raw;
        if (!zB1) {
            throw new JSONException(xf2Var.s0("not support operation"));
        }
        xf2Var.Q0();
    }

    public Locale getLocal() {
        return this.raw.b0().i();
    }

    public TimeZone getTimeZone() {
        return this.raw.b0().p();
    }

    public boolean hasNext() {
        char cU;
        return (this.raw.w0() || (cU = this.raw.U()) == ']' || cU == '}') ? false : true;
    }

    public Integer readInteger() {
        this.raw.T0(':');
        return this.raw.S1();
    }

    public Long readLong() {
        this.raw.T0(':');
        return this.raw.U1();
    }

    public <T> T readObject(Class<T> cls) {
        this.raw.T0(':');
        try {
            return (T) this.raw.q1(cls);
        } catch (ae2 e) {
            pd2.a(e.getMessage(), e.getCause());
            return null;
        }
    }

    public String readString() {
        this.raw.T0(':');
        return this.raw.E2();
    }

    public void setLocale(Locale locale) {
        this.raw.b0().v(locale);
    }

    public void setTimzeZone(TimeZone timeZone) {
        this.raw.b0().x(timeZone);
    }

    public void startArray() {
        this.raw.T0(':');
        if (!this.raw.P0()) {
            throw new JSONException("not support operation");
        }
    }

    public void startObject() {
        this.raw.T0(':');
        if (!this.raw.c1()) {
            throw new JSONException("not support operation");
        }
    }

    public Object readObject() {
        this.raw.T0(':');
        return this.raw.w1();
    }

    public void readObject(Object obj) {
        this.raw.T0(':');
        this.raw.A2(obj, new xf2$d[0]);
    }

    public JSONReader(Reader reader) {
        this(reader, new Feature[0]);
    }
}
