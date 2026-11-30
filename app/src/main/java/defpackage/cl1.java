package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cl1 extends ul1 {
    public final long y;

    public cl1(String str, Class cls, int i, long j, String str2, Long l, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, l, eg2Var, field);
        this.y = md2.a.objectFieldOffset(field);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void A(xf2 xf2Var, Object obj) {
        z(xf2Var, obj);
    }

    @Override // defpackage.ul1
    public void E(Object obj, double d) {
        c(obj, Long.valueOf((long) d));
    }

    @Override // defpackage.ul1
    public void F(Object obj, float f) {
        c(obj, Long.valueOf((long) f));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        long jB0 = c55.b0(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(jB0);
        }
        md2.a.putLong(obj, this.y, jB0);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        long jV1 = xf2Var.V1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(jV1);
        }
        md2.a.putLong(obj, this.y, jV1);
    }
}
