package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nj2 implements u64, b92 {
    public final Resources a;
    public final u64 b;

    public nj2(Resources resources, u64 u64Var) {
        this.a = (Resources) cw3.d(resources);
        this.b = (u64) cw3.d(u64Var);
    }

    public static u64 c(Resources resources, u64 u64Var) {
        if (u64Var == null) {
            return null;
        }
        return new nj2(resources, u64Var);
    }

    @Override // defpackage.b92
    public void a() {
        u64 u64Var = this.b;
        if (u64Var instanceof b92) {
            ((b92) u64Var).a();
        }
    }

    public BitmapDrawable b() {
        return new BitmapDrawable(this.a, (Bitmap) this.b.get());
    }

    @Override // defpackage.u64
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }

    @Override // defpackage.u64
    public int m() {
        return this.b.m();
    }

    @Override // defpackage.u64
    public void n() {
        this.b.n();
    }

    @Override // defpackage.u64
    public Class o() {
        return BitmapDrawable.class;
    }
}
