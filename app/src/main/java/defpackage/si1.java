package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class si1 extends tl1 {
    public si1(Type type, Class cls, int i, long j, String str, eg2 eg2Var, Method method) {
        super("$$any$$", type, cls, i, j, str, null, null, eg2Var, method, null, null);
    }

    public w63 C(xf2 xf2Var) {
        if (this.v != null) {
            return this.v;
        }
        w63 w63VarJ0 = xf2Var.j0(this.d);
        this.v = w63VarJ0;
        return w63VarJ0;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ri1
    public void f(Object obj, String str, Object obj2) {
        try {
            this.g.invoke(obj, str, obj2);
        } catch (Exception unused) {
            he2.a("any set error");
        }
    }

    @Override // defpackage.ri1
    public boolean v() {
        return true;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void x(xf2 xf2Var, Object obj) {
        try {
            this.g.invoke(obj, xf2Var.c0(), C(xf2Var).readObject(xf2Var, this.d, this.b, 0L));
        } catch (Exception e) {
            od2.a(xf2Var.s0("any set error"), e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        throw new UnsupportedOperationException();
    }
}
