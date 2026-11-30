package defpackage;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xj extends eo3 {
    public final UUID a;
    public final int b;
    public final int c;
    public final Rect d;
    public final Size e;
    public final int f;
    public final boolean g;
    public final boolean h;

    public xj(UUID uuid, int i, int i2, Rect rect, Size size, int i3, boolean z, boolean z2) {
        if (uuid == null) {
            lj5.a("Null getUuid");
            throw null;
        }
        this.a = uuid;
        this.b = i;
        this.c = i2;
        if (rect == null) {
            lj5.a("Null getCropRect");
            throw null;
        }
        this.d = rect;
        if (size == null) {
            lj5.a("Null getSize");
            throw null;
        }
        this.e = size;
        this.f = i3;
        this.g = z;
        this.h = z2;
    }

    @Override // defpackage.eo3
    public Rect a() {
        return this.d;
    }

    @Override // defpackage.eo3
    public int b() {
        return this.c;
    }

    @Override // defpackage.eo3
    public int c() {
        return this.f;
    }

    @Override // defpackage.eo3
    public Size d() {
        return this.e;
    }

    @Override // defpackage.eo3
    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eo3) {
            eo3 eo3Var = (eo3) obj;
            if (this.a.equals(eo3Var.f()) && this.b == eo3Var.e() && this.c == eo3Var.b() && this.d.equals(eo3Var.a()) && this.e.equals(eo3Var.d()) && this.f == eo3Var.c() && this.g == eo3Var.g() && this.h == eo3Var.j()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.eo3
    public UUID f() {
        return this.a;
    }

    @Override // defpackage.eo3
    public boolean g() {
        return this.g;
    }

    public int hashCode() {
        return ((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ (this.g ? 1231 : 1237)) * 1000003) ^ (this.h ? 1231 : 1237);
    }

    @Override // defpackage.eo3
    public boolean j() {
        return this.h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.a + ", getTargets=" + this.b + ", getFormat=" + this.c + ", getCropRect=" + this.d + ", getSize=" + this.e + ", getRotationDegrees=" + this.f + ", isMirroring=" + this.g + ", shouldRespectInputCropRect=" + this.h + "}";
    }
}
