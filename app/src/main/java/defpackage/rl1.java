package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rl1 extends tl1 {
    public rl1(String str, Type type, Class cls, int i, long j, String str2, eg2 eg2Var, Method method, Field field) {
        super(str, type, cls, i, j, str2, null, null, eg2Var, method, field, null);
    }

    public w63 C(xf2 xf2Var) {
        if (this.v != null) {
            return this.v;
        }
        w63 w63VarT = t(xf2Var);
        if (w63VarT instanceof hc3) {
            vc3 vc3Var = vc3.c;
            this.v = vc3Var;
            return vc3Var;
        }
        if (!(w63VarT instanceof kc3)) {
            return oc3.c;
        }
        w63 w63VarJ0 = xf2Var.j0(((kc3) w63VarT).e);
        this.v = w63VarJ0;
        return w63VarJ0;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        if (obj2 == null) {
            return;
        }
        try {
            Map map = (Map) this.g.invoke(obj, null);
            if (map == Collections.EMPTY_MAP || map == null || "java.util.Collections$UnmodifiableMap".equals(map.getClass().getName())) {
                return;
            }
            eg2 eg2Var = this.l;
            if (eg2Var != null) {
                eg2Var.j(obj2);
            }
            map.putAll((Map) obj2);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.ri1
    public void f(Object obj, String str, Object obj2) {
        try {
            ((Map) this.g.invoke(obj, null)).put(str, obj2);
        } catch (Exception unused) {
            ge2.a("set ", this.b, " error");
        }
    }

    @Override // defpackage.ri1
    public boolean v() {
        return true;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void x(xf2 xf2Var, Object obj) {
        try {
            ((Map) this.g.invoke(obj, null)).put(xf2Var.c0(), C(xf2Var).readObject(xf2Var, m(), this.b, 0L));
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        if (this.w == null) {
            this.w = xf2Var.b0().j(this.d);
        }
        boolean zA0 = xf2Var.A0();
        w63 w63Var = this.w;
        c(obj, zA0 ? w63Var.readJSONBObject(xf2Var, m(), this.b, this.e) : w63Var.readObject(xf2Var, m(), this.b, this.e));
    }
}
