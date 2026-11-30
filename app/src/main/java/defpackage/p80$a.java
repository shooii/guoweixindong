package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p80$a implements kw1 {
    public final /* synthetic */ p80 a;

    public p80$a(p80 p80Var) {
        this.a = p80Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        synchronized (this.a.a) {
            try {
                this.a.d.stop();
                int iOrdinal = this.a.j.ordinal();
                if ((iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) && !(th instanceof CancellationException)) {
                    wn2.m("CaptureSession", "Opening session with fail " + this.a.j, th);
                    this.a.s();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }

    public void b(Void r1) {
    }
}
