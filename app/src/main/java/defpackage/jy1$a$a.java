package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jy1$a$a {
    public sm4 a;
    public Looper b;

    public jy1$a a() {
        if (this.a == null) {
            this.a = new wa();
        }
        if (this.b == null) {
            this.b = Looper.getMainLooper();
        }
        return new jy1$a(this.a, null, this.b, null);
    }
}
