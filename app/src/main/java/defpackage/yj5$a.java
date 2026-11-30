package defpackage;

import android.content.Context;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class yj5$a extends km5 {
    public final /* synthetic */ Context b;

    public yj5$a(Context context) {
        this.b = context;
    }

    @Override // defpackage.km5
    public final void a() {
        try {
            bk5.k(this.b);
            bk5.m(this.b);
            bk5.l(this.b);
            ml5.b(this.b);
            kl5.c(this.b);
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            ak5.l(th, "Lg", "proL");
        }
    }
}
