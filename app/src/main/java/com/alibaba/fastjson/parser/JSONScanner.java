package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import defpackage.bo0;
import defpackage.xf2;
import defpackage.xf2$d;
import java.io.Closeable;
import java.math.BigDecimal;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONScanner extends JSONLexerBase implements Closeable {
    protected Calendar calendar;
    private boolean orderedField;
    private final xf2 reader;
    protected String str;
    private String strVal;
    protected int token;

    public JSONScanner(String str, int i) {
        this.reader = xf2.h1(str, JSON.createReadContext(i, new Feature[0]));
    }

    public void config(Feature feature, boolean z) {
        xf2$d xf2_d;
        boolean z2 = true;
        switch (JSONScanner$1.$SwitchMap$com$alibaba$fastjson$parser$Feature[feature.ordinal()]) {
            case 1:
                xf2_d = xf2$d.AllowUnQuotedFieldNames;
                z2 = false;
                break;
            case 2:
                xf2_d = xf2$d.SupportArrayToBean;
                z2 = false;
                break;
            case 3:
                xf2_d = xf2$d.SupportSmartMatch;
                break;
            case 4:
                xf2_d = xf2$d.SupportAutoType;
                z2 = false;
                break;
            case 5:
                xf2_d = xf2$d.NonStringKeyAsString;
                z2 = false;
                break;
            case 6:
                xf2_d = xf2$d.ErrorOnEnumNotMatch;
                z2 = false;
                break;
            case 7:
                xf2_d = xf2$d.SupportClassForName;
                z2 = false;
                break;
            case 8:
                xf2_d = xf2$d.ErrorOnNotSupportAutoType;
                z2 = false;
                break;
            case 9:
                xf2_d = xf2$d.UseNativeObject;
                z2 = false;
                break;
            case 10:
                xf2_d = xf2$d.UseBigDecimalForDoubles;
                break;
            case 11:
                this.orderedField = z;
            default:
                xf2_d = null;
                z2 = false;
                break;
        }
        if (xf2_d == null) {
            return;
        }
        if (z2) {
            z = !z;
        }
        this.reader.b0().b(xf2_d, z);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public BigDecimal decimalValue() {
        return this.reader.Z();
    }

    public Calendar getCalendar() {
        return this.calendar;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public char getCurrent() {
        return this.reader.U();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public xf2 getReader() {
        return this.reader;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public int intValue() {
        return this.reader.d0();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean isBlankInput() {
        return this.reader.w0();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean isEOF() {
        return this.reader.w0();
    }

    public boolean isEnabled(Feature feature) {
        xf2$d xf2_d;
        switch (JSONScanner$1.$SwitchMap$com$alibaba$fastjson$parser$Feature[feature.ordinal()]) {
            case 1:
                xf2_d = xf2$d.AllowUnQuotedFieldNames;
                break;
            case 2:
                xf2_d = xf2$d.SupportArrayToBean;
                break;
            case 3:
                return !this.reader.v0(xf2$d.SupportSmartMatch);
            case 4:
                xf2_d = xf2$d.SupportAutoType;
                break;
            case 5:
                xf2_d = xf2$d.NonStringKeyAsString;
                break;
            case 6:
                xf2_d = xf2$d.ErrorOnEnumNotMatch;
                break;
            case 7:
                xf2_d = xf2$d.SupportClassForName;
                break;
            case 8:
                xf2_d = xf2$d.ErrorOnNotSupportAutoType;
                break;
            case 9:
                xf2_d = xf2$d.UseNativeObject;
                break;
            case 10:
                return !this.reader.v0(xf2$d.UseBigDecimalForDoubles);
            default:
                xf2_d = null;
                break;
        }
        if (xf2_d == null) {
            return true;
        }
        return this.reader.v0(xf2_d);
    }

    public boolean isOrderedField() {
        return this.orderedField;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public long longValue() {
        return this.reader.f0();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken() {
        this.strVal = null;
        char cU = this.reader.U();
        switch (cU) {
            case JSONToken.HEX /* 26 */:
                this.token = 20;
                return;
            case '\"':
            case '\'':
                this.strVal = this.reader.E2();
                this.token = 4;
                return;
            case '+':
            case '-':
                break;
            case '[':
                this.reader.N0();
                this.token = 14;
                return;
            case ']':
                this.reader.N0();
                this.token = 15;
                return;
            case 'f':
            case 't':
                this.token = this.reader.F1() ? 6 : 7;
                return;
            case 'n':
                this.reader.u2();
                this.token = 8;
                return;
            case '{':
                this.reader.N0();
                this.token = 12;
                return;
            case '}':
                this.reader.N0();
                this.token = 13;
                return;
            default:
                switch (cU) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        break;
                    case ':':
                        this.reader.N0();
                        this.token = 17;
                        return;
                    default:
                        if (!this.reader.Z0()) {
                            throw new JSONException("not support operation");
                        }
                        return;
                }
                break;
        }
        Number numberW2 = this.reader.w2();
        if ((numberW2 instanceof BigDecimal) || (numberW2 instanceof Float) || (numberW2 instanceof Double)) {
            this.token = 3;
        } else {
            this.token = 2;
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        String str = this.str;
        if (str == null) {
            throw new JSONException("UnsupportedOperation");
        }
        try {
            long jU0 = bo0.u0(str);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jU0);
            this.calendar = calendar;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String stringVal() {
        return this.strVal;
    }

    public int token() {
        return this.token;
    }

    public JSONScanner(String str) {
        this.reader = xf2.g1(str);
        this.str = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public JSONScanner(xf2 xf2Var) {
        this.reader = xf2Var;
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken(int i) {
        nextToken();
    }
}
