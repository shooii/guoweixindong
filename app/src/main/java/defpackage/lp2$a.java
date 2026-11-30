package defpackage;

import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lp2$a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
    public final /* synthetic */ lp2 a;

    public lp2$a(lp2 lp2Var) {
        this.a = lp2Var;
    }

    public Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
        return lp2.a(this.a).a(bundle);
    }
}
