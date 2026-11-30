package defpackage;

import android.media.AudioTrack;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ih implements Runnable {
    public final /* synthetic */ AudioTrack a;
    public final /* synthetic */ Handler b;
    public final /* synthetic */ cm2 c;

    public /* synthetic */ ih(AudioTrack audioTrack, Handler handler, cm2 cm2Var) {
        this.a = audioTrack;
        this.b = handler;
        this.c = cm2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lh.a(this.a, this.b, this.c);
    }
}
