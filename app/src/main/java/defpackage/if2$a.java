package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$a extends if2 {
    public static final if2$a b = new if2$a(false);
    public static final if2$a c = new if2$a(true);
    public final boolean a;

    public if2$a(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6  */
    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        Object objE2;
        oe2$a oe2_a2 = oe2_a.b;
        if (oe2_a2 != null && oe2_a2.h) {
            c(oe2_a);
            return;
        }
        if (xf2Var.w0()) {
            oe2_a.h = true;
            return;
        }
        if (xf2Var.A0()) {
            vd2 vd2Var = new vd2();
            if (!xf2Var.S0((byte) -90)) {
                if (!xf2Var.t0() || oe2_a.d == null) {
                    he2.a("TODO");
                    return;
                }
                return;
            }
            while (!xf2Var.S0((byte) -91)) {
                if (xf2Var.O2()) {
                    Object objW1 = xf2Var.w1();
                    if (this.a && (objW1 instanceof Collection)) {
                        vd2Var.addAll((Collection) objW1);
                    } else {
                        vd2Var.add(objW1);
                    }
                }
            }
            oe2_a.g = vd2Var;
            return;
        }
        boolean z = oe2_a.d == null && (oe2_a.a.d & oe2$b.AlwaysReturnList.mask) != 0;
        vd2 vd2Var2 = new vd2();
        if (!xf2Var.c1()) {
            if (xf2Var.d != '[') {
                he2.a("TODO");
                return;
            }
            xf2Var.N0();
            while (xf2Var.d != ']') {
                vd2Var2.add(xf2Var.w1());
                if (xf2Var.d == ',') {
                    xf2Var.N0();
                }
            }
            xf2Var.N0();
            if (oe2_a.d != null) {
                oe2_a.g = new oe2$e(vd2Var2);
            } else {
                oe2_a.g = vd2Var2;
            }
            oe2_a.h = true;
            return;
        }
        while (xf2Var.d != '}') {
            xf2Var.O2();
            char c2 = xf2Var.d;
            if (c2 == '\"' || c2 == '\'') {
                objE2 = xf2Var.E2();
            } else if (c2 == '+' || c2 == '-') {
                xf2Var.x2();
                objE2 = xf2Var.i0();
            } else if (c2 == '[') {
                objE2 = xf2Var.x1();
            } else if (c2 == ']') {
                xf2Var.N0();
                oe2_a.g = vd2Var2;
                oe2_a.h = true;
            } else if (c2 == 'f') {
                objE2 = Boolean.valueOf(xf2Var.F1());
            } else if (c2 == 'n') {
                xf2Var.u2();
                objE2 = null;
            } else if (c2 == 't') {
                objE2 = Boolean.valueOf(xf2Var.F1());
            } else if (c2 != '{') {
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
                        xf2Var.x2();
                        objE2 = xf2Var.i0();
                        break;
                    default:
                        ne2.a("TODO : ", xf2Var.d);
                        return;
                }
            } else {
                objE2 = xf2Var.y2();
            }
            if (!(objE2 instanceof Collection) || z) {
                vd2Var2.add(objE2);
            } else {
                vd2Var2.addAll((Collection) objE2);
            }
            if (xf2Var.d == ',') {
                xf2Var.N0();
            }
        }
        xf2Var.N0();
        oe2_a.g = vd2Var2;
        oe2_a.h = true;
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj == null) {
            oe2_a.g = null;
            oe2_a.h = true;
            return;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            vd2 vd2Var = new vd2(map.size());
            for (Object obj2 : map.values()) {
                if (this.a && (obj2 instanceof Collection)) {
                    vd2Var.addAll((Collection) obj2);
                } else {
                    vd2Var.add(obj2);
                }
            }
            if (oe2_a.d != null) {
                oe2_a.g = new oe2$e(vd2Var);
            } else {
                oe2_a.g = vd2Var;
            }
            oe2_a.h = true;
            return;
        }
        int i = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            vd2 vd2Var2 = new vd2(list.size());
            if2 if2Var = oe2_a.d;
            if (if2Var != null || this.a) {
                if (if2Var != null) {
                    oe2_a.g = new oe2$e(list);
                } else {
                    oe2_a.g = obj;
                }
                oe2_a.h = true;
                return;
            }
            while (i < list.size()) {
                Object obj3 = list.get(i);
                if (obj3 instanceof Map) {
                    vd2Var2.addAll(((Map) obj3).values());
                } else {
                    vd2Var2.add(obj3);
                }
                i++;
            }
            oe2_a.g = vd2Var2;
            oe2_a.h = true;
            return;
        }
        if (obj instanceof Collection) {
            oe2_a.g = obj;
            oe2_a.h = true;
            return;
        }
        if (!(obj instanceof oe2$e)) {
            List fieldWriters = oe2_a.a.g().a.h(obj.getClass()).getFieldWriters();
            int size = fieldWriters.size();
            vd2 vd2Var3 = new vd2(size);
            while (i < size) {
                vd2Var3.add(((gm1) fieldWriters.get(i)).a(obj));
                i++;
            }
            oe2_a.g = vd2Var3;
            oe2_a.h = true;
            return;
        }
        List list2 = ((oe2$e) obj).a;
        vd2 vd2Var4 = new vd2(list2.size());
        if (oe2_a.d != null) {
            oe2_a.g = new oe2$e(list2);
            oe2_a.h = true;
            return;
        }
        while (i < list2.size()) {
            Object obj4 = list2.get(i);
            if ((obj4 instanceof Map) && !this.a) {
                vd2Var4.addAll(((Map) obj4).values());
            } else if (obj4 instanceof Collection) {
                vd2Var4.addAll((Collection) obj4);
            } else {
                vd2Var4.add(obj4);
            }
            i++;
        }
        oe2_a.g = vd2Var4;
        oe2_a.h = true;
    }

    @Override // defpackage.if2
    public boolean d(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj instanceof Map) {
            ((Map) obj).clear();
            return true;
        }
        if (obj instanceof Collection) {
            ((Collection) obj).clear();
            return true;
        }
        le2.a("UnsupportedOperation ", if2$a.class);
        return false;
    }

    @Override // defpackage.if2
    public void e(oe2$a oe2_a, Object obj) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj2 = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj2 instanceof Map) {
            Iterator it = ((Map) obj2).entrySet().iterator();
            while (it.hasNext()) {
                ((Map$Entry) it.next()).setValue(obj);
            }
        } else {
            if (obj2 instanceof List) {
                Collections.fill((List) obj2, obj);
                return;
            }
            if (obj2 == null || !obj2.getClass().isArray()) {
                le2.a("UnsupportedOperation ", if2$a.class);
                return;
            }
            int length = Array.getLength(obj2);
            for (int i = 0; i < length; i++) {
                Array.set(obj2, i, obj);
            }
        }
    }
}
