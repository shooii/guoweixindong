package defpackage;

import android.media.MediaCodecInfo$VideoCapabilities;
import android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint;
import android.os.Build$VERSION;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ot2$a {
    public static int a(MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilities, int i, int i2, double d) {
        List<MediaCodecInfo$VideoCapabilities$PerformancePoint> supportedPerformancePoints = mediaCodecInfo$VideoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
            return 0;
        }
        int iC = c(supportedPerformancePoints, new MediaCodecInfo$VideoCapabilities$PerformancePoint(i, i2, (int) d));
        if (iC == 1 && ot2.a() == null) {
            ot2.b(Boolean.valueOf(d()));
            if (ot2.a().booleanValue()) {
                return 0;
            }
        }
        return iC;
    }

    public static int b(boolean z) {
        MediaCodecInfo$VideoCapabilities videoCapabilities;
        List<MediaCodecInfo$VideoCapabilities$PerformancePoint> supportedPerformancePoints;
        try {
            zr1 zr1VarP = new zr1$b().y0("video/avc").P();
            if (zr1VarP.o != null) {
                List listM = yt2.m(tt2.a, zr1VarP, z, false);
                for (int i = 0; i < listM.size(); i++) {
                    if (((nt2) listM.get(i)).d != null && (videoCapabilities = ((nt2) listM.get(i)).d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        return c(supportedPerformancePoints, new MediaCodecInfo$VideoCapabilities$PerformancePoint(1280, 720, 60));
                    }
                }
            }
        } catch (yt2$c unused) {
        }
        return 0;
    }

    public static int c(List list, MediaCodecInfo$VideoCapabilities$PerformancePoint mediaCodecInfo$VideoCapabilities$PerformancePoint) {
        for (int i = 0; i < list.size(); i++) {
            if (((MediaCodecInfo$VideoCapabilities$PerformancePoint) list.get(i)).covers(mediaCodecInfo$VideoCapabilities$PerformancePoint)) {
                return 2;
            }
        }
        return 1;
    }

    public static boolean d() {
        int iB = Build$VERSION.SDK_INT >= 35 ? 2 : b(false);
        int iB2 = b(true);
        if (iB == 0) {
            return true;
        }
        if (iB2 == 0) {
            return iB != 2;
        }
        return (iB == 2 && iB2 == 2) ? false : true;
    }
}
