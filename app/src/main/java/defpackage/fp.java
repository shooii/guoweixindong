package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fp extends ip0 {
    public long j;
    public int k;
    public int l;

    public fp() {
        super(2);
        this.l = 32;
    }

    public final boolean A(ip0 ip0Var) {
        ByteBuffer byteBuffer;
        if (!E()) {
            return true;
        }
        if (this.k >= this.l) {
            return false;
        }
        ByteBuffer byteBuffer2 = ip0Var.d;
        return byteBuffer2 == null || (byteBuffer = this.d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public long B() {
        return this.f;
    }

    public long C() {
        return this.j;
    }

    public int D() {
        return this.k;
    }

    public boolean E() {
        return this.k > 0;
    }

    public void F(int i) {
        fw3.d(i > 0);
        this.l = i;
    }

    @Override // defpackage.ip0, defpackage.zt
    public void f() {
        super.f();
        this.k = 0;
    }

    public boolean z(ip0 ip0Var) {
        fw3.d(!ip0Var.w());
        fw3.d(!ip0Var.h());
        fw3.d(!ip0Var.i());
        if (!A(ip0Var)) {
            return false;
        }
        int i = this.k;
        this.k = i + 1;
        if (i == 0) {
            this.f = ip0Var.f;
            if (ip0Var.k()) {
                n(1);
            }
        }
        ByteBuffer byteBuffer = ip0Var.d;
        if (byteBuffer != null) {
            u(byteBuffer.remaining());
            this.d.put(byteBuffer);
        }
        this.j = ip0Var.f;
        return true;
    }
}
