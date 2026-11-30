package defpackage;

import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class oh implements Runnable {
    public final /* synthetic */ lh$d a;
    public final /* synthetic */ AudioDeviceInfo b;

    public /* synthetic */ oh(lh$d lh_d, AudioDeviceInfo audioDeviceInfo) {
        this.a = lh_d;
        this.b = audioDeviceInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lh$d.c(this.a, this.b);
    }
}
