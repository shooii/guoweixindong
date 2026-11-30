package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class of2 extends if2 {
    public static final long c = wq1.a("name");
    public static final long d = wq1.a("ordinal");
    public final String a;
    public final long b;

    public of2(String str, long j) {
        this.a = str;
        this.b = j;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0164  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if ((r3 instanceof defpackage.if2$i) == false) goto L12;
     */
    @Override // defpackage.if2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        oe2$a oe2_a2;
        char c2;
        char c3;
        Object objE2;
        Object objE3;
        oe2$a oe2_a3;
        oe2$a oe2_a4 = oe2_a.b;
        if (oe2_a4 != null) {
            if (!oe2_a4.h) {
                if2 if2Var = oe2_a4.c;
                if (!(if2Var instanceof re2)) {
                }
            }
            c(oe2_a);
            return;
        }
        if (xf2Var.A0()) {
            if (xf2Var.c1()) {
                while (!xf2Var.b1()) {
                    long jK1 = xf2Var.K1();
                    if (jK1 != 0) {
                        if (jK1 == this.b) {
                            if ((xf2Var.t0() || xf2Var.D0()) && oe2_a.d != null) {
                                return;
                            }
                            oe2_a.g = xf2Var.w1();
                            oe2_a.h = true;
                            return;
                        }
                        xf2Var.P2();
                    }
                }
                return;
            }
            if (!xf2Var.t0() || (oe2_a3 = oe2_a.b) == null || !(oe2_a3.c instanceof if2$a)) {
                he2.a("TODO");
                return;
            }
            vd2 vd2Var = new vd2();
            int iQ2 = xf2Var.Q2();
            for (int i = 0; i < iQ2; i++) {
                if (xf2Var.S0((byte) -90)) {
                    while (!xf2Var.S0((byte) -91)) {
                        if (xf2Var.K1() != this.b) {
                            xf2Var.P2();
                        } else if ((xf2Var.t0() || xf2Var.D0()) && oe2_a.d != null) {
                            break;
                        } else {
                            vd2Var.add(xf2Var.w1());
                        }
                    }
                } else {
                    xf2Var.P2();
                }
            }
            oe2_a.g = vd2Var;
            oe2_a.h = true;
            return;
        }
        boolean zC1 = xf2Var.c1();
        char c4 = xf2Var.d;
        String str = "TODO : ";
        char c5 = 'n';
        char c6 = '[';
        if (zC1) {
            if (c4 == '}') {
                xf2Var.N0();
                if (xf2Var.w0()) {
                    return;
                } else {
                    xf2Var.Q0();
                }
            }
            while (!xf2Var.b1()) {
                String str2 = str;
                if (xf2Var.K1() == this.b) {
                    char c7 = xf2Var.d;
                    if (c7 == '\"' || c7 == '\'') {
                        objE3 = xf2Var.E2();
                    } else if (c7 == '+' || c7 == '-') {
                        xf2Var.x2();
                        objE3 = xf2Var.i0();
                    } else if (c7 == '[') {
                        if2 if2Var2 = oe2_a.d;
                        if (if2Var2 != null && !(if2Var2 instanceof if2$d) && !(if2Var2 instanceof of2) && !(if2Var2 instanceof if2$a)) {
                            return;
                        }
                        objE3 = xf2Var.x1();
                        oe2_a.h = true;
                    } else if (c7 == 'f') {
                        objE3 = Boolean.valueOf(xf2Var.F1());
                    } else if (c7 == 'n') {
                        xf2Var.u2();
                        objE3 = null;
                    } else if (c7 == 't') {
                        objE3 = Boolean.valueOf(xf2Var.F1());
                    } else if (c7 != '{') {
                        switch (c7) {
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
                                xf2Var.x2();
                                objE3 = xf2Var.i0();
                                break;
                            default:
                                ne2.a(str2, xf2Var.d);
                                return;
                        }
                    } else {
                        if2 if2Var3 = oe2_a.d;
                        if (if2Var3 != null && !(if2Var3 instanceof if2$d) && !(if2Var3 instanceof if2$a)) {
                            return;
                        }
                        objE3 = xf2Var.y2();
                        oe2_a.h = true;
                    }
                    oe2_a.g = objE3;
                    return;
                }
                xf2Var.P2();
                if (xf2Var.d == ',') {
                    xf2Var.N0();
                }
                str = str2;
            }
            xf2Var.N0();
            return;
        }
        if (c4 == '[' && (oe2_a2 = oe2_a.b) != null && (oe2_a2.c instanceof if2$a)) {
            xf2Var.N0();
            vd2 vd2Var2 = new vd2();
            while (true) {
                char c8 = xf2Var.d;
                if (c8 != 26) {
                    if (c8 == ']') {
                        xf2Var.N0();
                    } else {
                        if (c8 == '{') {
                            xf2Var.N0();
                            while (true) {
                                if (xf2Var.d == '}') {
                                    xf2Var.N0();
                                    c2 = c5;
                                    c3 = ',';
                                } else {
                                    if (xf2Var.K1() == this.b) {
                                        char c9 = xf2Var.d;
                                        if (c9 == '\"' || c9 == '\'') {
                                            c2 = 'n';
                                            objE2 = xf2Var.E2();
                                        } else {
                                            if (c9 == '+') {
                                                c2 = 'n';
                                            } else if (c9 != c6) {
                                                c2 = 'n';
                                                if (c9 != 'f') {
                                                    if (c9 == 'n') {
                                                        xf2Var.u2();
                                                        objE2 = null;
                                                    } else if (c9 != 't') {
                                                        if (c9 != '{') {
                                                            if (c9 != '-' && c9 != '.') {
                                                                switch (c9) {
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
                                                                        ne2.a("TODO : ", xf2Var.d);
                                                                        return;
                                                                }
                                                            }
                                                        } else if (oe2_a.d != null) {
                                                            c3 = ',';
                                                        } else {
                                                            objE2 = xf2Var.y2();
                                                        }
                                                    }
                                                }
                                                objE2 = Boolean.valueOf(xf2Var.F1());
                                            } else {
                                                c2 = 'n';
                                                if (oe2_a.d != null) {
                                                    c3 = ',';
                                                } else {
                                                    objE2 = xf2Var.x1();
                                                }
                                            }
                                            xf2Var.x2();
                                            objE2 = xf2Var.i0();
                                        }
                                        vd2Var2.add(objE2);
                                    } else {
                                        c2 = 'n';
                                        xf2Var.P2();
                                        if (xf2Var.d == ',') {
                                            xf2Var.N0();
                                        }
                                    }
                                    c5 = c2;
                                    c6 = '[';
                                }
                            }
                        } else {
                            c2 = c5;
                            c3 = ',';
                            xf2Var.P2();
                        }
                        if (xf2Var.d == c3) {
                            xf2Var.N0();
                        }
                        c5 = c2;
                        c6 = '[';
                    }
                }
            }
            oe2_a.g = vd2Var2;
        }
    }

    @Override // defpackage.if2
    public boolean b(oe2$a oe2_a) {
        gm1 fieldWriter;
        gm1 fieldWriter2;
        gm1 fieldWriter3;
        gm1 fieldWriter4;
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Map) {
            return ((Map) obj).containsKey(this.a);
        }
        if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                if (obj2 != null) {
                    if ((obj2 instanceof Map) && ((Map) obj2).get(this.a) != null) {
                        return true;
                    }
                    be3 be3VarL = oe2_a.a.g().l(obj2.getClass());
                    if ((be3VarL instanceof ce3) && (fieldWriter4 = be3VarL.getFieldWriter(this.b)) != null && fieldWriter4.a(obj2) != null) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (obj instanceof oe2$e) {
            for (Object obj3 : ((oe2$e) obj).a) {
                if (obj3 != null) {
                    if ((obj3 instanceof Map) && ((Map) obj3).get(this.a) != null) {
                        return true;
                    }
                    be3 be3VarL2 = oe2_a.a.g().l(obj3.getClass());
                    if ((be3VarL2 instanceof ce3) && (fieldWriter3 = be3VarL2.getFieldWriter(this.b)) != null && fieldWriter3.a(obj3) != null) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (obj instanceof Object[]) {
            for (Object obj4 : (Object[]) obj) {
                if (obj4 != null) {
                    if ((obj4 instanceof Map) && ((Map) obj4).get(this.a) != null) {
                        return true;
                    }
                    be3 be3VarL3 = oe2_a.a.g().l(obj4.getClass());
                    if ((be3VarL3 instanceof ce3) && (fieldWriter2 = be3VarL3.getFieldWriter(this.b)) != null && fieldWriter2.a(obj4) != null) {
                        return true;
                    }
                }
            }
        }
        be3 be3VarL4 = oe2_a.a.g().l(obj.getClass());
        return (!(be3VarL4 instanceof ce3) || (fieldWriter = be3VarL4.getFieldWriter(this.b)) == null || fieldWriter.a(obj) == null) ? false : true;
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        Object obj;
        oe2$a oe2_a2 = oe2_a.b;
        Object obj2 = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj2 == null) {
            return;
        }
        Collection vd2Var = null;
        Long lValueOf = null;
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object value = map.get(this.a);
            if (value == null) {
                boolean zI = h52.i(this.a);
                for (Map$Entry map$Entry : map.entrySet()) {
                    Object key = map$Entry.getKey();
                    if ((key instanceof Enum) && ((Enum) key).name().equals(this.a)) {
                        value = map$Entry.getValue();
                        break;
                    } else if (key instanceof Long) {
                        if (lValueOf == null && zI) {
                            lValueOf = Long.valueOf(Long.parseLong(this.a));
                        }
                        if (key.equals(lValueOf)) {
                            value = map$Entry.getValue();
                            break;
                        }
                    }
                }
            }
            oe2_a.g = value;
            return;
        }
        if (obj2 instanceof Collection) {
            Collection collection = (Collection) obj2;
            int size = collection.size();
            for (Object obj3 : collection) {
                if ((obj3 instanceof Map) && (obj = ((Map) obj3).get(this.a)) != null) {
                    if (!(obj instanceof Collection)) {
                        if (vd2Var == null) {
                            vd2Var = new vd2(size);
                        }
                        vd2Var.add(obj);
                    } else if (size == 1) {
                        vd2Var = (Collection) obj;
                    } else {
                        if (vd2Var == null) {
                            vd2Var = new vd2(size);
                        }
                        vd2Var.addAll((Collection) obj);
                    }
                }
            }
            oe2_a.g = vd2Var;
            return;
        }
        if (obj2 instanceof oe2$e) {
            List list = ((oe2$e) obj2).a;
            vd2 vd2Var2 = new vd2(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oe2_a.g = it.next();
                oe2$a oe2_a3 = oe2_a;
                oe2$a oe2_a4 = new oe2$a(oe2_a.a, oe2_a3, oe2_a.c, oe2_a.d, oe2_a.e);
                c(oe2_a4);
                Object obj4 = oe2_a4.g;
                if (obj4 != null || (oe2_a3.a.d & oe2$b.KeepNullValue.mask) != 0) {
                    if (obj4 instanceof Collection) {
                        vd2Var2.addAll((Collection) obj4);
                    } else {
                        vd2Var2.add(obj4);
                    }
                }
                oe2_a = oe2_a3;
            }
            oe2$a oe2_a5 = oe2_a;
            if (oe2_a5.d != null) {
                oe2_a5.g = new oe2$e(vd2Var2);
            } else {
                oe2_a5.g = vd2Var2;
            }
            oe2_a5.h = true;
            return;
        }
        be3 be3VarL = oe2_a.a.g().l(obj2.getClass());
        boolean z = be3VarL instanceof ce3;
        long j = this.b;
        if (z) {
            gm1 fieldWriter = be3VarL.getFieldWriter(j);
            if (fieldWriter != null) {
                oe2_a.g = fieldWriter.a(obj2);
                return;
            }
            return;
        }
        if (j == c && (obj2 instanceof Enum)) {
            oe2_a.g = ((Enum) obj2).name();
            return;
        }
        if (j == d && (obj2 instanceof Enum)) {
            oe2_a.g = Integer.valueOf(((Enum) obj2).ordinal());
            return;
        }
        if (!(obj2 instanceof String)) {
            if ((obj2 instanceof Number) || (obj2 instanceof Boolean)) {
                oe2_a.g = null;
                return;
            } else {
                le2.a("not support : ", obj2.getClass());
                return;
            }
        }
        String str = (String) obj2;
        if (str.isEmpty() || str.charAt(0) != '{') {
            oe2_a.g = null;
            return;
        }
        oe2_a.g = oe2.j("$." + this.a).d(xf2.g1(str));
    }

    @Override // defpackage.if2
    public boolean d(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj instanceof Map) {
            ((Map) obj).remove(this.a);
            oe2_a.h = true;
            return true;
        }
        if (!(obj instanceof Collection)) {
            ri1 fieldReader = oe2_a.a.f().o().p(obj.getClass()).getFieldReader(this.b);
            if (fieldReader != null) {
                fieldReader.c(obj, null);
            }
            oe2_a.h = true;
            return true;
        }
        for (Object obj2 : (Collection) obj) {
            if (obj2 != null) {
                if (obj2 instanceof Map) {
                    ((Map) obj2).remove(this.a);
                } else {
                    ri1 fieldReader2 = oe2_a.a.f().o().p(obj2.getClass()).getFieldReader(this.b);
                    if (fieldReader2 != null) {
                        fieldReader2.c(obj2, null);
                    }
                }
            }
        }
        oe2_a.h = true;
        return true;
    }

    @Override // defpackage.if2
    public void e(oe2$a oe2_a, Object obj) {
        Class<?> cls;
        Class<?> cls2;
        Function functionT;
        oe2$a oe2_a2 = oe2_a.b;
        Object obj2 = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object objPut = map.put(this.a, obj);
            if (objPut == null || (oe2_a.e & xf2$d.DuplicateKeyValueAsArray.mask) == 0) {
                return;
            }
            if (!(objPut instanceof Collection)) {
                map.put(this.a, vd2.of(objPut, obj));
                return;
            } else {
                ((Collection) objPut).add(obj);
                map.put(this.a, obj);
                return;
            }
        }
        if (!(obj2 instanceof Collection)) {
            hd3 hd3VarO = oe2_a.a.f().o();
            ri1 fieldReader = hd3VarO.p(obj2.getClass()).getFieldReader(this.b);
            if (fieldReader == null) {
                return;
            }
            if (obj != null && (cls = obj.getClass()) != (cls2 = fieldReader.c) && (functionT = hd3VarO.t(cls, cls2)) != null) {
                obj = functionT.apply(obj);
            }
            fieldReader.c(obj2, obj);
            return;
        }
        for (Object obj3 : (Collection) obj2) {
            if (obj3 != null) {
                if (obj3 instanceof Map) {
                    Map map2 = (Map) obj3;
                    Object objPut2 = map2.put(this.a, obj);
                    if (objPut2 != null && (oe2_a.e & xf2$d.DuplicateKeyValueAsArray.mask) != 0) {
                        if (objPut2 instanceof Collection) {
                            ((Collection) objPut2).add(obj);
                            map2.put(this.a, obj);
                        } else {
                            map2.put(this.a, vd2.of(objPut2, obj));
                        }
                    }
                } else {
                    ri1 fieldReader2 = oe2_a.a.f().o().p(obj3.getClass()).getFieldReader(this.b);
                    if (fieldReader2 != null) {
                        fieldReader2.c(obj3, null);
                    }
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            of2 of2Var = (of2) obj;
            if (this.b == of2Var.b && Objects.equals(this.a, of2Var.a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, Long.valueOf(this.b));
    }

    public String toString() {
        return this.a;
    }
}
