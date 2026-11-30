package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s35 implements r35 {
    public final Set a;
    public final q35 b;
    public final v35 c;

    public s35(Set set, q35 q35Var, v35 v35Var) {
        this.a = set;
        this.b = q35Var;
        this.c = v35Var;
    }

    public o35 a(String str, Class cls, i81 i81Var, y25 y25Var) {
        if (this.a.contains(i81Var)) {
            return new u35(this.b, str, i81Var, y25Var, this.c);
        }
        kj5.a("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{i81Var, this.a});
        return null;
    }
}
