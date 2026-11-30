package defpackage;

import android.media.MediaCodec$CryptoInfo;
import android.media.MediaCodec$CryptoInfo$Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ul0$b {
    public final MediaCodec$CryptoInfo a;
    public final MediaCodec$CryptoInfo$Pattern b;

    public ul0$b(MediaCodec$CryptoInfo mediaCodec$CryptoInfo) {
        this.a = mediaCodec$CryptoInfo;
        this.b = new MediaCodec$CryptoInfo$Pattern(0, 0);
    }

    public static /* synthetic */ void a(ul0$b ul0_b, int i, int i2) {
        ul0_b.b(i, i2);
    }

    public final void b(int i, int i2) {
        this.b.set(i, i2);
        this.a.setPattern(this.b);
    }

    public /* synthetic */ ul0$b(MediaCodec$CryptoInfo mediaCodec$CryptoInfo, ul0$a ul0_a) {
        this(mediaCodec$CryptoInfo);
    }
}
