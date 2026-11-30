package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b45 extends ln {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m = f85.f;
    public int n;
    public long o;

    @Override // defpackage.ln
    public ng$a b(ng$a ng_a) throws ng$c {
        if (!f85.E0(ng_a.c)) {
            throw new ng$c(ng_a);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? ng$a.e : ng_a;
    }

    @Override // defpackage.ln
    public void c() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // defpackage.ln, defpackage.ng
    public boolean d() {
        return super.d() && this.n == 0;
    }

    @Override // defpackage.ln, defpackage.ng
    public ByteBuffer e() {
        int i;
        if (super.d() && (i = this.n) > 0) {
            n(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.e();
    }

    @Override // defpackage.ng
    public void g(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferN = n(length);
        int iN = f85.n(length, 0, this.n);
        byteBufferN.put(this.m, 0, iN);
        int iN2 = f85.n(length - iN, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iN2);
        byteBufferN.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iN2;
        int i4 = this.n - iN;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iN, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferN.flip();
    }

    @Override // defpackage.ng
    public long j(long j) {
        return Math.max(0L, j - f85.X0(this.j + this.i, this.b.a));
    }

    @Override // defpackage.ln
    public void l() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // defpackage.ln
    public void m() {
        this.m = f85.f;
    }

    public long o() {
        return this.o;
    }

    public void p() {
        this.o = 0L;
    }

    public void q(int i, int i2) {
        this.i = i;
        this.j = i2;
    }
}
