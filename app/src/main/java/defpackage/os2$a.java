package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class os2$a extends y9 {
    public final /* synthetic */ os2 b;

    public os2$a(os2 os2Var) {
        this.b = os2Var;
    }

    public void b(Drawable drawable) {
        super.b(drawable);
        ColorStateList colorStateList = this.b.o;
        if (colorStateList != null) {
            n31.n(drawable, colorStateList);
        }
    }

    public void c(Drawable drawable) {
        super.c(drawable);
        os2 os2Var = this.b;
        ColorStateList colorStateList = os2Var.o;
        if (colorStateList != null) {
            n31.m(drawable, colorStateList.getColorForState(os2.a(os2Var), this.b.o.getDefaultColor()));
        }
    }
}
