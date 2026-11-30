package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lh$f$a extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ lh a;
    public final /* synthetic */ lh$f b;

    public lh$f$a(lh$f lh_f, lh lhVar) {
        this.b = lh_f;
        this.a = lhVar;
    }

    @Override // android.media.AudioTrack$StreamEventCallback
    public void onDataRequest(AudioTrack audioTrack, int i) {
        lh.t(this.b.c).k(new rh());
    }

    @Override // android.media.AudioTrack$StreamEventCallback
    public void onPresentationEnded(AudioTrack audioTrack) {
        lh.t(this.b.c).k(new sh());
    }

    @Override // android.media.AudioTrack$StreamEventCallback
    public void onTearDown(AudioTrack audioTrack) {
        lh.t(this.b.c).k(new rh());
    }
}
