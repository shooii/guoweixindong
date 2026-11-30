package androidx.media3.exoplayer;

import androidx.media3.exoplayer.image.ImageOutput;
import defpackage.cv2;
import defpackage.f85;
import defpackage.fu3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ExoPlayer extends fu3 {
    public static final int a;

    static {
        a = f85.I0() ? 30000 : 10000;
    }

    boolean isScrubbingModeEnabled();

    void l(cv2 cv2Var);

    void release();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z);
}
