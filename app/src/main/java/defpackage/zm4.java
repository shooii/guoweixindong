package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zm4 implements xm4$a {
    public final StreamConfigurationMap a;

    public zm4(StreamConfigurationMap streamConfigurationMap) {
        this.a = streamConfigurationMap;
    }

    @Override // defpackage.xm4$a
    public StreamConfigurationMap a() {
        return this.a;
    }

    @Override // defpackage.xm4$a
    public int[] d() {
        try {
            return this.a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e) {
            wn2.m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e);
            return null;
        }
    }

    @Override // defpackage.xm4$a
    public Size[] e() {
        return this.a.getHighSpeedVideoSizes();
    }

    @Override // defpackage.xm4$a
    public Range[] f(Size size) {
        return this.a.getHighSpeedVideoFpsRangesFor(size);
    }

    @Override // defpackage.xm4$a
    public Size[] g(int i) {
        return zm4$a.a(this.a, i);
    }
}
