package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fr implements u64, b92 {
    public final Bitmap a;
    public final dr b;

    public fr(Bitmap bitmap, dr drVar) {
        this.a = (Bitmap) cw3.e(bitmap, "Bitmap must not be null");
        this.b = (dr) cw3.e(drVar, "BitmapPool must not be null");
    }

    public static fr c(Bitmap bitmap, dr drVar) {
        if (bitmap == null) {
            return null;
        }
        return new fr(bitmap, drVar);
    }

    @Override // defpackage.b92
    public void a() {
        this.a.prepareToDraw();
    }

    public Bitmap b() {
        return this.a;
    }

    @Override // defpackage.u64
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }

    @Override // defpackage.u64
    public int m() {
        return b85.g(this.a);
    }

    @Override // defpackage.u64
    public void n() {
        this.b.c(this.a);
    }

    @Override // defpackage.u64
    public Class o() {
        return Bitmap.class;
    }
}
