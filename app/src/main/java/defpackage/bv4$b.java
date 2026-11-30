package defpackage;

import android.media.MediaCodec;
import android.os.Build$VERSION;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv4$b implements jt2$b {
    @Override // defpackage.jt2$b
    public jt2 b(jt2$a jt2_a) throws Throwable {
        MediaCodec mediaCodec = null;
        try {
            MediaCodec mediaCodecC = c(jt2_a);
            try {
                z15.a("configureCodec");
                Surface surface = jt2_a.d;
                mediaCodecC.configure(jt2_a.b, surface, jt2_a.e, (surface == null && jt2_a.a.k && Build$VERSION.SDK_INT >= 35) ? 8 : 0);
                z15.b();
                z15.a("startCodec");
                mediaCodecC.start();
                z15.b();
                return new bv4(mediaCodecC, jt2_a.f, null);
            } catch (IOException | RuntimeException e) {
                e = e;
                mediaCodec = mediaCodecC;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (IOException | RuntimeException e2) {
            e = e2;
        }
    }

    public MediaCodec c(jt2$a jt2_a) throws IOException {
        fw3.n(jt2_a.a);
        String str = jt2_a.a.a;
        z15.a("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        z15.b();
        return mediaCodecCreateByCodecName;
    }
}
