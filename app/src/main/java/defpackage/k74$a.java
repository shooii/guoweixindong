package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k74$a {
    public static Drawable a(Resources resources, int i, Resources$Theme resources$Theme) {
        return resources.getDrawable(i, resources$Theme);
    }

    public static Drawable b(Resources resources, int i, int i2, Resources$Theme resources$Theme) {
        return resources.getDrawableForDensity(i, i2, resources$Theme);
    }
}
