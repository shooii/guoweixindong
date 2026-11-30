package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class om1 extends rm1 {
    public om1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
    }

    @Override // defpackage.rm1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            boolean zBooleanValue = ((Boolean) a(obj)).booleanValue();
            if (!zBooleanValue && ((this.d | ig2Var.T()) & ig2$b.NotWriteDefaultValue.mask) != 0) {
                return false;
            }
            y(ig2Var, zBooleanValue);
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }
}
