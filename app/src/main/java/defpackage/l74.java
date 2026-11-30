package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class l74 implements Runnable {
    public final /* synthetic */ k74$e a;
    public final /* synthetic */ Typeface b;

    public /* synthetic */ l74(k74$e k74_e, Typeface typeface) {
        this.a = k74_e;
        this.b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k74$e.a(this.a, this.b);
    }
}
