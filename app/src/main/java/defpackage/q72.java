package defpackage;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.a;
import androidx.media3.exoplayer.g;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.q;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q72 extends a {
    public int A;
    public int B;
    public zr1 C;
    public q62 D;
    public ip0 E;
    public ImageOutput F;
    public Bitmap G;
    public boolean H;
    public q72$b I;
    public q72$b J;
    public int K;
    public boolean L;
    public final q62$a s;
    public final ip0 t;
    public final ArrayDeque u;
    public boolean v;
    public boolean w;
    public q72$a x;
    public long y;
    public long z;

    public q72(q62$a q62_a, ImageOutput imageOutput) {
        super(4);
        this.s = q62_a;
        this.F = x0(imageOutput);
        this.t = ip0.x();
        this.x = q72$a.c;
        this.u = new ArrayDeque();
        this.z = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.A = 0;
        this.B = 1;
    }

    private void D0(long j) {
        this.y = j;
        while (!this.u.isEmpty() && j >= ((q72$a) this.u.peek()).a) {
            this.x = (q72$a) this.u.removeFirst();
        }
    }

    public static ImageOutput x0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.a : imageOutput;
    }

    public final void A0(long j, ip0 ip0Var) {
        boolean z = true;
        if (ip0Var.i()) {
            this.H = true;
            return;
        }
        q72$b q72_b = new q72$b(this.K, ip0Var.f);
        this.J = q72_b;
        this.K++;
        if (!this.H) {
            long jA = q72_b.a();
            boolean z2 = jA - 30000 <= j && j <= 30000 + jA;
            q72$b q72_b2 = this.I;
            boolean z3 = q72_b2 != null && q72_b2.a() <= j && j < jA;
            boolean zY0 = y0((q72$b) fw3.n(this.J));
            if (!z2 && !z3 && !zY0) {
                z = false;
            }
            this.H = z;
            if (z3 && !z2) {
                return;
            }
        }
        this.I = this.J;
        this.J = null;
    }

    public final boolean B0() throws g {
        if (!C0()) {
            return false;
        }
        if (!this.L) {
            return true;
        }
        if (!t0((zr1) fw3.n(this.C))) {
            throw S(new r62("Provided decoder factory can't create decoder for format."), this.C, wt3.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        }
        q62 q62Var = this.D;
        if (q62Var != null) {
            q62Var.release();
        }
        this.D = this.s.b();
        this.L = false;
        return true;
    }

    public boolean C0() {
        return true;
    }

    public boolean E0(long j, long j2, Bitmap bitmap, long j3) {
        long j4 = j3 - j;
        if (!H0() && j4 >= 30000) {
            return false;
        }
        this.F.onImageAvailable(j3 - this.x.b, bitmap);
        return true;
    }

    public final void F0() {
        this.E = null;
        this.A = 0;
        this.z = -9223372036854775807L;
        q62 q62Var = this.D;
        if (q62Var != null) {
            q62Var.release();
            this.D = null;
        }
    }

    public final void G0(ImageOutput imageOutput) {
        this.F = x0(imageOutput);
    }

    public final boolean H0() {
        boolean z = getState() == 2;
        int i = this.B;
        if (i == 0) {
            return z;
        }
        if (i == 1) {
            return true;
        }
        if (i == 3) {
            return false;
        }
        mq5.a();
        return false;
    }

    @Override // androidx.media3.exoplayer.q
    public int a(zr1 zr1Var) {
        return this.s.a(zr1Var);
    }

    @Override // androidx.media3.exoplayer.p
    public boolean d() {
        return this.w;
    }

    @Override // androidx.media3.exoplayer.a
    public void f0() {
        this.C = null;
        this.x = q72$a.c;
        this.u.clear();
        F0();
        this.F.a();
    }

    @Override // androidx.media3.exoplayer.p
    public void g(long j, long j2) throws g {
        if (this.w) {
            return;
        }
        if (this.C == null) {
            bs1 bs1VarW = W();
            this.t.f();
            int iQ0 = q0(bs1VarW, this.t, 2);
            if (iQ0 != -5) {
                if (iQ0 == -4) {
                    fw3.s(this.t.i());
                    this.v = true;
                    this.w = true;
                    return;
                }
                return;
            }
            this.C = (zr1) fw3.n(bs1VarW.b);
            this.L = true;
        }
        if (this.D != null || B0()) {
            try {
                z15.a("drainAndFeedDecoder");
                while (v0(j, j2)) {
                }
                while (w0(j)) {
                }
                z15.b();
            } catch (r62 e) {
                throw S(e, null, wt3.ERROR_CODE_DECODING_FAILED);
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    public void g0(boolean z, boolean z2) {
        this.B = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.p, androidx.media3.exoplayer.q
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.a
    public void i0(long j, boolean z, boolean z2) {
        z0(1);
        this.w = false;
        this.v = false;
        this.G = null;
        this.I = null;
        this.J = null;
        this.H = false;
        this.E = null;
        q62 q62Var = this.D;
        if (q62Var != null) {
            q62Var.flush();
        }
        this.u.clear();
    }

    @Override // androidx.media3.exoplayer.p
    public boolean isReady() {
        int i = this.B;
        if (i != 3) {
            return i == 0 && this.H;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    public void j0() {
        F0();
    }

    @Override // androidx.media3.exoplayer.a
    public void l0() {
        F0();
        z0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L15;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0(zr1[] zr1VarArr, long j, long j2, cv2$b cv2_b) {
        super.o0(zr1VarArr, j, j2, cv2_b);
        if (this.x.b != -9223372036854775807L) {
            if (this.u.isEmpty()) {
                long j3 = this.z;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.y;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            this.u.add(new q72$a(this.z, j2));
            return;
        }
        this.x = new q72$a(-9223372036854775807L, j2);
    }

    public final boolean t0(zr1 zr1Var) {
        int iA = this.s.a(zr1Var);
        return iA == q.t(4) || iA == q.t(3);
    }

    public final Bitmap u0(int i) {
        fw3.n(this.G);
        int width = this.G.getWidth() / ((zr1) fw3.n(this.C)).N;
        int height = this.G.getHeight() / ((zr1) fw3.n(this.C)).O;
        int i2 = this.C.N;
        return Bitmap.createBitmap(this.G, (i % i2) * width, (i / i2) * height, width, height);
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.o$b
    public void v(int i, Object obj) {
        if (i != 15) {
            super.v(i, obj);
        } else {
            G0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    public final boolean v0(long j, long j2) throws g {
        if (this.G != null && this.I == null) {
            return false;
        }
        if (this.B == 0 && getState() != 2) {
            return false;
        }
        if (this.G == null) {
            fw3.n(this.D);
            x62 x62VarA = this.D.a();
            if (x62VarA == null) {
                return false;
            }
            if (((x62) fw3.n(x62VarA)).i()) {
                if (this.A == 3) {
                    F0();
                    fw3.n(this.C);
                    B0();
                } else {
                    ((x62) fw3.n(x62VarA)).t();
                    if (this.u.isEmpty()) {
                        this.w = true;
                    }
                }
                return false;
            }
            fw3.o(x62VarA.e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.G = x62VarA.e;
            ((x62) fw3.n(x62VarA)).t();
        }
        if (!this.H || this.G == null || this.I == null) {
            return false;
        }
        fw3.n(this.C);
        zr1 zr1Var = this.C;
        int i = zr1Var.N;
        boolean z = ((i == 1 && zr1Var.O == 1) || i == -1 || zr1Var.O == -1) ? false : true;
        if (!this.I.d()) {
            q72$b q72_b = this.I;
            q72_b.e(z ? u0(q72_b.c()) : (Bitmap) fw3.n(this.G));
        }
        if (!E0(j, j2, (Bitmap) fw3.n(this.I.b()), this.I.a())) {
            return false;
        }
        D0(((q72$b) fw3.n(this.I)).a());
        this.B = 3;
        if (!z || ((q72$b) fw3.n(this.I)).c() == (((zr1) fw3.n(this.C)).O * ((zr1) fw3.n(this.C)).N) - 1) {
            this.G = null;
        }
        this.I = this.J;
        this.J = null;
        return true;
    }

    public final boolean w0(long j) {
        if (this.H && this.I != null) {
            return false;
        }
        bs1 bs1VarW = W();
        q62 q62Var = this.D;
        if (q62Var == null || this.A == 3 || this.v) {
            return false;
        }
        ip0 ip0Var = this.E;
        if (ip0Var == null) {
            ip0Var = (ip0) q62Var.e();
            this.E = ip0Var;
            if (ip0Var == null) {
                return false;
            }
        }
        if (this.A == 2) {
            fw3.n(ip0Var);
            this.E.n(4);
            ((q62) fw3.n(this.D)).f(this.E);
            this.E = null;
            this.A = 3;
            return false;
        }
        int iQ0 = q0(bs1VarW, ip0Var, 0);
        if (iQ0 == -5) {
            this.C = (zr1) fw3.n(bs1VarW.b);
            this.L = true;
            this.A = 2;
            return true;
        }
        if (iQ0 != -4) {
            if (iQ0 == -3) {
                return false;
            }
            mq5.a();
            return false;
        }
        this.E.v();
        ByteBuffer byteBuffer = this.E.d;
        boolean z = (byteBuffer != null && byteBuffer.remaining() > 0) || ((ip0) fw3.n(this.E)).i();
        if (z) {
            ((ip0) fw3.n(this.E)).b = this.C;
            ((q62) fw3.n(this.D)).f((ip0) fw3.n(this.E));
            this.K = 0;
        }
        A0(j, (ip0) fw3.n(this.E));
        if (((ip0) fw3.n(this.E)).i()) {
            this.v = true;
            this.E = null;
            return false;
        }
        this.z = Math.max(this.z, ((ip0) fw3.n(this.E)).f);
        if (z) {
            this.E = null;
        } else {
            ((ip0) fw3.n(this.E)).f();
        }
        return !this.H;
    }

    public final boolean y0(q72$b q72_b) {
        return ((zr1) fw3.n(this.C)).N == -1 || this.C.O == -1 || q72_b.c() == (((zr1) fw3.n(this.C)).O * this.C.N) - 1;
    }

    public final void z0(int i) {
        this.B = Math.min(this.B, i);
    }
}
