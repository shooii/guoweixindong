package defpackage;

import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d93$b {
    public final Class a;
    public final ya0 b;
    public final boolean c;
    public final boolean d;
    public final ri1[] e;
    public final boolean f;

    public d93$b(Class cls, ya0 ya0Var, boolean z, ri1[] ri1VarArr) {
        this.a = cls;
        this.b = ya0Var;
        this.c = Modifier.isPublic(cls.getModifiers());
        this.d = z;
        this.e = ri1VarArr;
        boolean z2 = false;
        for (ri1 ri1Var : ri1VarArr) {
            if (ri1Var.c == String.class) {
                z2 = true;
                break;
            }
        }
        this.f = z2;
    }
}
