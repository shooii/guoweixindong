package defpackage;

import android.media.MediaPlayer;
import android.media.MediaPlayer$OnPreparedListener;
import net.bitdynamic.bitdynamicapp.view.AudioHistoryActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class yf implements MediaPlayer$OnPreparedListener {
    public final /* synthetic */ AudioHistoryActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ yf(AudioHistoryActivity audioHistoryActivity, int i) {
        this.a = audioHistoryActivity;
        this.b = i;
    }

    @Override // android.media.MediaPlayer$OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        AudioHistoryActivity.M0(this.a, this.b, mediaPlayer);
    }
}
