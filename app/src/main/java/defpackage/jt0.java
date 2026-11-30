package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jt0 implements od1 {
    public final ln0 b;
    public final long c;
    public long d;
    public int f;
    public int g;
    public byte[] e = new byte[DataUtil.SIZE_64K];
    public final byte[] a = new byte[4096];

    static {
        fu2.a("media3.extractor");
    }

    public jt0(ln0 ln0Var, long j, long j2) {
        this.b = ln0Var;
        this.d = j;
        this.c = j2;
    }

    @Override // defpackage.od1
    public int b(int i) throws EOFException, InterruptedIOException {
        jt0 jt0Var;
        int iT = t(i);
        if (iT == 0) {
            byte[] bArr = this.a;
            jt0Var = this;
            iT = jt0Var.s(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            jt0Var = this;
        }
        jt0Var.p(iT);
        return iT;
    }

    @Override // defpackage.od1
    public long c() {
        return this.c;
    }

    @Override // defpackage.od1
    public boolean d(int i, boolean z) throws EOFException, InterruptedIOException {
        int iT = t(i);
        while (iT < i && iT != -1) {
            iT = s(this.a, -iT, Math.min(i, this.a.length + iT), iT, z);
        }
        p(iT);
        return iT != -1;
    }

    @Override // defpackage.od1
    public boolean e(byte[] bArr, int i, int i2, boolean z) {
        if (!n(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.od1
    public void g() {
        this.f = 0;
    }

    @Override // defpackage.od1
    public long getPosition() {
        return this.d;
    }

    @Override // defpackage.od1
    public boolean h(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iR = r(bArr, i, i2);
        while (iR < i2 && iR != -1) {
            iR = s(bArr, i, i2, iR, z);
        }
        p(iR);
        return iR != -1;
    }

    @Override // defpackage.od1
    public long j() {
        return this.d + ((long) this.f);
    }

    @Override // defpackage.od1
    public void k(int i) throws EOFException, InterruptedIOException {
        n(i, false);
    }

    @Override // defpackage.od1
    public int l(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        jt0 jt0Var;
        int iMin;
        q(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            jt0Var = this;
            iMin = jt0Var.s(this.e, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            jt0Var.g += iMin;
        } else {
            jt0Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(jt0Var.e, jt0Var.f, bArr, i, iMin);
        jt0Var.f += iMin;
        return iMin;
    }

    @Override // defpackage.od1
    public void m(int i) throws EOFException, InterruptedIOException {
        d(i, false);
    }

    @Override // defpackage.od1
    public boolean n(int i, boolean z) throws EOFException, InterruptedIOException {
        q(i);
        int iS = this.g - this.f;
        while (iS < i) {
            jt0 jt0Var = this;
            int i2 = i;
            boolean z2 = z;
            iS = jt0Var.s(this.e, this.f, i2, iS, z2);
            if (iS == -1) {
                return false;
            }
            jt0Var.g = jt0Var.f + iS;
            this = jt0Var;
            i = i2;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override // defpackage.od1
    public void o(byte[] bArr, int i, int i2) {
        e(bArr, i, i2, false);
    }

    public final void p(int i) {
        if (i != -1) {
            this.d += (long) i;
        }
    }

    public final void q(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, f85.n(bArr.length * 2, DataUtil.SIZE_64K + i2, i2 + 524288));
        }
    }

    public final int r(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, iMin);
        u(iMin);
        return iMin;
    }

    @Override // defpackage.od1, defpackage.ln0
    public int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        jt0 jt0Var;
        int iR = r(bArr, i, i2);
        if (iR == 0) {
            jt0Var = this;
            iR = jt0Var.s(bArr, i, i2, 0, true);
        } else {
            jt0Var = this;
        }
        jt0Var.p(iR);
        return iR;
    }

    @Override // defpackage.od1
    public void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        h(bArr, i, i2, false);
    }

    public final int s(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.b.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        xk5.a();
        return 0;
    }

    public final int t(int i) {
        int iMin = Math.min(this.g, i);
        u(iMin);
        return iMin;
    }

    public final void u(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[DataUtil.SIZE_64K + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }
}
