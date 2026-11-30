package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class re2$g extends re2 {
    public final String b;
    public final long c;
    public final String[] d;
    public final long[] e;
    public final Function f;

    public re2$g(String str, long j) {
        this.b = str;
        this.c = j;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    @Override // defpackage.if2
    public final void a(xf2 xf2Var, oe2$a oe2_a) {
        if (oe2_a.b == null) {
            oe2_a.f = xf2Var.w1();
        }
        c(oe2_a);
    }

    @Override // defpackage.if2
    public final void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        int i = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            vd2 vd2Var = new vd2(list.size());
            while (i < list.size()) {
                Object obj2 = list.get(i);
                if (f(oe2_a, obj2)) {
                    vd2Var.add(obj2);
                }
                i++;
            }
            oe2_a.g = vd2Var;
            oe2_a.h = true;
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            vd2 vd2Var2 = new vd2(objArr.length);
            int length = objArr.length;
            while (i < length) {
                Object obj3 = objArr[i];
                if (f(oe2_a, obj3)) {
                    vd2Var2.add(obj3);
                }
                i++;
            }
            oe2_a.g = vd2Var2;
            oe2_a.h = true;
            return;
        }
        if (!(obj instanceof oe2$e)) {
            if (f(oe2_a, obj)) {
                oe2_a.g = obj;
                oe2_a.h = true;
                return;
            }
            return;
        }
        vd2 vd2Var3 = new vd2();
        for (Object obj4 : ((oe2$e) obj).a) {
            if (obj4 instanceof Collection) {
                for (Object obj5 : (Collection) obj4) {
                    if (f(oe2_a, obj5)) {
                        vd2Var3.add(obj5);
                    }
                }
            } else if (f(oe2_a, obj4)) {
                vd2Var3.add(obj4);
            }
        }
        oe2_a.g = vd2Var3;
        oe2_a.h = true;
    }

    @Override // defpackage.if2
    public boolean d(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (!(obj instanceof List)) {
            le2.a("UnsupportedOperation ", getClass());
            return false;
        }
        List list = (List) obj;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (f(oe2_a, list.get(size))) {
                list.remove(size);
            }
        }
        return true;
    }

    @Override // defpackage.re2
    public final boolean f(oe2$a oe2_a, Object obj) {
        gm1 fieldWriter;
        gm1 fieldWriter2;
        if (obj == null) {
            return false;
        }
        ig2$a ig2_aG = oe2_a.a.g();
        if (obj instanceof Map) {
            String str = this.b;
            if (str != null) {
                obj = ((Map) obj).get(str);
            }
            if (obj == null) {
                return j();
            }
            if (this.d != null) {
                int i = 0;
                while (true) {
                    String[] strArr = this.d;
                    if (i >= strArr.length) {
                        break;
                    }
                    String str2 = strArr[i];
                    if (obj instanceof Map) {
                        obj = ((Map) obj).get(str2);
                    } else {
                        be3 be3VarL = ig2_aG.l(obj.getClass());
                        if (!(be3VarL instanceof ce3) || (fieldWriter2 = be3VarL.getFieldWriter(this.e[i])) == null) {
                            return false;
                        }
                        obj = fieldWriter2.a(obj);
                    }
                    if (obj == null) {
                        return this instanceof re2$k;
                    }
                    i++;
                }
            }
            Function function = this.f;
            if (function != null) {
                obj = function.apply(obj);
            }
            return i(obj);
        }
        be3 be3VarL2 = ig2_aG.l(obj.getClass());
        if (!(be3VarL2 instanceof ce3)) {
            Function function2 = this.f;
            if (function2 != null) {
                return i(function2.apply(obj));
            }
            if (this.b == null) {
                return i(obj);
            }
            return false;
        }
        Object objA = be3VarL2.getFieldWriter(this.c).a(obj);
        if (objA == null) {
            return false;
        }
        if (this.d != null) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.d;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str3 = strArr2[i2];
                if (objA instanceof Map) {
                    objA = ((Map) objA).get(str3);
                } else {
                    be3 be3VarL3 = ig2_aG.l(objA.getClass());
                    if (!(be3VarL3 instanceof ce3) || (fieldWriter = be3VarL3.getFieldWriter(this.e[i2])) == null) {
                        return false;
                    }
                    objA = fieldWriter.a(objA);
                }
                if (objA == null) {
                    return false;
                }
                i2++;
            }
        }
        Function function3 = this.f;
        if (function3 != null) {
            objA = function3.apply(objA);
        }
        return i(objA);
    }

    public abstract boolean i(Object obj);

    public boolean j() {
        return false;
    }

    public re2$g(String str, long j, String[] strArr, long[] jArr, Function function) {
        this.b = str;
        this.c = j;
        this.d = strArr;
        this.e = jArr;
        this.f = function;
    }
}
