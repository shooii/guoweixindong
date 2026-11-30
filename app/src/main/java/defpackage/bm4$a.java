package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bm4$a {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public bm4$a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
    }

    public static bm4$a a(String str) {
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            String strF = de.f(strArrSplit[i11].trim());
            strF.getClass();
            switch (strF) {
                case "italic":
                    i7 = i11;
                    break;
                case "underline":
                    i8 = i11;
                    break;
                case "strikeout":
                    i9 = i11;
                    break;
                case "primarycolour":
                    i3 = i11;
                    break;
                case "bold":
                    i6 = i11;
                    break;
                case "name":
                    i = i11;
                    break;
                case "fontsize":
                    i5 = i11;
                    break;
                case "borderstyle":
                    i10 = i11;
                    break;
                case "alignment":
                    i2 = i11;
                    break;
                case "outlinecolour":
                    i4 = i11;
                    break;
            }
        }
        if (i != -1) {
            return new bm4$a(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, strArrSplit.length);
        }
        return null;
    }
}
