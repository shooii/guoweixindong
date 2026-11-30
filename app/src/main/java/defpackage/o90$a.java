package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o90$a implements Runnable {
    public final /* synthetic */ yl2 a;
    public final /* synthetic */ o90 b;

    public o90$a(o90 o90Var, yl2 yl2Var) {
        this.b = o90Var;
        this.a = yl2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [o90] */
    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    this.b.c(vw1.m(this.a));
                } catch (CancellationException unused) {
                    this.b.cancel(false);
                }
            } catch (ExecutionException e) {
                this.b.d(e.getCause());
            }
        } finally {
            this.b.g = null;
        }
    }
}
