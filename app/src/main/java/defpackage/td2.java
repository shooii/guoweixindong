package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface td2 {
    static boolean a(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarG1 = xf2.g1(str);
                try {
                    if (!xf2VarG1.D0()) {
                        xf2VarG1.close();
                        return false;
                    }
                    xf2VarG1.P2();
                    boolean zW0 = xf2VarG1.w0();
                    xf2VarG1.close();
                    return zW0;
                } catch (Throwable th) {
                    if (xf2VarG1 != null) {
                        try {
                            xf2VarG1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (ae2 unused) {
            }
        }
        return false;
    }

    static List b(String str, Class cls, xf2$d... xf2_dArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cD = ce2.d(xf2_dArr);
        xf2 xf2VarH1 = xf2.h1(str, xf2_cD);
        try {
            List listY1 = xf2VarH1.y1(cls);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(listY1);
            }
            if (xf2VarH1.d != 26 && (xf2_cD.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return listY1;
        } catch (Throwable th) {
            if (xf2VarH1 != null) {
                try {
                    xf2VarH1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static boolean c(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                xf2 xf2VarI1 = xf2.i1(bArr);
                try {
                    xf2VarI1.P2();
                    boolean zW0 = xf2VarI1.w0();
                    xf2VarI1.close();
                    return zW0;
                } catch (Throwable th) {
                    if (xf2VarI1 != null) {
                        try {
                            xf2VarI1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (ae2 unused) {
            }
        }
        return false;
    }

    static Object d(String str, Type type) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        hd3 hd3VarI = ce2.i();
        xf2$c xf2_c = new xf2$c(hd3VarI);
        w63 w63VarQ = hd3VarI.q(type, (ce2.d & xf2$d.FieldBased.mask) != 0);
        xf2 xf2VarH1 = xf2.h1(str, xf2_c);
        try {
            Object object = w63VarQ.readObject(xf2VarH1, type, null, 0L);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(object);
            }
            if (xf2VarH1.d != 26 && (xf2_c.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return object;
        } catch (Throwable th) {
            if (xf2VarH1 == null) {
                throw th;
            }
            try {
                xf2VarH1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static Object e(String str, Class cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        hd3 hd3VarI = ce2.i();
        xf2$c xf2_c = new xf2$c(hd3VarI);
        w63 w63VarQ = hd3VarI.q(cls, (ce2.d & xf2$d.FieldBased.mask) != 0);
        xf2 xf2VarH1 = xf2.h1(str, xf2_c);
        try {
            Object object = w63VarQ.readObject(xf2VarH1, cls, null, 0L);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(object);
            }
            if (xf2VarH1.d != 26 && (xf2_c.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return object;
        } catch (Throwable th) {
            if (xf2VarH1 == null) {
                throw th;
            }
            try {
                xf2VarH1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static Object f(String str, Type type, xf2$d... xf2_dArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cD = ce2.d(xf2_dArr);
        w63 w63VarJ = xf2_cD.j(type);
        xf2 xf2VarH1 = xf2.h1(str, xf2_cD);
        try {
            Object object = w63VarJ.readObject(xf2VarH1, type, null, 0L);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(object);
            }
            if (xf2VarH1.d != 26 && (xf2_cD.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return object;
        } catch (Throwable th) {
            if (xf2VarH1 == null) {
                throw th;
            }
            try {
                xf2VarH1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static Object g(Object obj) {
        return h(obj, null);
    }

    static Object h(Object obj, ig2$b... ig2_bArr) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof ie2) {
            return obj;
        }
        if (obj instanceof vd2) {
            return obj;
        }
        ig2$a ig2_aE = ig2_bArr == null ? ce2.e() : ce2.f(ig2_bArr);
        Class<?> cls = obj.getClass();
        be3 be3VarM = ig2_aE.m(cls, cls);
        if ((be3VarM instanceof ce3) && !ig2_aE.x(ig2$b.ReferenceDetection)) {
            return ((ce3) be3VarM).b(obj);
        }
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_aE);
            try {
                be3VarM.write(ig2VarR0, obj, null, null, 0L);
                String string = ig2VarR0.toString();
                ig2VarR0.close();
                return parse(string);
            } catch (Throwable th) {
                if (ig2VarR0 == null) {
                    throw th;
                }
                try {
                    ig2VarR0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (NullPointerException | NumberFormatException e) {
            od2.a("toJSONString error", e);
            return null;
        }
    }

    static Object i(InputStream inputStream, Type type, xf2$d... xf2_dArr) {
        if (inputStream == null) {
            return null;
        }
        xf2$c xf2_cB = ce2.b();
        xf2_cB.c(xf2_dArr);
        w63 w63VarJ = xf2_cB.j(type);
        xf2 xf2VarE1 = xf2.e1(inputStream, StandardCharsets.UTF_8, xf2_cB);
        try {
            if (xf2VarE1.w0()) {
                xf2VarE1.close();
                return null;
            }
            Object object = w63VarJ.readObject(xf2VarE1, type, null, 0L);
            if (xf2VarE1.b != null) {
                xf2VarE1.p0(object);
            }
            if (xf2VarE1.d != 26 && (xf2_cB.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarE1.s0("input not end"));
            }
            xf2VarE1.close();
            return object;
        } catch (Throwable th) {
            if (xf2VarE1 == null) {
                throw th;
            }
            try {
                xf2VarE1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static Object j(String str, z45 z45Var, xf2$d... xf2_dArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cD = ce2.d(xf2_dArr);
        Type typeD = z45Var.d();
        w63 w63VarQ = xf2_cD.w.q(typeD, (xf2_cD.p & xf2$d.FieldBased.mask) != 0);
        xf2 xf2VarH1 = xf2.h1(str, xf2_cD);
        try {
            Object object = w63VarQ.readObject(xf2VarH1, typeD, null, 0L);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(object);
            }
            if (xf2VarH1.d != 26 && (xf2_cD.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return object;
        } catch (Throwable th) {
            if (xf2VarH1 == null) {
                throw th;
            }
            try {
                xf2VarH1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static ie2 k(InputStream inputStream, Charset charset) {
        if (inputStream == null) {
            return null;
        }
        xf2$c xf2_cB = ce2.b();
        xf2 xf2VarE1 = xf2.e1(inputStream, charset, xf2_cB);
        try {
            if (xf2VarE1.Z0()) {
                xf2VarE1.close();
                return null;
            }
            ie2 ie2Var = new ie2();
            xf2VarE1.u1(ie2Var, 0L);
            if (xf2VarE1.b != null) {
                xf2VarE1.p0(ie2Var);
            }
            if (xf2VarE1.d != 26 && (xf2_cB.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarE1.s0("input not end"));
            }
            xf2VarE1.close();
            return ie2Var;
        } catch (Throwable th) {
            if (xf2VarE1 != null) {
                try {
                    xf2VarE1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static vd2 l(String str, xf2$d... xf2_dArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cD = ce2.d(xf2_dArr);
        xf2 xf2VarH1 = xf2.h1(str, xf2_cD);
        try {
            if (xf2VarH1.Z0()) {
                xf2VarH1.close();
                return null;
            }
            vd2 vd2Var = new vd2();
            xf2VarH1.t1(vd2Var);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(vd2Var);
            }
            if (xf2VarH1.d != 26 && (xf2_cD.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return vd2Var;
        } catch (Throwable th) {
            if (xf2VarH1 != null) {
                try {
                    xf2VarH1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static ie2 m(String str, xf2$d... xf2_dArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cD = ce2.d(xf2_dArr);
        xf2 xf2VarH1 = xf2.h1(str, xf2_cD);
        try {
            if (xf2VarH1.Z0()) {
                xf2VarH1.close();
                return null;
            }
            ie2 ie2Var = new ie2();
            xf2VarH1.u1(ie2Var, 0L);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(ie2Var);
            }
            if (xf2VarH1.d != 26 && (xf2_cD.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return ie2Var;
        } catch (Throwable th) {
            if (xf2VarH1 != null) {
                try {
                    xf2VarH1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static ie2 n(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cB = ce2.b();
        xf2 xf2VarH1 = xf2.h1(str, xf2_cB);
        try {
            if (xf2VarH1.Z0()) {
                xf2VarH1.close();
                return null;
            }
            ie2 ie2Var = new ie2();
            xf2VarH1.u1(ie2Var, 0L);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(ie2Var);
            }
            if (xf2VarH1.d != 26 && (xf2_cB.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return ie2Var;
        } catch (Throwable th) {
            if (xf2VarH1 != null) {
                try {
                    xf2VarH1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static boolean o(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarG1 = xf2.g1(str);
                try {
                    if (!xf2VarG1.t0()) {
                        xf2VarG1.close();
                        return false;
                    }
                    xf2VarG1.P2();
                    boolean zW0 = xf2VarG1.w0();
                    xf2VarG1.close();
                    return zW0;
                } catch (Throwable th) {
                    if (xf2VarG1 != null) {
                        try {
                            xf2VarG1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (ae2 unused) {
            }
        }
        return false;
    }

    static ie2 p(URL url) {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ie2 ie2VarK = k(inputStreamOpenStream, StandardCharsets.UTF_8);
                if (inputStreamOpenStream == null) {
                    return ie2VarK;
                }
                inputStreamOpenStream.close();
                return ie2VarK;
            } catch (Throwable th) {
                if (inputStreamOpenStream != null) {
                    try {
                        inputStreamOpenStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            throw new ae2("JSON#parseObject cannot parse '" + url + "'", e);
        }
    }

    static Object parse(String str) {
        Object object;
        Object obj;
        if (str == null || str.isEmpty()) {
            return null;
        }
        hd3 hd3VarI = ce2.i();
        xf2$c xf2_c = new xf2$c(hd3VarI);
        xf2 xf2VarH1 = xf2.h1(str, xf2_c);
        try {
            char cU = xf2VarH1.U();
            if (xf2_c.s == null && (xf2_c.p & xf2$d.UseNativeObject.mask) == 0 && (cU == '{' || cU == '[')) {
                if (cU == '{') {
                    ie2 ie2Var = new ie2();
                    xf2VarH1.u1(ie2Var, 0L);
                    obj = ie2Var;
                } else {
                    vd2 vd2Var = new vd2();
                    xf2VarH1.t1(vd2Var);
                    obj = vd2Var;
                }
                object = obj;
                if (xf2VarH1.b != null) {
                    xf2VarH1.p0(obj);
                    object = obj;
                }
            } else {
                object = hd3VarI.q(Object.class, false).readObject(xf2VarH1, null, null, 0L);
            }
            if (xf2VarH1.d != 26 && (xf2_c.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return object;
        } catch (Throwable th) {
            if (xf2VarH1 == null) {
                throw th;
            }
            try {
                xf2VarH1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static Object q(String str, Class cls, xf2$d... xf2_dArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cD = ce2.d(xf2_dArr);
        w63 w63VarQ = xf2_cD.w.q(cls, (xf2_cD.p & xf2$d.FieldBased.mask) != 0);
        xf2 xf2VarH1 = xf2.h1(str, xf2_cD);
        try {
            Object object = w63VarQ.readObject(xf2VarH1, cls, null, 0L);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(object);
            }
            if (xf2VarH1.d != 26 && (xf2_cD.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return object;
        } catch (Throwable th) {
            if (xf2VarH1 == null) {
                throw th;
            }
            try {
                xf2VarH1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    static boolean r(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarG1 = xf2.g1(str);
                try {
                    xf2VarG1.P2();
                    boolean z = xf2VarG1.w0() && !xf2VarG1.e;
                    xf2VarG1.close();
                    return z;
                } catch (Throwable th) {
                    if (xf2VarG1 != null) {
                        try {
                            xf2VarG1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (ae2 unused) {
            }
        }
        return false;
    }

    static String s(Object obj) {
        yh3 yh3Var = ce2.C;
        ig2$a ig2_a = new ig2$a(yh3Var);
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_a);
            try {
                try {
                    if (obj == null) {
                        ig2VarR0.G1();
                    } else {
                        ig2VarR0.l = obj;
                        ig2VarR0.n = ig2$c.g;
                        Class<?> cls = obj.getClass();
                        if (cls != ie2.class || ig2_a.k != 0) {
                            try {
                                yh3Var.j(cls, cls, (ce2.g & ig2$b.FieldBased.mask) != 0).write(ig2VarR0, obj, null, null, 0L);
                                String string = ig2VarR0.toString();
                                ig2VarR0.close();
                                return string;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                if (ig2VarR0 == null) {
                                    throw th2;
                                }
                                try {
                                    ig2VarR0.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                        ig2VarR0.F0((ie2) obj);
                    }
                    String string2 = ig2VarR0.toString();
                    ig2VarR0.close();
                    return string2;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (NullPointerException | NumberFormatException e) {
                e = e;
                throw new ae2("JSON#toJSONString cannot serialize '" + obj + "'", e);
            }
        } catch (NullPointerException | NumberFormatException e2) {
            e = e2;
        }
    }

    static List t(String str, Class cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2$c xf2_cB = ce2.b();
        xf2 xf2VarH1 = xf2.h1(str, xf2_cB);
        try {
            List listY1 = xf2VarH1.y1(cls);
            if (xf2VarH1.b != null) {
                xf2VarH1.p0(listY1);
            }
            if (xf2VarH1.d != 26 && (xf2_cB.p & xf2$d.IgnoreCheckClose.mask) == 0) {
                throw new ae2(xf2VarH1.s0("input not end"));
            }
            xf2VarH1.close();
            return listY1;
        } catch (Throwable th) {
            if (xf2VarH1 != null) {
                try {
                    xf2VarH1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static String u(Object obj, ig2$b... ig2_bArr) {
        ig2$a ig2_a = new ig2$a(ce2.C, ig2_bArr);
        ig2 ig2VarR0 = ig2.r0(ig2_a);
        try {
            if (obj == null) {
                ig2VarR0.G1();
            } else {
                ig2VarR0.l = obj;
                ig2VarR0.n = ig2$c.g;
                Class<?> cls = obj.getClass();
                ig2_a.a.j(cls, cls, (ig2_a.k & ig2$b.FieldBased.mask) != 0).write(ig2VarR0, obj, null, null, 0L);
            }
            String string = ig2VarR0.toString();
            ig2VarR0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarR0 == null) {
                throw th;
            }
            try {
                ig2VarR0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
