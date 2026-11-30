package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.util.h;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CameraCaptureParams extends CaptureSourceInterface$CaptureParams {
    public Boolean a = null;

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface$CaptureParams
    public boolean equals(Object obj) {
        if (!(obj instanceof CameraCaptureParams)) {
            return false;
        }
        CameraCaptureParams cameraCaptureParams = (CameraCaptureParams) obj;
        return super.equals(cameraCaptureParams) && h.a(this.a, cameraCaptureParams.a);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface$CaptureParams
    public String toString() {
        return String.format(Locale.ENGLISH, "%s, frontCamera: %b", super.toString(), this.a);
    }
}
