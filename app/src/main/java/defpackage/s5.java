package defpackage;

import android.media.MediaPlayer;
import android.media.MediaPlayer$OnPreparedListener;
import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class s5 implements MediaPlayer$OnPreparedListener {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public /* synthetic */ s5(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    @Override // android.media.MediaPlayer$OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        AiMeetingDetailActivity.L0(this.a, mediaPlayer);
    }
}
