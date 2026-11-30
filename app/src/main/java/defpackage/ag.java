package defpackage;

import android.media.MediaPlayer;
import android.media.MediaPlayer$OnErrorListener;
import net.bitdynamic.bitdynamicapp.view.AudioHistoryActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ag implements MediaPlayer$OnErrorListener {
    public final /* synthetic */ AudioHistoryActivity a;

    public /* synthetic */ ag(AudioHistoryActivity audioHistoryActivity) {
        this.a = audioHistoryActivity;
    }

    @Override // android.media.MediaPlayer$OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return AudioHistoryActivity.N0(this.a, mediaPlayer, i, i2);
    }
}
