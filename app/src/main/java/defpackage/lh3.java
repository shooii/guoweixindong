package defpackage;

import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lh3 extends xh3 {
    public static final lh3 f = new lh3(null, null);
    public Type b;
    public long c;
    public final String d;
    public final Locale e;

    public lh3(Type type, String str, Locale locale) {
        this.b = type;
        this.d = str;
        this.e = locale;
    }

    public static lh3 b(String str, Locale locale) {
        return str == null ? f : new lh3(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Optional optional = (Optional) obj;
        if (!optional.isPresent()) {
            ig2Var.G1();
            return;
        }
        Object obj3 = optional.get();
        Class<?> cls = obj3.getClass();
        String str = this.d;
        be3 be3VarE = str != null ? gm1.e(null, null, str, this.e, cls) : null;
        if (be3VarE == null) {
            be3VarE = ig2Var.V(cls);
        }
        be3VarE.write(ig2Var, obj3, obj2, this.b, this.c);
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Optional optional = (Optional) obj;
        if (!optional.isPresent()) {
            ig2Var.G1();
        } else {
            Object obj3 = optional.get();
            ig2Var.V(obj3.getClass()).writeJSONB(ig2Var, obj3, obj2, null, j);
        }
    }

    public lh3(String str, Locale locale) {
        this.d = str;
        this.e = locale;
    }
}
