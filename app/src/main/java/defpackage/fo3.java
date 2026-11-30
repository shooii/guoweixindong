package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build$VERSION;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fo3 {
    public final fo3$a a;

    public fo3(int i, Surface surface) {
        if (Build$VERSION.SDK_INT >= 33) {
            this.a = new jo3(i, surface);
        } else {
            this.a = new io3(i, surface);
        }
    }

    public static fo3 i(Object obj) {
        if (obj == null) {
            return null;
        }
        fo3$a fo3_aI = Build$VERSION.SDK_INT >= 33 ? jo3.i((OutputConfiguration) obj) : io3.h((OutputConfiguration) obj);
        if (fo3_aI == null) {
            return null;
        }
        return new fo3(fo3_aI);
    }

    public void a(Surface surface) {
        this.a.b(surface);
    }

    public void b() {
        this.a.e();
    }

    public Surface c() {
        return this.a.getSurface();
    }

    public void d(long j) {
        this.a.c(j);
    }

    public void e(int i) {
        this.a.f(i);
    }

    public boolean equals(Object obj) {
        if (obj instanceof fo3) {
            return this.a.equals(((fo3) obj).a);
        }
        return false;
    }

    public void f(String str) {
        this.a.d(str);
    }

    public void g(long j) {
        this.a.a(j);
    }

    public Object h() {
        return this.a.g();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public fo3(OutputConfiguration outputConfiguration) {
        this.a = jo3.i(outputConfiguration);
    }

    public fo3(fo3$a fo3_a) {
        this.a = fo3_a;
    }
}
