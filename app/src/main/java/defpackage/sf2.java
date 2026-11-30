package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sf2 extends oe2 {
    public final if2 f;
    public final if2 g;
    public final boolean h;
    public final boolean i;

    public sf2(String str, if2 if2Var, if2 if2Var2, oe2$b... oe2_bArr) {
        super(str, oe2_bArr);
        this.f = if2Var;
        this.g = if2Var2;
        boolean z = if2Var instanceof nf2;
        boolean z2 = true;
        this.h = (z || (if2Var instanceof of2)) && ((if2Var2 instanceof nf2) || (if2Var2 instanceof of2));
        if ((if2Var instanceof if2$d) || ((z && ((nf2) if2Var).a < 0) || (if2Var2 instanceof if2$d) || ((if2Var2 instanceof nf2) && ((nf2) if2Var2).a < 0))) {
            z2 = false;
        }
        this.i = z2;
    }

    @Override // defpackage.oe2
    public boolean b(Object obj) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, this.g, 0L);
        oe2_a.f = obj;
        this.f.c(oe2_a);
        if (oe2_a.g == null) {
            return false;
        }
        return this.g.b(new oe2$a(this, oe2_a, this.g, null, 0L));
    }

    @Override // defpackage.oe2
    public Object c(Object obj) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, this.g, 0L);
        oe2_a.f = obj;
        this.f.c(oe2_a);
        if (oe2_a.g == null) {
            return null;
        }
        oe2$a oe2_a2 = new oe2$a(this, oe2_a, this.g, null, 0L);
        this.g.c(oe2_a2);
        Object obj2 = oe2_a2.g;
        if ((this.d & oe2$b.AlwaysReturnList.mask) == 0) {
            return obj2;
        }
        if (obj2 == null) {
            return new vd2();
        }
        return !(obj2 instanceof List) ? vd2.of(obj2) : obj2;
    }

    @Override // defpackage.oe2
    public Object d(xf2 xf2Var) {
        if (xf2Var == null) {
            return null;
        }
        if (!this.i) {
            return c(xf2Var.w1());
        }
        oe2$a oe2_a = new oe2$a(this, null, this.f, this.g, 0L);
        this.f.a(xf2Var, oe2_a);
        oe2$a oe2_a2 = new oe2$a(this, oe2_a, this.g, null, 0L);
        boolean z = oe2_a.h;
        if2 if2Var = this.g;
        if (z) {
            if2Var.c(oe2_a2);
        } else {
            if2Var.a(xf2Var, oe2_a2);
        }
        Object objOf = oe2_a2.g;
        if ((this.d & oe2$b.AlwaysReturnList.mask) != 0) {
            if (objOf == null) {
                objOf = new vd2();
            } else if (!(objOf instanceof List)) {
                objOf = vd2.of(objOf);
            }
        }
        return objOf instanceof oe2$e ? ((oe2$e) objOf).a : objOf;
    }

    @Override // defpackage.oe2
    public boolean i() {
        return this.h;
    }

    @Override // defpackage.oe2
    public boolean n(Object obj) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, this.g, 0L);
        oe2_a.f = obj;
        this.f.c(oe2_a);
        if (oe2_a.g == null) {
            return false;
        }
        return this.g.d(new oe2$a(this, oe2_a, this.g, null, 0L));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    @Override // defpackage.oe2
    public void o(Object obj, Object obj2) {
        Object ie2Var;
        xf2$c xf2_cF;
        if2 if2Var;
        ri1 fieldReader;
        if2 if2Var2;
        oe2$a oe2_a = new oe2$a(this, null, this.f, this.g, 0L);
        oe2_a.f = obj;
        this.f.c(oe2_a);
        if (oe2_a.g == null) {
            if2 if2Var3 = this.g;
            if (if2Var3 instanceof nf2) {
                ie2Var = new vd2();
            } else if (!(if2Var3 instanceof of2)) {
                return;
            } else {
                ie2Var = new ie2();
            }
            oe2_a.g = ie2Var;
            if (obj instanceof Map) {
                if2 if2Var4 = this.f;
                if (if2Var4 instanceof of2) {
                    ((Map) obj).put(((of2) if2Var4).a, ie2Var);
                } else if (obj instanceof List) {
                    if2Var2 = this.f;
                    if (if2Var2 instanceof nf2) {
                        ((List) obj).set(((nf2) if2Var2).a, ie2Var);
                    } else if (obj != null) {
                        Class<?> cls = obj.getClass();
                        xf2_cF = f();
                        w63 w63VarJ = xf2_cF.j(cls);
                        if2Var = this.f;
                        if ((if2Var instanceof of2) && (fieldReader = w63VarJ.getFieldReader(((of2) if2Var).b)) != null) {
                            Object objCreateInstance = fieldReader.n(xf2_cF).createInstance();
                            fieldReader.c(obj, objCreateInstance);
                            oe2_a.g = objCreateInstance;
                        }
                    }
                } else if (obj != null) {
                    Class<?> cls2 = obj.getClass();
                    xf2_cF = f();
                    w63 w63VarJ2 = xf2_cF.j(cls2);
                    if2Var = this.f;
                    if (if2Var instanceof of2) {
                        Object objCreateInstance2 = fieldReader.n(xf2_cF).createInstance();
                        fieldReader.c(obj, objCreateInstance2);
                        oe2_a.g = objCreateInstance2;
                    }
                }
            } else if (obj instanceof List) {
                if2Var2 = this.f;
                if (if2Var2 instanceof nf2) {
                    ((List) obj).set(((nf2) if2Var2).a, ie2Var);
                } else if (obj != null) {
                    Class<?> cls3 = obj.getClass();
                    xf2_cF = f();
                    w63 w63VarJ3 = xf2_cF.j(cls3);
                    if2Var = this.f;
                    if (if2Var instanceof of2) {
                        Object objCreateInstance3 = fieldReader.n(xf2_cF).createInstance();
                        fieldReader.c(obj, objCreateInstance3);
                        oe2_a.g = objCreateInstance3;
                    }
                }
            } else if (obj != null) {
                Class<?> cls4 = obj.getClass();
                xf2_cF = f();
                w63 w63VarJ4 = xf2_cF.j(cls4);
                if2Var = this.f;
                if (if2Var instanceof of2) {
                    Object objCreateInstance4 = fieldReader.n(xf2_cF).createInstance();
                    fieldReader.c(obj, objCreateInstance4);
                    oe2_a.g = objCreateInstance4;
                }
            }
        }
        this.g.e(new oe2$a(this, oe2_a, this.g, null, 0L), obj2);
    }
}
