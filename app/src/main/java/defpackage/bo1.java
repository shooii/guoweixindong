package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bo1 extends yn1 {
    public bo1(String str, int i, long j, String str2, String str3, Field field) {
        super(str, i, j, str2, str3, Long.TYPE, field, null);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Long.valueOf(z(obj));
    }

    @Override // defpackage.yn1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        long jZ = z(obj);
        if (jZ == 0 && ig2Var.b0(ig2$b.NotWriteDefaultValue)) {
            return false;
        }
        y(ig2Var, jZ);
        return true;
    }

    @Override // defpackage.yn1, defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.q1(z(obj));
    }

    public long z(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return 0L;
        }
        try {
            long j = this.k;
            return j != -1 ? md2.a.getLong(obj, j) : this.i.getLong(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return 0L;
        }
    }
}
