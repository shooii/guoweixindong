package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nl1 extends ml1 {
    public final long A;

    public nl1(String str, Type type, Class cls, Type type2, Class cls2, int i, long j, String str2, Locale locale, Collection collection, eg2 eg2Var, Field field) {
        super(str, type, cls, type2, cls2, i, j, str2, locale, collection, eg2Var, null, field, null);
        this.A = md2.a.objectFieldOffset(field);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(obj2);
        }
        md2.a.putObject(obj, this.A, obj2);
    }
}
