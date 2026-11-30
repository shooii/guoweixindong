package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b63 extends gd3 {
    public final Class c;
    public final Class d;
    public final long e;
    public final String f;
    public final long g;

    public b63(Class cls) {
        super(cls);
        Class<?> componentType = cls.getComponentType();
        this.c = componentType;
        String strO = c55.o(componentType);
        this.e = wq1.a(strO);
        String str = "[" + strO;
        this.f = str;
        this.g = wq1.a(str);
        this.d = c55.j(componentType);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Class<?> cls;
        Function functionT;
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.d, collection.size());
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null && (cls = next.getClass()) != this.c && (functionT = ce2.i().t(cls, this.c)) != null) {
                next = functionT.apply(next);
            }
            if (!this.c.isInstance(next)) {
                w63 w63VarP = ce2.i().p(this.c);
                if (next instanceof Map) {
                    next = w63VarP.createInstance((Map) next, new xf2$d[0]);
                } else if (next instanceof Collection) {
                    next = w63VarP.createInstance((Collection) next);
                } else if (next instanceof Object[]) {
                    next = w63VarP.createInstance(vd2.of((Object[]) next));
                } else if (next != null) {
                    Class<?> cls2 = next.getClass();
                    if (!cls2.isArray()) {
                        uf2.a("component type not match, expect ", this.c.getName(), ", but ", cls2);
                        return null;
                    }
                    int length = Array.getLength(next);
                    vd2 vd2Var = new vd2(length);
                    for (int i2 = 0; i2 < length; i2++) {
                        vd2Var.add(Array.get(next, i2));
                    }
                    next = w63VarP.createInstance(vd2Var);
                } else {
                    continue;
                }
            }
            objArr[i] = next;
            i++;
        }
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2, types: [w63] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r3v1, types: [xf2] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v1, types: [xf2] */
    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        ?? Q1;
        if (xf2Var.o0() == -110) {
            xf2Var.N0();
            long jG2 = xf2Var.G2();
            if (jG2 != a63.d && jG2 != this.g) {
                if (!xf2Var.G0(j)) {
                    he2.a(xf2Var.s0("not support autotype : " + xf2Var.m0()));
                    return null;
                }
                w63 w63VarK0 = xf2Var.k0(jG2, this.b, j);
                if (w63VarK0 != null) {
                    return w63VarK0.readObject(xf2Var, type, obj, j);
                }
                he2.a(xf2Var.s0("auotype not support : " + xf2Var.m0()));
                return null;
            }
        }
        xf2 xf2Var2 = xf2Var;
        int iQ2 = xf2Var2.Q2();
        if (iQ2 == -1) {
            return null;
        }
        ?? r11 = (Object[]) Array.newInstance((Class<?>) this.d, iQ2);
        int i = 0;
        ?? r3 = xf2Var2;
        while (i < iQ2) {
            if (r3.E0()) {
                String strD2 = r3.D2();
                if ("..".equals(strD2)) {
                    Q1 = r11;
                } else {
                    r3.i(r11, i, oe2.j(strD2));
                    Q1 = 0;
                }
            } else {
                ?? T = r3.T(this.d, this.e, j);
                if (T != 0) {
                    ?? r4 = r3;
                    Q1 = T.readJSONBObject(r4, null, null, j);
                    r3 = r4;
                } else {
                    Q1 = r3.q1(this.c);
                }
            }
            r11[i] = Q1;
            i++;
            r3 = r3;
        }
        return r11;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, 0L);
        }
        if (xf2Var.Q1()) {
            return null;
        }
        if (!xf2Var.P0()) {
            if (xf2Var.U() == '\"' && xf2Var.E2().isEmpty()) {
                return null;
            }
            he2.a(xf2Var.s0("TODO"));
            return null;
        }
        Object[] objArrCopyOf = (Object[]) Array.newInstance((Class<?>) this.c, 16);
        int i = 0;
        while (!xf2Var.O0()) {
            int i2 = i + 1;
            if (i2 - objArrCopyOf.length > 0) {
                int length = objArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            }
            objArrCopyOf[i] = xf2Var.q1(this.c);
            xf2Var.Q0();
            i = i2;
        }
        xf2Var.T0(',');
        return Arrays.copyOf(objArrCopyOf, i);
    }
}
