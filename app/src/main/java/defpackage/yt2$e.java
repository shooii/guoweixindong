package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$CodecCapabilities;
import android.media.MediaCodecList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yt2$e implements yt2$d {
    public final int a;
    public MediaCodecInfo[] b;

    public yt2$e(boolean z, boolean z2, boolean z3) {
        this.a = (z || z2 || z3) ? 1 : 0;
    }

    @Override // defpackage.yt2$d
    public MediaCodecInfo a(int i) {
        f();
        return this.b[i];
    }

    @Override // defpackage.yt2$d
    public boolean b(String str, String str2, MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        return mediaCodecInfo$CodecCapabilities.isFeatureSupported(str);
    }

    @Override // defpackage.yt2$d
    public boolean c(String str, String str2, MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        return mediaCodecInfo$CodecCapabilities.isFeatureRequired(str);
    }

    @Override // defpackage.yt2$d
    public int d() {
        f();
        return this.b.length;
    }

    @Override // defpackage.yt2$d
    public boolean e() {
        return true;
    }

    public final void f() {
        if (this.b == null) {
            this.b = new MediaCodecList(this.a).getCodecInfos();
        }
    }
}
