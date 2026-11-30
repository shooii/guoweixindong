package defpackage;

import androidx.media3.exoplayer.r;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class vn4 implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ int b;

    public /* synthetic */ vn4(r rVar, int i) {
        this.a = rVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r.d(this.a, this.b);
    }
}
