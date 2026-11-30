package defpackage;

import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ck extends gy3$b {
    public final hy3 a;
    public final c b;

    public ck(hy3 hy3Var, c cVar) {
        if (hy3Var == null) {
            lj5.a("Null processingRequest");
            throw null;
        }
        this.a = hy3Var;
        if (cVar != null) {
            this.b = cVar;
        } else {
            lj5.a("Null imageProxy");
            throw null;
        }
    }

    @Override // defpackage.gy3$b
    public c a() {
        return this.b;
    }

    @Override // defpackage.gy3$b
    public hy3 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gy3$b) {
            gy3$b gy3_b = (gy3$b) obj;
            if (this.a.equals(gy3_b.b()) && this.b.equals(gy3_b.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.a + ", imageProxy=" + this.b + "}";
    }
}
