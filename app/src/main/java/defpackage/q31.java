package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class q31 implements u64, b92 {
    public final Drawable a;

    public q31(Drawable drawable) {
        this.a = (Drawable) cw3.d(drawable);
    }

    public void a() {
        Drawable drawable = this.a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof lx1) {
            ((lx1) drawable).e().prepareToDraw();
        }
    }

    public final Drawable b() {
        Drawable$ConstantState constantState = this.a.getConstantState();
        return constantState == null ? this.a : constantState.newDrawable();
    }

    @Override // defpackage.u64
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
