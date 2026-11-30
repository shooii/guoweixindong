package defpackage;

import android.util.DisplayMetrics;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tw2$b implements tw2$c {
    public final DisplayMetrics a;

    public tw2$b(DisplayMetrics displayMetrics) {
        this.a = displayMetrics;
    }

    @Override // defpackage.tw2$c
    public int a() {
        return this.a.heightPixels;
    }

    @Override // defpackage.tw2$c
    public int b() {
        return this.a.widthPixels;
    }
}
