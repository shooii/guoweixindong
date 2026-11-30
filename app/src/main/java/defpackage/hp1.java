package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hp1 implements h03 {
    public final hp1$d a;

    public hp1(hp1$d hp1_d) {
        this.a = hp1_d;
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return d((File) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((File) obj, i, i2, jn3Var);
    }

    public h03$a c(File file, int i, int i2, jn3 jn3Var) {
        return new h03$a(new j63(file), new hp1$c(file, this.a));
    }

    public boolean d(File file) {
        return true;
    }
}
