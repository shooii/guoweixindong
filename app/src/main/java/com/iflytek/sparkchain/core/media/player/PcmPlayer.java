package com.iflytek.sparkchain.core.media.player;

import android.content.Context;
import com.iflytek.sparkchain.media.player.b;
import com.iflytek.sparkchain.media.record.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public class PcmPlayer extends b {
    public PcmPlayer(Context context) {
        super(context);
    }

    public boolean play(a aVar, PcmPlayer$PcmPlayerListener pcmPlayer$PcmPlayerListener) {
        setListener(pcmPlayer$PcmPlayerListener);
        return play(aVar);
    }

    public boolean rePlay(a aVar, PcmPlayer$PcmPlayerListener pcmPlayer$PcmPlayerListener) {
        super.setState(0);
        return play(aVar, pcmPlayer$PcmPlayerListener);
    }

    public PcmPlayer(Context context, int i, boolean z, boolean z2, boolean z3) {
        super(context, i, z, z2, z3);
    }
}
