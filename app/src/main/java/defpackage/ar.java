package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$Source;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ar implements a74 {
    public final dr a = new er();

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((ImageDecoder$Source) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((ImageDecoder$Source) obj, i, i2, jn3Var);
    }

    public u64 c(ImageDecoder$Source imageDecoder$Source, int i, int i2, jn3 jn3Var) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(imageDecoder$Source, new au0(i, i2, jn3Var));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new fr(bitmapDecodeBitmap, this.a);
    }

    public boolean d(ImageDecoder$Source imageDecoder$Source, jn3 jn3Var) {
        return true;
    }
}
