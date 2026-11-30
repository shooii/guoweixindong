package defpackage;

import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kk extends ns4$d {
    public final int a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Range i;
    public final boolean j;

    public kk(int i, boolean z, int i2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Range range, boolean z7) {
        this.a = i;
        this.b = z;
        this.c = i2;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = z6;
        if (range == null) {
            lj5.a("Null getTargetFpsRange");
            throw null;
        }
        this.i = range;
        this.j = z7;
    }

    @Override // defpackage.ns4$d
    public int a() {
        return this.a;
    }

    @Override // defpackage.ns4$d
    public int b() {
        return this.c;
    }

    @Override // defpackage.ns4$d
    public Range c() {
        return this.i;
    }

    @Override // defpackage.ns4$d
    public boolean d() {
        return this.b;
    }

    @Override // defpackage.ns4$d
    public boolean e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ns4$d) {
            ns4$d ns4_d = (ns4$d) obj;
            if (this.a == ns4_d.a() && this.b == ns4_d.d() && this.c == ns4_d.b() && this.d == ns4_d.g() && this.e == ns4_d.i() && this.f == ns4_d.f() && this.g == ns4_d.e() && this.h == ns4_d.k() && this.i.equals(ns4_d.c()) && this.j == ns4_d.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ns4$d
    public boolean f() {
        return this.f;
    }

    @Override // defpackage.ns4$d
    public boolean g() {
        return this.d;
    }

    @Override // defpackage.ns4$d
    public boolean h() {
        return this.j;
    }

    public int hashCode() {
        return ((((((((((((((((((this.a ^ 1000003) * 1000003) ^ (this.b ? 1231 : 1237)) * 1000003) ^ this.c) * 1000003) ^ (this.d ? 1231 : 1237)) * 1000003) ^ (this.e ? 1231 : 1237)) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ (this.g ? 1231 : 1237)) * 1000003) ^ (this.h ? 1231 : 1237)) * 1000003) ^ this.i.hashCode()) * 1000003) ^ (this.j ? 1231 : 1237);
    }

    @Override // defpackage.ns4$d
    public boolean i() {
        return this.e;
    }

    @Override // defpackage.ns4$d
    public boolean k() {
        return this.h;
    }

    public String toString() {
        return "FeatureSettings{getCameraMode=" + this.a + ", hasVideoCapture=" + this.b + ", getRequiredMaxBitDepth=" + this.c + ", isPreviewStabilizationOn=" + this.d + ", isUltraHdrOn=" + this.e + ", isHighSpeedOn=" + this.f + ", isFeatureComboInvocation=" + this.g + ", requiresFeatureComboQuery=" + this.h + ", getTargetFpsRange=" + this.i + ", isStrictFpsRequired=" + this.j + "}";
    }
}
