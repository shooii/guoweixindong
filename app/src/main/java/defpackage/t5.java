package defpackage;

import android.media.MediaPlayer;
import android.media.MediaPlayer$OnCompletionListener;
import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class t5 implements MediaPlayer$OnCompletionListener {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public /* synthetic */ t5(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    @Override // android.media.MediaPlayer$OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        AiMeetingDetailActivity.P0(this.a, mediaPlayer);
    }
}
