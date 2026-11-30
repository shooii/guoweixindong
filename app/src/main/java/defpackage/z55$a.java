package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class z55$a implements u64 {
    public final Bitmap a;

    public z55$a(Bitmap bitmap) {
        this.a = bitmap;
    }

    public Bitmap a() {
        return this.a;
    }

    @Override // defpackage.u64
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }

    @Override // defpackage.u64
    public int m() {
        return b85.g(this.a);
    }

    @Override // defpackage.u64
    public Class o() {
        return Bitmap.class;
    }

    @Override // defpackage.u64
    public void n() {
    }
}
