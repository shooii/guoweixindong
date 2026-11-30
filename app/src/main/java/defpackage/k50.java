package defpackage;

import androidx.media3.exoplayer.a;
import androidx.media3.exoplayer.q;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k50 extends a {
    public final ip0 s;
    public final op3 t;
    public j50 u;
    public long v;

    public k50() {
        super(6);
        this.s = new ip0(1);
        this.t = new op3();
    }

    @Override // androidx.media3.exoplayer.q
    public int a(zr1 zr1Var) {
        return "application/x-camera-motion".equals(zr1Var.o) ? q.t(4) : q.t(0);
    }

    @Override // androidx.media3.exoplayer.p
    public boolean d() {
        return j();
    }

    @Override // androidx.media3.exoplayer.a
    public void f0() {
        u0();
    }

    @Override // androidx.media3.exoplayer.p
    public void g(long j, long j2) {
        while (!j() && this.v < 100000 + j) {
            this.s.f();
            if (q0(W(), this.s, 0) != -4 || this.s.i()) {
                return;
            }
            long j3 = this.s.f;
            this.v = j3;
            boolean z = j3 < Y();
            if (this.u != null && !z) {
                this.s.v();
                float[] fArrT0 = t0((ByteBuffer) f85.h(this.s.d));
                if (fArrT0 != null) {
                    ((j50) f85.h(this.u)).a(this.v - c0(), fArrT0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.p, androidx.media3.exoplayer.q
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.a
    public void i0(long j, boolean z, boolean z2) {
        this.v = Long.MIN_VALUE;
        u0();
    }

    @Override // androidx.media3.exoplayer.p
    public boolean isReady() {
        return true;
    }

    public final float[] t0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.t.d0(byteBuffer.array(), byteBuffer.limit());
        this.t.f0(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.t.D());
        }
        return fArr;
    }

    public final void u0() {
        j50 j50Var = this.u;
        if (j50Var != null) {
            j50Var.b();
        }
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.o$b
    public void v(int i, Object obj) {
        if (i == 8) {
            this.u = (j50) obj;
        } else {
            super.v(i, obj);
        }
    }
}
