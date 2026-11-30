package defpackage;

import android.graphics.ImageDecoder;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class da$c implements a74 {
    public final da a;

    public da$c(da daVar) {
        this.a = daVar;
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((InputStream) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((InputStream) obj, i, i2, jn3Var);
    }

    public u64 c(InputStream inputStream, int i, int i2, jn3 jn3Var) {
        return this.a.b(ImageDecoder.createSource(wu.b(inputStream)), i, i2, jn3Var);
    }

    public boolean d(InputStream inputStream, jn3 jn3Var) {
        return this.a.c(inputStream);
    }
}
