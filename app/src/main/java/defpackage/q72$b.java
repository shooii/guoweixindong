package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q72$b {
    public final int a;
    public final long b;
    public Bitmap c;

    public q72$b(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public long a() {
        return this.b;
    }

    public Bitmap b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        return this.c != null;
    }

    public void e(Bitmap bitmap) {
        this.c = bitmap;
    }
}
