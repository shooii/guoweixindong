package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fa$a {
    public final /* synthetic */ fa a;

    public fa$a(fa faVar) {
        this.a = faVar;
    }

    public void a() {
        this.a.e = SystemClock.uptimeMillis();
        fa faVar = this.a;
        faVar.c(faVar.e);
        if (this.a.b.size() > 0) {
            this.a.e().a();
        }
    }
}
