package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cm5 extends gm5 {
    public int b;
    public String c;

    public cm5(String str, gm5 gm5Var) {
        super(gm5Var);
        this.b = 30;
        this.c = str;
    }

    public static int f(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            ak5.l(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // defpackage.gm5
    public final boolean c() {
        return f(this.c) >= this.b;
    }
}
