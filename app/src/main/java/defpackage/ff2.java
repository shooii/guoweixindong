package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ff2 extends oe2 {
    public final List f;
    public final boolean g;
    public final boolean h;

    public ff2(String str, List list, oe2$b... oe2_bArr) {
        super(str, oe2_bArr);
        this.f = list;
        Iterator it = list.iterator();
        boolean z = true;
        boolean z2 = true;
        while (it.hasNext()) {
            if2 if2Var = (if2) it.next();
            if (!(if2Var instanceof nf2)) {
                if (!(if2Var instanceof of2)) {
                    z = false;
                    break;
                }
            } else if (((nf2) if2Var).a < 0) {
                z2 = false;
            }
        }
        this.h = z2;
        this.g = z;
    }

    @Override // defpackage.oe2
    public boolean b(Object obj) {
        int size = this.f.size();
        if (size == 0) {
            return obj != null;
        }
        int i = 0;
        oe2$a oe2_a = null;
        while (i < size) {
            if2 if2Var = (if2) this.f.get(i);
            int i2 = i + 1;
            ff2 ff2Var = this;
            oe2$a oe2_a2 = new oe2$a(ff2Var, oe2_a, if2Var, i2 < size ? (if2) this.f.get(i2) : null, 0L);
            if (i == 0) {
                oe2_a2.f = obj;
            }
            if (i == size - 1) {
                return if2Var.b(oe2_a2);
            }
            if2Var.c(oe2_a2);
            oe2_a = oe2_a2;
            this = ff2Var;
            i = i2;
        }
        return false;
    }

    @Override // defpackage.oe2
    public Object c(Object obj) {
        int size = this.f.size();
        if (size == 0) {
            return obj;
        }
        int i = 0;
        oe2$a oe2_a = null;
        while (i < size) {
            if2 if2Var = (if2) this.f.get(i);
            int i2 = i + 1;
            ff2 ff2Var = this;
            oe2$a oe2_a2 = new oe2$a(ff2Var, oe2_a, if2Var, i2 < size ? (if2) this.f.get(i2) : null, 0L);
            if (i == 0) {
                oe2_a2.f = obj;
            }
            if2Var.c(oe2_a2);
            oe2_a = oe2_a2;
            this = ff2Var;
            i = i2;
        }
        Object obj2 = oe2_a.g;
        if ((oe2_a.a.d & oe2$b.AlwaysReturnList.mask) == 0) {
            return obj2;
        }
        if (obj2 == null) {
            return new vd2();
        }
        return !(obj2 instanceof List) ? vd2.of(obj2) : obj2;
    }

    @Override // defpackage.oe2
    public Object d(xf2 xf2Var) {
        int size;
        ff2 ff2Var;
        if (xf2Var == null || (size = this.f.size()) == 0) {
            return null;
        }
        if (!this.h) {
            return c(xf2Var.w1());
        }
        int i = 0;
        oe2$a oe2_a = null;
        boolean z = false;
        while (true) {
            if (i >= size) {
                ff2Var = this;
                break;
            }
            if2 if2Var = (if2) this.f.get(i);
            i++;
            ff2Var = this;
            oe2$a oe2_a2 = new oe2$a(ff2Var, oe2_a, if2Var, i < size ? (if2) this.f.get(i) : null, 0L);
            if (z) {
                if2Var.c(oe2_a2);
            } else {
                if2Var.a(xf2Var, oe2_a2);
            }
            if (oe2_a2.h) {
                if (oe2_a2.g == null) {
                    oe2_a = oe2_a2;
                    break;
                }
                z = true;
            }
            oe2_a = oe2_a2;
            this = ff2Var;
        }
        Object obj = oe2_a.g;
        if (obj instanceof oe2$e) {
            obj = ((oe2$e) obj).a;
        }
        if ((ff2Var.d & oe2$b.AlwaysReturnList.mask) == 0) {
            return obj;
        }
        if (obj == null) {
            return new vd2();
        }
        return !(obj instanceof List) ? vd2.of(obj) : obj;
    }

    @Override // defpackage.oe2
    public boolean i() {
        return this.g;
    }

    @Override // defpackage.oe2
    public boolean n(Object obj) {
        int size = this.f.size();
        if (size == 0) {
            return false;
        }
        int i = 0;
        oe2$a oe2_a = null;
        while (i < size) {
            if2 if2Var = (if2) this.f.get(i);
            int i2 = i + 1;
            ff2 ff2Var = this;
            oe2$a oe2_a2 = new oe2$a(ff2Var, oe2_a, if2Var, i2 < size ? (if2) this.f.get(i2) : null, 0L);
            if (i == 0) {
                oe2_a2.f = obj;
            }
            if (i == size - 1) {
                return if2Var.d(oe2_a2);
            }
            if2Var.c(oe2_a2);
            if (oe2_a2.g == null) {
                return false;
            }
            oe2_a = oe2_a2;
            this = ff2Var;
            i = i2;
        }
        return false;
    }

    @Override // defpackage.oe2
    public void o(Object obj, Object obj2) {
        Object ie2Var;
        ri1 fieldReader;
        int size = this.f.size();
        oe2$a oe2_a = null;
        int i = 0;
        while (true) {
            int i2 = size - 1;
            List list = this.f;
            if (i >= i2) {
                ff2 ff2Var = this;
                oe2$a oe2_a2 = new oe2$a(ff2Var, oe2_a, (if2) list.get(0), null, 0L);
                oe2_a2.f = obj;
                ((if2) ff2Var.f.get(i2)).e(oe2_a2, obj2);
                return;
            }
            if2 if2Var = (if2) list.get(i);
            int i3 = i + 1;
            if2 if2Var2 = i3 < size ? (if2) this.f.get(i3) : null;
            ff2 ff2Var2 = this;
            oe2$a oe2_a3 = new oe2$a(ff2Var2, oe2_a, if2Var, if2Var2, 0L);
            if (i == 0) {
                oe2_a3.f = obj;
            }
            if2Var.c(oe2_a3);
            if (oe2_a3.g == null && if2Var2 != null) {
                if (obj2 == null) {
                    return;
                }
                Object obj3 = i == 0 ? obj : oe2_a3.b.g;
                if (if2Var2 instanceof nf2) {
                    ie2Var = new vd2();
                } else if (!(if2Var2 instanceof of2)) {
                    return;
                } else {
                    ie2Var = new ie2();
                }
                oe2_a3.g = ie2Var;
                if ((obj3 instanceof Map) && (if2Var instanceof of2)) {
                    ((Map) obj3).put(((of2) if2Var).a, ie2Var);
                } else if ((obj3 instanceof List) && (if2Var instanceof nf2)) {
                    List list2 = (List) obj3;
                    int i4 = ((nf2) if2Var).a;
                    if (i4 == list2.size()) {
                        list2.add(ie2Var);
                    } else {
                        list2.set(i4, ie2Var);
                    }
                } else if (obj3 != null) {
                    Class<?> cls = obj3.getClass();
                    xf2$c xf2_cF = ff2Var2.f();
                    w63 w63VarJ = xf2_cF.j(cls);
                    if ((if2Var instanceof of2) && (fieldReader = w63VarJ.getFieldReader(((of2) if2Var).b)) != null) {
                        Object objCreateInstance = fieldReader.n(xf2_cF).createInstance();
                        fieldReader.c(obj3, objCreateInstance);
                        oe2_a3.g = objCreateInstance;
                    }
                }
            }
            oe2_a = oe2_a3;
            this = ff2Var2;
            i = i3;
        }
    }
}
