package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a50$a implements Runnable {
    public final /* synthetic */ a50 a;

    public a50$a(a50 a50Var) {
        this.a = a50Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a50.d();
            a50.e(this.a).l();
        } catch (Exception e) {
            a50.f(this.a, e);
            Log.e(a50.d(), "Failed to open camera", e);
        }
    }
}
