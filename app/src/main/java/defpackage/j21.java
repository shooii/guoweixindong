package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class j21 implements e21$a {
    public final long a;
    public final j21$a b;

    public j21(j21$a j21_a, long j) {
        this.a = j;
        this.b = j21_a;
    }

    @Override // defpackage.e21$a
    public e21 build() {
        File fileA = this.b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return k21.c(fileA, this.a);
        }
        return null;
    }
}
