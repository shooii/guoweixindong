package defpackage;

import com.journeyapps.barcodescanner.b$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class u70 implements Runnable {
    public final /* synthetic */ b$a a;
    public final /* synthetic */ cn b;

    public /* synthetic */ u70(b$a b_a, cn cnVar) {
        this.a = b_a;
        this.b = cnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b$a.c(this.a, this.b);
    }
}
