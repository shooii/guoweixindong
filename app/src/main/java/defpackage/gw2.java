package defpackage;

import android.media.MediaPlayer;
import android.media.MediaPlayer$OnPreparedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class gw2 implements MediaPlayer$OnPreparedListener {
    public final /* synthetic */ kw2 a;

    public /* synthetic */ gw2(kw2 kw2Var) {
        this.a = kw2Var;
    }

    @Override // android.media.MediaPlayer$OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        kw2.O1(this.a, mediaPlayer);
    }
}
