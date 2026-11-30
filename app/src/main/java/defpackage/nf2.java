package defpackage;

import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf2 extends if2 {
    public static final nf2 b = new nf2(0);
    public static final nf2 c = new nf2(1);
    public static final nf2 d = new nf2(2);
    public static final nf2 e = new nf2(-1);
    public final int a;

    public nf2(int i) {
        this.a = i;
    }

    public static nf2 g(int i) {
        if (i == 0) {
            return b;
        }
        if (i == 1) {
            return c;
        }
        if (i == 2) {
            return d;
        }
        return i == -1 ? e : new nf2(i);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        Object objE2;
        oe2$a oe2_a2 = oe2_a.b;
        if (oe2_a2 != null && (oe2_a2.h || ((oe2_a2.c instanceof if2$b) && oe2_a.d == null))) {
            c(oe2_a);
            return;
        }
        int i = 0;
        if (xf2Var.A0()) {
            int iQ2 = xf2Var.Q2();
            while (i < iQ2) {
                if (this.a == i) {
                    if ((xf2Var.t0() || xf2Var.D0()) && oe2_a.d != null) {
                        return;
                    }
                    oe2_a.g = xf2Var.w1();
                    oe2_a.h = true;
                    return;
                }
                xf2Var.P2();
                i++;
            }
            return;
        }
        if (xf2Var.d == '{') {
            oe2_a.g = f(xf2Var.y2());
            oe2_a.h = true;
            return;
        }
        xf2Var.N0();
        while (true) {
            char c2 = xf2Var.d;
            if (c2 == 26) {
                return;
            }
            if (c2 == ']') {
                xf2Var.N0();
                return;
            }
            int i2 = this.a;
            if (i2 == -1 || i2 == i) {
                if (c2 == '\"' || c2 == '\'') {
                    objE2 = xf2Var.E2();
                } else if (c2 == '+') {
                    xf2Var.x2();
                    objE2 = xf2Var.i0();
                } else if (c2 == '[') {
                    if2 if2Var = oe2_a.d;
                    if (if2Var != null && !(if2Var instanceof if2$d)) {
                        return;
                    } else {
                        objE2 = xf2Var.x1();
                    }
                } else if (c2 == 'f') {
                    objE2 = Boolean.valueOf(xf2Var.F1());
                } else if (c2 == 'n') {
                    xf2Var.u2();
                    objE2 = null;
                } else if (c2 == 't') {
                    objE2 = Boolean.valueOf(xf2Var.F1());
                } else if (c2 != '{') {
                    if (c2 != '-' && c2 != '.') {
                        switch (c2) {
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
                            default:
                                he2.a(xf2Var.s0("not support : " + xf2Var.d));
                                return;
                        }
                    }
                    xf2Var.x2();
                    objE2 = xf2Var.i0();
                } else {
                    if2 if2Var2 = oe2_a.d;
                    if (if2Var2 != null && !(if2Var2 instanceof if2$d)) {
                        return;
                    } else {
                        objE2 = xf2Var.y2();
                    }
                }
                if (this.a != -1) {
                    oe2_a.g = objE2;
                } else if (xf2Var.d == ']') {
                    oe2_a.g = objE2;
                }
            } else {
                xf2Var.P2();
                if (xf2Var.d == ',') {
                    xf2Var.N0();
                }
            }
            i++;
        }
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj == null) {
            oe2_a.h = true;
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int i = this.a;
            if (i < 0) {
                int size = list.size() + this.a;
                if (size >= 0 && size < list.size()) {
                    oe2_a.g = list.get(size);
                }
            } else if (i < list.size()) {
                oe2_a.g = list.get(this.a);
            }
            oe2_a.h = true;
            return;
        }
        if ((obj instanceof SortedSet) || (obj instanceof LinkedHashSet) || (this.a == 0 && (obj instanceof Collection) && ((Collection) obj).size() == 1)) {
            int i2 = 0;
            for (Object obj2 : (Collection) obj) {
                if (i2 == this.a) {
                    oe2_a.g = obj2;
                    break;
                }
                i2++;
            }
            oe2_a.h = true;
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int i3 = this.a;
            if (i3 < 0) {
                int length = objArr.length + i3;
                if (length >= 0 && length < objArr.length) {
                    oe2_a.g = objArr[length];
                }
            } else if (i3 < objArr.length) {
                oe2_a.g = objArr[i3];
            }
            oe2_a.h = true;
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            int length2 = Array.getLength(obj);
            int i4 = this.a;
            if (i4 < 0) {
                int i5 = i4 + length2;
                if (i5 >= 0 && i5 < length2) {
                    oe2_a.g = Array.get(obj, i5);
                }
            } else if (i4 < length2) {
                oe2_a.g = Array.get(obj, i4);
            }
            oe2_a.h = true;
            return;
        }
        if (!(obj instanceof oe2$e)) {
            if (Map.class.isAssignableFrom(cls)) {
                oe2_a.g = f((Map) obj);
                oe2_a.h = true;
                return;
            } else if (this.a == 0) {
                oe2_a.g = obj;
                oe2_a.h = true;
                return;
            } else {
                StringBuilder sb = new StringBuilder("jsonpath not support operate : ");
                sb.append(oe2_a.a);
                mf2.a(sb, ", objectClass", cls.getName());
                return;
            }
        }
        List list2 = ((oe2$e) obj).a;
        vd2 vd2Var = new vd2(list2.size());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            oe2_a.g = it.next();
            oe2$a oe2_a3 = oe2_a;
            oe2$a oe2_a4 = new oe2$a(oe2_a.a, oe2_a3, oe2_a.c, oe2_a.d, oe2_a.e);
            c(oe2_a4);
            vd2Var.add(oe2_a4.g);
            oe2_a = oe2_a3;
        }
        oe2$a oe2_a5 = oe2_a;
        if (oe2_a5.d != null) {
            oe2_a5.g = new oe2$e(vd2Var);
        } else {
            oe2_a5.g = vd2Var;
        }
        oe2_a5.h = true;
    }

    @Override // defpackage.if2
    public boolean d(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (!(obj instanceof List)) {
            he2.a("UnsupportedOperation");
            return false;
        }
        List list = (List) obj;
        int i = this.a;
        if (i < 0) {
            int size = list.size() + this.a;
            if (size >= 0) {
                list.remove(size);
                return true;
            }
        } else if (i < list.size()) {
            list.remove(this.a);
            return true;
        }
        return false;
    }

    @Override // defpackage.if2
    public void e(oe2$a oe2_a, Object obj) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj2 = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj2 instanceof List) {
            List list = (List) obj2;
            int i = this.a;
            if (i < 0) {
                int size = list.size() + this.a;
                if (size >= 0) {
                    list.set(size, obj);
                    return;
                }
                return;
            }
            if (i > list.size()) {
                for (int size2 = list.size(); size2 < this.a; size2++) {
                    list.add(null);
                }
            }
            int i2 = this.a;
            int size3 = list.size();
            int i3 = this.a;
            if (i2 < size3) {
                list.set(i3, obj);
                return;
            } else {
                if (i3 <= list.size()) {
                    list.add(obj);
                    return;
                }
                return;
            }
        }
        if (obj2 instanceof Object[]) {
            Object[] objArr = (Object[]) obj2;
            int length = objArr.length;
            int i4 = this.a;
            if (i4 >= 0) {
                if (i4 < length) {
                    objArr[i4] = obj;
                    return;
                }
                return;
            } else {
                int i5 = i4 + length;
                if (i5 < 0 || i5 >= length) {
                    return;
                }
                objArr[i5] = obj;
                return;
            }
        }
        if (obj2 == null || !obj2.getClass().isArray()) {
            he2.a("UnsupportedOperation");
            return;
        }
        int length2 = Array.getLength(obj2);
        int i6 = this.a;
        if (i6 >= 0) {
            if (i6 < length2) {
                Array.set(obj2, i6, obj);
            }
        } else {
            int i7 = i6 + length2;
            if (i7 < 0 || i7 >= length2) {
                return;
            }
            Array.set(obj2, i7, obj);
        }
    }

    public final Object f(Map map) {
        Object obj = map.get(Integer.valueOf(this.a));
        if (obj == null) {
            obj = map.get(Integer.toString(this.a));
        }
        if (obj == null) {
            int size = map.size();
            Iterator it = map.entrySet().iterator();
            int i = 0;
            if (size == 1 || (map instanceof LinkedHashMap) || (map instanceof SortedMap)) {
                while (i <= this.a && i < size && it.hasNext()) {
                    Map$Entry map$Entry = (Map$Entry) it.next();
                    Object key = map$Entry.getKey();
                    Object value = map$Entry.getValue();
                    boolean z = key instanceof Long;
                    int i2 = this.a;
                    if (z) {
                        if (key.equals(Long.valueOf(i2))) {
                            return value;
                        }
                    } else if (i == i2) {
                        obj = value;
                    }
                    i++;
                }
            } else {
                while (i <= this.a && i < map.size() && it.hasNext()) {
                    Map$Entry map$Entry2 = (Map$Entry) it.next();
                    Object key2 = map$Entry2.getKey();
                    Object value2 = map$Entry2.getValue();
                    if ((key2 instanceof Long) && key2.equals(Long.valueOf(this.a))) {
                        return value2;
                    }
                    i++;
                }
            }
        }
        return obj;
    }

    public String toString() {
        int i = this.a;
        int iL = i < 0 ? h52.l(-i) + 1 : h52.l(i);
        byte[] bArr = new byte[iL + 2];
        bArr[0] = 91;
        int i2 = iL + 1;
        h52.f(this.a, i2, bArr);
        bArr[i2] = 93;
        BiFunction biFunction = md2.x;
        return biFunction != null ? (String) biFunction.apply(bArr, md2.d) : new String(bArr, StandardCharsets.ISO_8859_1);
    }
}
