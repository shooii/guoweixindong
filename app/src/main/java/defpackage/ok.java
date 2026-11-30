package defpackage;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ok extends wt4$g {
    public final int a;
    public final Surface b;

    public ok(int i, Surface surface) {
        this.a = i;
        if (surface != null) {
            this.b = surface;
        } else {
            lj5.a("Null surface");
            throw null;
        }
    }

    @Override // defpackage.wt4$g
    public int a() {
        return this.a;
    }

    @Override // defpackage.wt4$g
    public Surface b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wt4$g) {
            wt4$g wt4_g = (wt4$g) obj;
            if (this.a == wt4_g.a() && this.b.equals(wt4_g.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Result{resultCode=" + this.a + ", surface=" + this.b + "}";
    }
}
