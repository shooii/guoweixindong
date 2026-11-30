package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import defpackage.ut0;
import defpackage.xf2;
import defpackage.xf2$d;
import java.io.Closeable;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DefaultJSONParser implements Closeable {
    private final ParserConfig config;
    private Object input;
    private final JSONScanner lexer;
    private final xf2 reader;

    public DefaultJSONParser(Object obj, JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.lexer = (JSONScanner) jSONLexer;
        this.reader = jSONLexer.getReader();
        this.config = parserConfig;
        this.input = obj;
    }

    public final void accept(int i) {
        char c;
        if (i == 2 || i == 3) {
            char cU = this.reader.U();
            if (cU != '-' && cU != '+' && (cU < '0' || cU > '9')) {
                ut0.a("syntax error, expect int, actual ", this.reader.U());
                return;
            }
            Number numberW2 = this.reader.w2();
            if ((numberW2 instanceof Integer) || (numberW2 instanceof Long) || (numberW2 instanceof BigInteger)) {
                if (i == 2) {
                    return;
                }
            } else if (i == 3) {
                return;
            }
            ut0.a("syntax error, expect int, actual ", this.reader.U());
            return;
        }
        if (i == 4) {
            char cU2 = this.reader.U();
            if (cU2 == '\"' || cU2 == '\'') {
                this.reader.E2();
                return;
            } else {
                throw new JSONException("syntax error, expect string, actual " + cU2);
            }
        }
        if (i == 6) {
            if (this.reader.V0('t', 'r', 'u', 'e')) {
                return;
            }
            ut0.a("syntax error, expect true, actual ", this.reader.U());
            return;
        }
        if (i == 7) {
            if (this.reader.W0('f', 'a', 'l', 's', 'e')) {
                return;
            }
            ut0.a("syntax error, expect false, actual ", this.reader.U());
            return;
        }
        if (i == 8) {
            if (this.reader.Z0()) {
                return;
            }
            ut0.a("syntax error, expect false, actual ", this.reader.U());
            return;
        }
        if (i == 21) {
            if (this.reader.d1()) {
                return;
            }
            ut0.a("syntax error, expect set, actual ", this.reader.U());
            return;
        }
        if (i != 25) {
            switch (i) {
                case 10:
                    c = '(';
                    break;
                case 11:
                    c = ')';
                    break;
                case 12:
                    c = '{';
                    break;
                case 13:
                    c = '}';
                    break;
                case 14:
                    c = '[';
                    break;
                case 15:
                    c = ']';
                    break;
                case 16:
                    if (this.reader.q0() || this.reader.Q0()) {
                        return;
                    }
                    ut0.a("syntax error, expect ',', actual ", this.reader.U());
                    return;
                case 17:
                    c = ':';
                    break;
                default:
                    throw new JSONException("not support accept token " + JSONToken.name(i));
            }
        } else {
            c = '.';
        }
        if (this.reader.T0(c)) {
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + this.reader.U());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.reader.close();
    }

    public void config(Feature feature, boolean z) {
        this.lexer.config(feature, z);
    }

    public ParserConfig getConfig() {
        return this.config;
    }

    public String getInput() {
        Object obj = this.input;
        return obj instanceof char[] ? new String((char[]) obj) : obj.toString();
    }

    public JSONLexer getLexer() {
        return this.lexer;
    }

    public xf2 getRawReader() {
        return this.reader;
    }

    public void handleResolveTasks(Object obj) {
        this.reader.p0(obj);
    }

    @Deprecated
    public void handleResovleTask(Object obj) {
        this.reader.p0(obj);
    }

    public boolean isEnabled(Feature feature) {
        return this.lexer.isEnabled(feature);
    }

    public Object parse() {
        return this.reader.w1();
    }

    public final void parseArray(Collection collection) {
        this.reader.z1(collection, Object.class);
    }

    public JSONObject parseObject() {
        if (this.reader.Z0()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.lexer.isOrderedField());
        this.reader.u1(jSONObject, 0L);
        return jSONObject;
    }

    @Deprecated
    public Object parse(Object obj) {
        return this.reader.w1();
    }

    public void parseArray(Type type, Collection collection) {
        this.reader.z1(collection, type);
    }

    public void parseArray(Class<?> cls, Collection collection) {
        this.reader.z1(collection, cls);
    }

    public Object[] parseArray(Type[] typeArr) {
        return this.reader.A1(typeArr);
    }

    public <T> List<T> parseArray(Class<T> cls) {
        return this.reader.y1(cls);
    }

    public DefaultJSONParser(String str) {
        this(xf2.g1(str), ParserConfig.global);
        this.input = str;
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(xf2.g1(str), parserConfig);
    }

    public DefaultJSONParser(xf2 xf2Var, ParserConfig parserConfig) {
        this.reader = xf2Var;
        this.config = parserConfig;
        this.lexer = new JSONScanner(xf2Var);
    }

    public <T> T parseObject(Type type) {
        return (T) this.reader.r1(type);
    }

    public void parseObject(Object obj) {
        this.reader.A2(obj, new xf2$d[0]);
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) this.reader.q1(cls);
    }
}
