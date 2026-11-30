package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources$Theme;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k74$c {
    public final ColorStateList a;
    public final Configuration b;
    public final int c;

    public k74$c(ColorStateList colorStateList, Configuration configuration, Resources$Theme resources$Theme) {
        this.a = colorStateList;
        this.b = configuration;
        this.c = resources$Theme == null ? 0 : resources$Theme.hashCode();
    }
}
