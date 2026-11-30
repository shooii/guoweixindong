package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zj4 implements ng {
    public final boolean b;
    public int c;
    public float d;
    public float e;
    public ng$a f;
    public ng$a g;
    public ng$a h;
    public ng$a i;
    public boolean j;
    public yj4 k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public zj4(boolean z) {
        this.d = 1.0f;
        this.e = 1.0f;
        ng$a ng_a = ng$a.e;
        this.f = ng_a;
        this.g = ng_a;
        this.h = ng_a;
        this.i = ng_a;
        ByteBuffer byteBuffer = ng.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    public final boolean a() {
        return Math.abs(this.d - 1.0f) < 1.0E-4f && Math.abs(this.e - 1.0f) < 1.0E-4f && this.g.a == this.f.a;
    }

    public long b(long j) {
        if (this.o < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return (long) (((double) this.d) * j);
        }
        long jQ = this.n - ((long) ((yj4) fw3.n(this.k)).q());
        int i = this.i.a;
        int i2 = this.h.a;
        long j2 = this.o;
        return i == i2 ? f85.Y0(j, jQ, j2) : f85.Y0(j, jQ * ((long) i), j2 * ((long) i2));
    }

    public long c(long j) {
        if (this.o < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return (long) (j / ((double) this.d));
        }
        long jQ = this.n - ((long) ((yj4) fw3.n(this.k)).q());
        int i = this.i.a;
        int i2 = this.h.a;
        long j2 = this.o;
        return i == i2 ? f85.Y0(j, j2, jQ) : f85.Y0(j, j2 * ((long) i2), jQ * ((long) i));
    }

    @Override // defpackage.ng
    public boolean d() {
        if (!this.p) {
            return false;
        }
        yj4 yj4Var = this.k;
        return yj4Var == null || yj4Var.p() == 0;
    }

    @Override // defpackage.ng
    public ByteBuffer e() {
        int iP;
        yj4 yj4Var = this.k;
        if (yj4Var != null && (iP = yj4Var.p()) > 0) {
            if (this.l.capacity() < iP) {
                this.l = ByteBuffer.allocateDirect(iP).order(ByteOrder.nativeOrder());
            } else {
                this.l.clear();
            }
            yj4Var.o(this.l);
            this.l.flip();
            this.o += (long) iP;
            this.m = this.l;
        }
        ByteBuffer byteBuffer = this.m;
        this.m = ng.a;
        return byteBuffer;
    }

    @Override // defpackage.ng
    public void f(ng$b ng_b) {
        if (isActive()) {
            ng$a ng_a = this.f;
            this.h = ng_a;
            ng$a ng_a2 = this.g;
            this.i = ng_a2;
            if (this.j) {
                this.k = new yj4(ng_a.a, ng_a.b, this.d, this.e, ng_a2.a, ng_a.c == 4);
            } else {
                yj4 yj4Var = this.k;
                if (yj4Var != null) {
                    yj4Var.n();
                }
            }
        }
        this.m = ng.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.ng
    public void g(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            yj4 yj4Var = (yj4) fw3.n(this.k);
            this.n += (long) byteBuffer.remaining();
            yj4Var.v(byteBuffer);
        }
    }

    @Override // defpackage.ng
    public ng$a h(ng$a ng_a) throws ng$c {
        int i = ng_a.c;
        if (i != 2 && i != 4) {
            throw new ng$c(ng_a);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = ng_a.a;
        }
        this.f = ng_a;
        ng$a ng_a2 = new ng$a(i2, ng_a.b, ng_a.c);
        this.g = ng_a2;
        this.j = true;
        return ng_a2;
    }

    @Override // defpackage.ng
    public void i() {
        yj4 yj4Var = this.k;
        if (yj4Var != null) {
            yj4Var.u();
        }
        this.p = true;
    }

    @Override // defpackage.ng
    public boolean isActive() {
        if (this.g.a != -1) {
            return this.b || !a();
        }
        return false;
    }

    @Override // defpackage.ng
    public long j(long j) {
        return c(j);
    }

    public void k(float f) {
        fw3.d(f > BitmapDescriptorFactory.HUE_RED);
        if (this.e != f) {
            this.e = f;
            this.j = true;
        }
    }

    public void l(float f) {
        fw3.d(f > BitmapDescriptorFactory.HUE_RED);
        if (this.d != f) {
            this.d = f;
            this.j = true;
        }
    }

    @Override // defpackage.ng
    public void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        ng$a ng_a = ng$a.e;
        this.f = ng_a;
        this.g = ng_a;
        this.h = ng_a;
        this.i = ng_a;
        ByteBuffer byteBuffer = ng.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.j = false;
        this.k = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    public zj4() {
        this(false);
    }
}
