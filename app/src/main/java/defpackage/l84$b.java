package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l84$b implements v62 {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Matrix c;

    public l84$b(long j, int i, Matrix matrix) {
        this.a = j;
        this.b = i;
        this.c = matrix;
    }

    @Override // defpackage.v62
    public void a(na1$b na1_b) {
        throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
    }

    @Override // defpackage.v62
    public pv4 c() {
        throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
    }

    @Override // defpackage.v62
    public long d() {
        return this.a;
    }
}
