package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pm1 extends om1 {
    public pm1(String str, int i, long j, String str2, String str3, Field field, Class cls) {
        super(str, i, j, str2, str3, cls, cls, field, null);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Boolean.valueOf(z(obj));
    }

    public boolean z(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return false;
        }
        try {
            long j = this.k;
            return j != -1 ? md2.a.getBoolean(obj, j) : this.i.getBoolean(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return false;
        }
    }
}
