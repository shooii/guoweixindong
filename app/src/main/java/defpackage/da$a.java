package defpackage;

import android.graphics.Bitmap$Config;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class da$a implements u64 {
    public final AnimatedImageDrawable a;

    public da$a(AnimatedImageDrawable animatedImageDrawable) {
        this.a = animatedImageDrawable;
    }

    public AnimatedImageDrawable a() {
        return this.a;
    }

    @Override // defpackage.u64
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }

    @Override // defpackage.u64
    public int m() {
        return this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * b85.h(Bitmap$Config.ARGB_8888) * 2;
    }

    @Override // defpackage.u64
    public void n() {
        this.a.stop();
        this.a.clearAnimationCallbacks();
    }

    @Override // defpackage.u64
    public Class o() {
        return Drawable.class;
    }
}
