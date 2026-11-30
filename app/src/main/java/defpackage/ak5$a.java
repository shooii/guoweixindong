package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ak5$a extends km5 {
    public final /* synthetic */ er5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ak5 d;

    public ak5$a(ak5 ak5Var, er5 er5Var, boolean z) {
        this.d = ak5Var;
        this.b = er5Var;
        this.c = z;
    }

    @Override // defpackage.km5
    public final void a() {
        try {
            synchronized (Looper.getMainLooper()) {
                yj5.e(this.b);
            }
            if (this.c) {
                bk5.d(ak5.f(this.d));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
