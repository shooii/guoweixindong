package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lh$f {
    public final Handler a;
    public final AudioTrack$StreamEventCallback b;
    public final /* synthetic */ lh c;

    public lh$f(lh lhVar) {
        this.c = lhVar;
        Handler handlerZ = f85.z();
        this.a = handlerZ;
        lh$f$a lh_f_a = new lh$f$a(this, lhVar);
        this.b = lh_f_a;
        AudioTrack audioTrackU = lh.u(lhVar);
        Objects.requireNonNull(handlerZ);
        audioTrackU.registerStreamEventCallback(new qh(handlerZ), lh_f_a);
    }

    public static /* synthetic */ void a(lh$f lh_f) {
        lh_f.b();
    }

    public final void b() {
        lh.u(this.c).unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }

    public /* synthetic */ lh$f(lh lhVar, lh$a lh_a) {
        this(lhVar);
    }
}
