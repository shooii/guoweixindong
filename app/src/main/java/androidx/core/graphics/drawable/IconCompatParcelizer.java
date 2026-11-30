package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import defpackage.c95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(c95 c95Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = c95Var.p(iconCompat.a, 1);
        iconCompat.c = c95Var.j(iconCompat.c, 2);
        iconCompat.d = c95Var.r(iconCompat.d, 3);
        iconCompat.e = c95Var.p(iconCompat.e, 4);
        iconCompat.f = c95Var.p(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) c95Var.r(iconCompat.g, 6);
        iconCompat.i = c95Var.t(iconCompat.i, 7);
        iconCompat.j = c95Var.t(iconCompat.j, 8);
        iconCompat.h();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, c95 c95Var) {
        c95Var.x(true, true);
        iconCompat.i(c95Var.f());
        int i = iconCompat.a;
        if (-1 != i) {
            c95Var.F(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            c95Var.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            c95Var.H(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            c95Var.F(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            c95Var.F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            c95Var.H(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            c95Var.J(str, 7);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            c95Var.J(str2, 8);
        }
    }
}
