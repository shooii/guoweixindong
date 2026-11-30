package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cv4 implements lt2 {
    public final MediaCodec a;

    public cv4(MediaCodec mediaCodec) {
        this.a = mediaCodec;
    }

    @Override // defpackage.lt2
    public void a(int i, int i2, ul0 ul0Var, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, ul0Var.a(), j, i3);
    }

    @Override // defpackage.lt2
    public void b(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // defpackage.lt2
    public void c(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // defpackage.lt2
    public void d() {
    }

    @Override // defpackage.lt2
    public void flush() {
    }

    @Override // defpackage.lt2
    public void shutdown() {
    }

    @Override // defpackage.lt2
    public void start() {
    }
}
