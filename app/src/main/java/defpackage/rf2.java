package defpackage;

import java.util.Map;
import java.util.Map$Entry;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rf2 extends pf2 {
    public final long i;
    public final String j;

    public rf2(String str, of2 of2Var, oe2$b... oe2_bArr) {
        super(of2Var, str, oe2_bArr);
        this.j = of2Var.a;
        this.i = of2Var.b;
    }

    @Override // defpackage.pf2, defpackage.oe2
    public boolean b(Object obj) {
        gm1 fieldWriter;
        if (obj instanceof Map) {
            return ((Map) obj).containsKey(this.j);
        }
        be3 be3VarH = g().a.h(obj.getClass());
        return (be3VarH == null || (fieldWriter = be3VarH.getFieldWriter(this.i)) == null || fieldWriter.a(obj) == null) ? false : true;
    }

    @Override // defpackage.pf2, defpackage.oe2
    public Object c(Object obj) {
        gm1 fieldWriter;
        Object objA;
        Long lValueOf = null;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            objA = map.get(this.j);
            if (objA == null) {
                boolean zI = h52.i(this.j);
                for (Map$Entry map$Entry : map.entrySet()) {
                    Object key = map$Entry.getKey();
                    if ((key instanceof Enum) && ((Enum) key).name().equals(this.j)) {
                        objA = map$Entry.getValue();
                        break;
                    }
                    if (key instanceof Long) {
                        if (lValueOf == null && zI) {
                            lValueOf = Long.valueOf(Long.parseLong(this.j));
                        }
                        if (key.equals(lValueOf)) {
                            objA = map$Entry.getValue();
                            break;
                        }
                    }
                }
            }
        } else {
            be3 be3VarL = g().l(obj.getClass());
            if (be3VarL == null || (fieldWriter = be3VarL.getFieldWriter(this.i)) == null) {
                return null;
            }
            objA = fieldWriter.a(obj);
        }
        if ((this.d & oe2$b.AlwaysReturnList.mask) != 0) {
            return objA == null ? new vd2() : vd2.of(objA);
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    @Override // defpackage.pf2, defpackage.oe2
    public Object d(xf2 xf2Var) {
        Object objE2 = null;
        if (xf2Var.A0()) {
            if (xf2Var.c1()) {
                while (!xf2Var.b1()) {
                    long jK1 = xf2Var.K1();
                    if (jK1 != 0) {
                        if (jK1 == this.i || xf2Var.D0() || xf2Var.t0()) {
                            if (xf2Var.C0()) {
                                return xf2Var.w2();
                            }
                            he2.a("TODO");
                            return null;
                        }
                        xf2Var.P2();
                    }
                }
            }
            if ((this.d & oe2$b.AlwaysReturnList.mask) != 0) {
                return new vd2();
            }
            return null;
        }
        if (xf2Var.c1()) {
            while (!xf2Var.b1()) {
                if (xf2Var.K1() == this.i) {
                    char c = xf2Var.d;
                    if (c == '\"' || c == '\'') {
                        objE2 = xf2Var.E2();
                    } else if (c == '+' || c == '-') {
                        objE2 = xf2Var.w2();
                    } else if (c == '[') {
                        objE2 = xf2Var.x1();
                    } else if (c == 'f') {
                        objE2 = Boolean.valueOf(xf2Var.F1());
                    } else if (c == 'n') {
                        xf2Var.u2();
                    } else if (c == 't') {
                        objE2 = Boolean.valueOf(xf2Var.F1());
                    } else if (c != '{') {
                        switch (c) {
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
                                objE2 = xf2Var.w2();
                                break;
                            default:
                                ne2.a("TODO : ", xf2Var.d);
                                return null;
                        }
                    } else {
                        objE2 = xf2Var.y2();
                    }
                    if ((this.d & oe2$b.AlwaysReturnList.mask) != 0) {
                        return objE2 == null ? new vd2() : vd2.of(objE2);
                    }
                    return objE2;
                }
                xf2Var.P2();
            }
        }
        if ((this.d & oe2$b.AlwaysReturnList.mask) != 0) {
            return new vd2();
        }
        return null;
    }

    @Override // defpackage.pf2, defpackage.oe2
    public boolean i() {
        return true;
    }

    @Override // defpackage.pf2, defpackage.oe2
    public boolean n(Object obj) {
        ri1 fieldReader;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Map) {
            return ((Map) obj).remove(this.j) != null;
        }
        w63 w63VarP = f().o().p(obj.getClass());
        if (w63VarP == null || (fieldReader = w63VarP.getFieldReader(this.i)) == null) {
            return false;
        }
        try {
            fieldReader.c(obj, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // defpackage.pf2, defpackage.oe2
    public void o(Object obj, Object obj2) {
        Function functionT;
        if (obj instanceof Map) {
            ((Map) obj).put(this.j, obj2);
            return;
        }
        hd3 hd3VarO = f().o();
        w63 w63VarP = hd3VarO.p(obj.getClass());
        ri1 fieldReader = w63VarP.getFieldReader(this.i);
        if (fieldReader == null) {
            if (w63VarP instanceof m83) {
                ((m83) w63VarP).acceptExtra(obj, this.j, obj2);
                return;
            }
            return;
        }
        if (obj2 != null) {
            Class<?> cls = obj2.getClass();
            Class cls2 = fieldReader.c;
            if (!fieldReader.B(cls) && (functionT = hd3VarO.t(cls, cls2)) != null) {
                obj2 = functionT.apply(obj2);
            }
        }
        fieldReader.c(obj, obj2);
    }
}
