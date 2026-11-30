package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory$Options;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bh2 implements wm3 {
    public ap3 a(ap3 ap3Var) throws m62 {
        Rect rectB = ap3Var.b();
        Bitmap bitmapB = b((byte[]) ap3Var.c(), rectB);
        la1 la1VarD = ap3Var.d();
        Objects.requireNonNull(la1VarD);
        return ap3.i(bitmapB, la1VarD, new Rect(0, 0, bitmapB.getWidth(), bitmapB.getHeight()), ap3Var.f(), t25.t(ap3Var.g(), rectB), ap3Var.a());
    }

    @Override // defpackage.wm3
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((ap3) obj);
    }

    public final Bitmap b(byte[] bArr, Rect rect) throws m62 {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory$Options());
        } catch (IOException e) {
            throw new m62(1, "Failed to decode JPEG.", e);
        }
    }
}
