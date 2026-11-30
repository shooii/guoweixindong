package com.tencent.liteav.videoproducer.capture;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CaptureSourceInterface$CaptureParams {
    public int b;
    public int c;
    public int d;

    public boolean equals(Object obj) {
        if (!(obj instanceof CaptureSourceInterface$CaptureParams)) {
            return false;
        }
        CaptureSourceInterface$CaptureParams captureSourceInterface$CaptureParams = (CaptureSourceInterface$CaptureParams) obj;
        return this.b == captureSourceInterface$CaptureParams.b && this.c == captureSourceInterface$CaptureParams.c && this.d == captureSourceInterface$CaptureParams.d;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "size: %dx%d, fps: %d", Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.b));
    }
}
