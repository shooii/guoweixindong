package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class gr implements u25 {
    @Override // defpackage.u25
    public final u64 a(Context context, u64 u64Var, int i, int i2) {
        if (!b85.t(i, i2)) {
            qh0.a("Cannot apply transformation on width: ", i, " or height: ", i2, " less than or equal to zero and not Target.SIZE_ORIGINAL");
            return null;
        }
        dr drVarF = a.c(context).f();
        Bitmap bitmap = (Bitmap) u64Var.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(drVarF, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? u64Var : fr.c(bitmapC, drVarF);
    }

    public abstract Bitmap c(dr drVar, Bitmap bitmap, int i, int i2);
}
