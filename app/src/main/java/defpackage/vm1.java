package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vm1 extends gm1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public vm1(String str, int i, long j, String str2, String str3, Field field) {
        Class cls = Character.TYPE;
        super(str, i, j, str2, str3, cls, cls, field, null);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Character.valueOf(y(obj));
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        char cY = y(obj);
        u(ig2Var);
        ig2Var.R0(cY);
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.R0(y(obj));
    }

    public char y(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return (char) 0;
        }
        try {
            long j = this.k;
            return j != -1 ? md2.a.getChar(obj, j) : this.i.getChar(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return (char) 0;
        }
    }
}
