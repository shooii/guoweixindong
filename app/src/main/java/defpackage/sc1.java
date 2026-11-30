package defpackage;

import androidx.media3.exoplayer.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class sc1 implements Runnable {
    public final /* synthetic */ i a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ sc1(i iVar, int i, boolean z) {
        this.a = iVar;
        this.b = i;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.k(this.a, this.b, this.c);
    }
}
