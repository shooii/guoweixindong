package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class go1 extends do1 {
    public go1(String str, int i, long j, String str2, String str3, Field field) {
        super(str, i, j, str2, str3, Byte.TYPE, field, null);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Byte.valueOf(z(obj));
    }

    @Override // defpackage.do1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        y(ig2Var, z(obj));
        return true;
    }

    @Override // defpackage.do1, defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.m1(z(obj));
    }

    public byte z(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return (byte) 0;
        }
        try {
            long j = this.k;
            return j != -1 ? md2.a.getByte(obj, j) : this.i.getByte(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return (byte) 0;
        }
    }
}
