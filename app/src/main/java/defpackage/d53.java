package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d53 extends q31 {
    public d53(Drawable drawable) {
        super(drawable);
    }

    public static u64 c(Drawable drawable) {
        if (drawable != null) {
            return new d53(drawable);
        }
        return null;
    }

    @Override // defpackage.u64
    public int m() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }

    @Override // defpackage.u64
    public Class o() {
        return this.a.getClass();
    }

    @Override // defpackage.u64
    public void n() {
    }
}
