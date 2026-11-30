package com.iflytek.sparkchain.media.player;

import android.media.AudioManager$OnAudioFocusChangeListener;
import com.iflytek.sparkchain.utils.log.LogUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$a implements AudioManager$OnAudioFocusChangeListener {
    final /* synthetic */ b a;

    public b$a(b bVar) {
        this.a = bVar;
    }

    @Override // android.media.AudioManager$OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        if (i == -2 || i == -3 || i == -1) {
            LogUtil.d("PcmPlayer", "pause start");
            if (this.a.pause()) {
                LogUtil.d("PcmPlayer", "pause success");
                b.access$002(this.a, true);
                b.access$100(this.a);
                return;
            }
            return;
        }
        if (i == 1) {
            LogUtil.d("PcmPlayer", "resume start");
            if (b.access$000(this.a)) {
                b.access$002(this.a, false);
                if (this.a.resume()) {
                    LogUtil.d("PcmPlayer", "resume success");
                    b.access$200(this.a);
                }
            }
        }
    }
}
