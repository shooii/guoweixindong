package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lk extends ct4$a {
    public final Size a;
    public final Rect b;
    public final b50 c;
    public final int d;
    public final boolean e;

    public lk(Size size, Rect rect, b50 b50Var, int i, boolean z) {
        if (size == null) {
            lj5.a("Null inputSize");
            throw null;
        }
        this.a = size;
        if (rect == null) {
            lj5.a("Null inputCropRect");
            throw null;
        }
        this.b = rect;
        this.c = b50Var;
        this.d = i;
        this.e = z;
    }

    @Override // defpackage.ct4$a
    public b50 a() {
        return this.c;
    }

    @Override // defpackage.ct4$a
    public Rect b() {
        return this.b;
    }

    @Override // defpackage.ct4$a
    public Size c() {
        return this.a;
    }

    @Override // defpackage.ct4$a
    public boolean d() {
        return this.e;
    }

    @Override // defpackage.ct4$a
    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        b50 b50Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ct4$a) {
            ct4$a ct4_a = (ct4$a) obj;
            if (this.a.equals(ct4_a.c()) && this.b.equals(ct4_a.b()) && ((b50Var = this.c) != null ? b50Var.equals(ct4_a.a()) : ct4_a.a() == null) && this.d == ct4_a.e() && this.e == ct4_a.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        b50 b50Var = this.c;
        return (this.e ? 1231 : 1237) ^ ((((iHashCode ^ (b50Var == null ? 0 : b50Var.hashCode())) * 1000003) ^ this.d) * 1000003);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.a + ", inputCropRect=" + this.b + ", cameraInternal=" + this.c + ", rotationDegrees=" + this.d + ", mirroring=" + this.e + "}";
    }
}
