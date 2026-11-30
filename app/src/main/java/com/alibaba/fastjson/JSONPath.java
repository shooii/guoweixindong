package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.TypeUtils;
import defpackage.oe2;
import defpackage.xf2;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONPath {
    private final oe2 path;

    private JSONPath(oe2 oe2Var) {
        this.path = oe2Var;
    }

    public static void arrayAdd(Object obj, String str, Object... objArr) {
        oe2.j(str).a(obj, objArr);
    }

    public static JSONPath compile(String str) {
        if (str != null) {
            return new JSONPath(oe2.j(str));
        }
        throw new JSONException("jsonpath can not be null");
    }

    public static boolean contains(Object obj, String str) {
        return oe2.j(str).b(obj);
    }

    public static Object eval(Object obj, String str) {
        return oe2.j(str).c(obj);
    }

    public static Object extract(String str, String str2) {
        return oe2.j(str2).d(xf2.g1(str));
    }

    public static Map<String, Object> paths(Object obj) {
        return oe2.l(obj);
    }

    public static <T> T read(String str, String str2, Type type) {
        return (T) TypeUtils.cast(oe2.j(str2).d(xf2.g1(str)), type, ParserConfig.global);
    }

    public static boolean remove(Object obj, String str) {
        return oe2.j(str).n(obj);
    }

    public static boolean set(Object obj, String str, Object obj2) {
        oe2.j(str).o(obj, obj2);
        return true;
    }

    public String getPath() {
        return this.path.toString();
    }

    public Object eval(Object obj) {
        return this.path.c(obj);
    }

    public boolean set(Object obj, Object obj2) {
        this.path.o(obj, obj2);
        return true;
    }

    public static <T> T read(String str, String str2, Type type, ParserConfig parserConfig) {
        return (T) TypeUtils.cast(oe2.j(str2).d(xf2.g1(str)), type, parserConfig);
    }

    public static Object read(String str, String str2) {
        return oe2.e(str, str2);
    }
}
