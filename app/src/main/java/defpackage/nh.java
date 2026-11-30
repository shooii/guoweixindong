package defpackage;

import android.media.AudioRouting;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class nh implements Runnable {
    public final /* synthetic */ lh$d a;
    public final /* synthetic */ AudioRouting b;

    public /* synthetic */ nh(lh$d lh_d, AudioRouting audioRouting) {
        this.a = lh_d;
        this.b = audioRouting;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lh$d.b(this.a, this.b);
    }
}
