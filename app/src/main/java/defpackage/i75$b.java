package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i75$b {
    public final mf4 a;
    public final j75 b;
    public final nn4 c;
    public final List d;
    public boolean e = false;
    public boolean f = false;

    public i75$b(mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        this.a = mf4Var;
        this.b = j75Var;
        this.c = nn4Var;
        this.d = list;
    }

    public boolean a() {
        return this.f;
    }

    public boolean b() {
        return this.e;
    }

    public List c() {
        return this.d;
    }

    public mf4 d() {
        return this.a;
    }

    public nn4 e() {
        return this.c;
    }

    public j75 f() {
        return this.b;
    }

    public void g(boolean z) {
        this.f = z;
    }

    public void h(boolean z) {
        this.e = z;
    }

    public String toString() {
        return "UseCaseAttachInfo{mSessionConfig=" + this.a + ", mUseCaseConfig=" + this.b + ", mStreamSpec=" + this.c + ", mCaptureTypes=" + this.d + ", mAttached=" + this.e + ", mActive=" + this.f + '}';
    }
}
