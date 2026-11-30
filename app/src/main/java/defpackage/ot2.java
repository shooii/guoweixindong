package defpackage;

import android.media.MediaCodecInfo$VideoCapabilities;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ot2 {
    public static Boolean a;

    public static /* synthetic */ Boolean a() {
        return a;
    }

    public static /* synthetic */ Boolean b(Boolean bool) {
        a = bool;
        return bool;
    }

    public static int c(MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilities, int i, int i2, double d) {
        Boolean bool = a;
        if (bool == null || !bool.booleanValue()) {
            return ot2$a.a(mediaCodecInfo$VideoCapabilities, i, i2, d);
        }
        return 0;
    }
}
