package defpackage;

import android.media.MediaDrm;
import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vu1$a {
    public static boolean a(MediaDrm mediaDrm, String str, int i) {
        return mediaDrm.requiresSecureDecoder(str, i);
    }

    public static void b(MediaDrm mediaDrm, byte[] bArr, dv3 dv3Var) {
        LogSessionId logSessionIdA = dv3Var.a();
        if (logSessionIdA.equals(cv3.a())) {
            return;
        }
        uu1.a(fw3.n(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
    }
}
