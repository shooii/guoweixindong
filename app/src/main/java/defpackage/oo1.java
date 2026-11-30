package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class oo1 extends xm1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public oo1(String str, int i, long j, String str2, String str3, Field field) {
        Class cls = Long.TYPE;
        super(str, i, j, str2, str3, cls, cls, field, null);
    }

    public long A(Object obj) {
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

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Long.valueOf(A(obj));
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        z(ig2Var, A(obj));
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        n(ig2Var, false, A(obj));
    }
}
