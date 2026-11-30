package defpackage;

import android.media.MediaPlayer;
import android.media.MediaPlayer$OnCompletionListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class hw2 implements MediaPlayer$OnCompletionListener {
    public final /* synthetic */ kw2 a;

    public /* synthetic */ hw2(kw2 kw2Var) {
        this.a = kw2Var;
    }

    @Override // android.media.MediaPlayer$OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        kw2.P1(this.a, mediaPlayer);
    }
}
