package defpackage;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.a;
import androidx.media3.exoplayer.q;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jy2 extends a implements Handler$Callback {
    public long A;
    public wx2 B;
    public long C;
    public final by2 s;
    public final iy2 t;
    public final Handler u;
    public final ey2 v;
    public final boolean w;
    public ay2 x;
    public boolean y;
    public boolean z;

    public jy2(iy2 iy2Var, Looper looper, by2 by2Var, boolean z) {
        super(5);
        this.t = (iy2) fw3.n(iy2Var);
        this.u = looper == null ? null : f85.y(looper, this);
        this.s = (by2) fw3.n(by2Var);
        this.w = z;
        this.v = new ey2();
        this.C = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.q
    public int a(zr1 zr1Var) {
        if (this.s.a(zr1Var)) {
            return q.t(zr1Var.P == 0 ? 4 : 2);
        }
        return q.t(0);
    }

    @Override // androidx.media3.exoplayer.p
    public boolean d() {
        return this.z;
    }

    @Override // androidx.media3.exoplayer.a
    public void f0() {
        this.B = null;
        this.x = null;
        this.C = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.p
    public void g(long j, long j2) {
        boolean zX0 = true;
        while (zX0) {
            y0();
            zX0 = x0(j);
        }
    }

    @Override // androidx.media3.exoplayer.p, androidx.media3.exoplayer.q
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            w0((wx2) message.obj);
            return true;
        }
        mq5.a();
        return false;
    }

    @Override // androidx.media3.exoplayer.a
    public void i0(long j, boolean z, boolean z2) {
        this.B = null;
        this.y = false;
        this.z = false;
    }

    @Override // androidx.media3.exoplayer.p
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    public void o0(zr1[] zr1VarArr, long j, long j2, cv2$b cv2_b) {
        this.x = this.s.b(zr1VarArr[0]);
        wx2 wx2Var = this.B;
        if (wx2Var != null) {
            this.B = wx2Var.c((wx2Var.b + this.C) - j2);
        }
        this.C = j2;
    }

    public final void t0(wx2 wx2Var, List list) {
        for (int i = 0; i < wx2Var.j(); i++) {
            zr1 zr1VarA = wx2Var.e(i).a();
            if (zr1VarA == null || !this.s.a(zr1VarA)) {
                list.add(wx2Var.e(i));
            } else {
                ay2 ay2VarB = this.s.b(zr1VarA);
                byte[] bArr = (byte[]) fw3.n(wx2Var.e(i).c());
                this.v.f();
                this.v.u(bArr.length);
                ((ByteBuffer) f85.h(this.v.d)).put(bArr);
                this.v.v();
                wx2 wx2VarA = ay2VarB.a(this.v);
                if (wx2VarA != null) {
                    t0(wx2VarA, list);
                }
            }
        }
    }

    public final long u0(long j) {
        fw3.s(j != -9223372036854775807L);
        fw3.s(this.C != -9223372036854775807L);
        return j - this.C;
    }

    public final void v0(wx2 wx2Var) {
        Handler handler = this.u;
        if (handler != null) {
            handler.obtainMessage(1, wx2Var).sendToTarget();
        } else {
            w0(wx2Var);
        }
    }

    public final void w0(wx2 wx2Var) {
        this.t.n(wx2Var);
    }

    public final boolean x0(long j) {
        boolean z;
        wx2 wx2Var = this.B;
        if (wx2Var == null || (!this.w && wx2Var.b > u0(j))) {
            z = false;
        } else {
            v0(this.B);
            this.B = null;
            z = true;
        }
        if (this.y && this.B == null) {
            this.z = true;
        }
        return z;
    }

    public final void y0() {
        if (this.y || this.B != null) {
            return;
        }
        this.v.f();
        bs1 bs1VarW = W();
        int iQ0 = q0(bs1VarW, this.v, 0);
        if (iQ0 != -4) {
            if (iQ0 == -5) {
                this.A = ((zr1) fw3.n(bs1VarW.b)).t;
                return;
            }
            return;
        }
        if (this.v.i()) {
            this.y = true;
            return;
        }
        if (this.v.f >= Y()) {
            ey2 ey2Var = this.v;
            ey2Var.j = this.A;
            ey2Var.v();
            wx2 wx2VarA = ((ay2) f85.h(this.x)).a(this.v);
            if (wx2VarA != null) {
                ArrayList arrayList = new ArrayList(wx2VarA.j());
                t0(wx2VarA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.B = new wx2(u0(this.v.f), arrayList);
            }
        }
    }

    public jy2(iy2 iy2Var, Looper looper, by2 by2Var) {
        this(iy2Var, looper, by2Var, false);
    }

    public jy2(iy2 iy2Var, Looper looper) {
        this(iy2Var, looper, by2.a);
    }
}
