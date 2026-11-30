package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ym4 extends zm4 {
    public ym4(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // defpackage.xm4$a
    public long b(int i, Size size) {
        return this.a.getOutputMinFrameDuration(i, size);
    }

    @Override // defpackage.xm4$a
    public Size[] c(int i) {
        return this.a.getOutputSizes(i);
    }
}
