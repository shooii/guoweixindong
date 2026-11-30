package defpackage;

import android.view.animation.AnimationUtils;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ri$a {
    public int a;
    public int b;
    public float c;
    public float d;
    public float j;
    public int k;
    public long e = Long.MIN_VALUE;
    public long i = -1;
    public long f = 0;
    public int g = 0;
    public int h = 0;

    public void a() {
        if (this.f == 0) {
            tl5.a("Cannot compute scroll delta before calling start()");
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float fG = g(e(jCurrentAnimationTimeMillis));
        long j = jCurrentAnimationTimeMillis - this.f;
        this.f = jCurrentAnimationTimeMillis;
        float f = j * fG;
        this.g = (int) (this.c * f);
        this.h = (int) (f * this.d);
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.h;
    }

    public int d() {
        float f = this.c;
        return (int) (f / Math.abs(f));
    }

    public final float e(long j) {
        long j2 = this.e;
        if (j < j2) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        long j3 = this.i;
        if (j3 < 0 || j < j3) {
            return ri.e((j - j2) / this.a, BitmapDescriptorFactory.HUE_RED, 1.0f) * 0.5f;
        }
        float f = this.j;
        return (1.0f - f) + (f * ri.e((j - j3) / this.k, BitmapDescriptorFactory.HUE_RED, 1.0f));
    }

    public int f() {
        float f = this.d;
        return (int) (f / Math.abs(f));
    }

    public final float g(float f) {
        return ((-4.0f) * f * f) + (f * 4.0f);
    }

    public boolean h() {
        return this.i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.i + ((long) this.k);
    }

    public void i() {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.k = ri.f((int) (jCurrentAnimationTimeMillis - this.e), 0, this.b);
        this.j = e(jCurrentAnimationTimeMillis);
        this.i = jCurrentAnimationTimeMillis;
    }

    public void j(int i) {
        this.b = i;
    }

    public void k(int i) {
        this.a = i;
    }

    public void l(float f, float f2) {
        this.c = f;
        this.d = f2;
    }

    public void m() {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.e = jCurrentAnimationTimeMillis;
        this.i = -1L;
        this.f = jCurrentAnimationTimeMillis;
        this.j = 0.5f;
        this.g = 0;
        this.h = 0;
    }
}
