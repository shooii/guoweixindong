package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class vh0 {
    public static Drawable a(CompoundButton compoundButton) {
        return vh0$b.a(compoundButton);
    }

    public static ColorStateList b(CompoundButton compoundButton) {
        return vh0$a.a(compoundButton);
    }

    public static PorterDuff$Mode c(CompoundButton compoundButton) {
        return vh0$a.b(compoundButton);
    }

    public static void d(CompoundButton compoundButton, ColorStateList colorStateList) {
        vh0$a.c(compoundButton, colorStateList);
    }

    public static void e(CompoundButton compoundButton, PorterDuff$Mode porterDuff$Mode) {
        vh0$a.d(compoundButton, porterDuff$Mode);
    }
}
