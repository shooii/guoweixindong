package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uk1 extends ul1 {
    public final long y;

    public uk1(String str, Class cls, int i, String str2, Integer num, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, 0L, str2, num, eg2Var, field);
        this.y = md2.a.objectFieldOffset(field);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void A(xf2 xf2Var, Object obj) {
        a(obj, xf2Var.T1());
    }

    @Override // defpackage.ul1
    public void E(Object obj, double d) {
        c(obj, Integer.valueOf((int) d));
    }

    @Override // defpackage.ul1
    public void F(Object obj, float f) {
        c(obj, Integer.valueOf((int) f));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void b(Object obj, long j) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(j);
        }
        md2.a.putInt(obj, this.y, (int) j);
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        int iY = c55.Y(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(iY);
        }
        md2.a.putInt(obj, this.y, iY);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Integer.valueOf(xf2Var.T1());
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        int iT1 = xf2Var.T1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(iT1);
        }
        md2.a.putInt(obj, this.y, iT1);
    }
}
