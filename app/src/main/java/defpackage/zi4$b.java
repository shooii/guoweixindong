package defpackage;

import android.graphics.Bitmap$Config;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zi4$b implements ov3 {
    public final zi4$c a;
    public int b;
    public Bitmap$Config c;

    public zi4$b(zi4$c zi4_c) {
        this.a = zi4_c;
    }

    @Override // defpackage.ov3
    public void a() {
        this.a.c(this);
    }

    public void b(int i, Bitmap$Config bitmap$Config) {
        this.b = i;
        this.c = bitmap$Config;
    }

    public boolean equals(Object obj) {
        if (obj instanceof zi4$b) {
            zi4$b zi4_b = (zi4$b) obj;
            if (this.b == zi4_b.b && b85.c(this.c, zi4_b.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.b * 31;
        Bitmap$Config bitmap$Config = this.c;
        return i + (bitmap$Config != null ? bitmap$Config.hashCode() : 0);
    }

    public String toString() {
        return zi4.h(this.b, this.c);
    }
}
