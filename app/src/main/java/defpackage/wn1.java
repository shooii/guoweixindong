package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wn1 extends tn1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public wn1(String str, int i, long j, String str2, String str3, Field field) {
        Class cls = Integer.TYPE;
        super(str, i, j, str2, str3, cls, cls, field, null);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Integer.valueOf(z(obj));
    }

    @Override // defpackage.tn1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        int iZ = z(obj);
        if (iZ == 0 && ig2Var.b0(ig2$b.NotWriteDefaultValue)) {
            return false;
        }
        y(ig2Var, iZ);
        return true;
    }

    @Override // defpackage.tn1, defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.m1(z(obj));
    }

    public int z(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return 0;
        }
        try {
            long j = this.k;
            return j != -1 ? md2.a.getInt(obj, j) : this.i.getInt(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return 0;
        }
    }
}
