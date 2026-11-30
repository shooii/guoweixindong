package defpackage;

import com.umeng.analytics.pro.bc;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class g96 extends p96 {
    public final byte[] d;
    public final int e;
    public int f;

    public g96(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            kj5.a("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(length), 0, Integer.valueOf(i2)});
            throw null;
        }
        this.d = bArr;
        this.f = 0;
        this.e = i2;
    }

    public final void D(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    public final void E(String str) throws j96 {
        int i = this.f;
        try {
            int iA = p96.a(str.length() * 3);
            int iA2 = p96.a(str.length());
            if (iA2 != iA) {
                w(rk6.e(str));
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = rk6.d(str, bArr, i2, this.e - i2);
                return;
            }
            int i3 = i + iA2;
            this.f = i3;
            int iD = rk6.d(str, this.d, i3, this.e - i3);
            this.f = i;
            w((iD - i) - iA2);
            this.f = iD;
        } catch (IndexOutOfBoundsException e) {
            throw new j96(e);
        } catch (ok6 e2) {
            this.f = i;
            d(str, e2);
        }
    }

    @Override // defpackage.p96
    public final int f() {
        return this.e - this.f;
    }

    @Override // defpackage.p96
    public final void g(byte b) throws j96 {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.p96
    public final void h(int i, boolean z) throws j96 {
        w(i << 3);
        g(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.p96
    public final void i(int i, r86 r86Var) throws IOException {
        w((i << 3) | 2);
        w(r86Var.zzd());
        r86Var.zzm(this);
    }

    @Override // defpackage.p96
    public final void j(int i, int i2) throws j96 {
        w((i << 3) | 5);
        k(i2);
    }

    @Override // defpackage.p96
    public final void k(int i) throws j96 {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.p96
    public final void l(int i, long j) throws j96 {
        w((i << 3) | 1);
        m(j);
    }

    @Override // defpackage.p96
    public final void m(long j) throws j96 {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.p96
    public final void n(int i, int i2) throws j96 {
        w(i << 3);
        o(i2);
    }

    @Override // defpackage.p96
    public final void o(int i) throws j96 {
        if (i >= 0) {
            w(i);
        } else {
            y(i);
        }
    }

    @Override // defpackage.p96
    public final void p(byte[] bArr, int i, int i2) {
        D(bArr, 0, i2);
    }

    @Override // defpackage.p96
    public final void q(int i, xe6 xe6Var, ih6 ih6Var) throws j96 {
        w((i << 3) | 2);
        w(((o66) xe6Var).g(ih6Var));
        ih6Var.b(xe6Var, this.a);
    }

    @Override // defpackage.p96
    public final void r(int i, xe6 xe6Var) throws j96 {
        w(11);
        v(2, i);
        w(26);
        w(xe6Var.a());
        xe6Var.b(this);
        w(12);
    }

    @Override // defpackage.p96
    public final void s(int i, r86 r86Var) throws IOException {
        w(11);
        v(2, i);
        i(3, r86Var);
        w(12);
    }

    @Override // defpackage.p96
    public final void t(int i, String str) throws j96 {
        w((i << 3) | 2);
        E(str);
    }

    @Override // defpackage.p96
    public final void u(int i, int i2) throws j96 {
        w((i << 3) | i2);
    }

    @Override // defpackage.p96
    public final void v(int i, int i2) throws j96 {
        w(i << 3);
        w(i2);
    }

    @Override // defpackage.p96
    public final void w(int i) throws j96 {
        while (true) {
            int i2 = i & (-128);
            byte[] bArr = this.d;
            if (i2 == 0) {
                int i3 = this.f;
                this.f = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    int i4 = this.f;
                    this.f = i4 + 1;
                    bArr[i4] = (byte) ((i | bc.d) & 255);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.p96
    public final void x(int i, long j) throws j96 {
        w(i << 3);
        y(j);
    }

    @Override // defpackage.p96
    public final void y(long j) throws j96 {
        if (!p96.e() || this.e - this.f < 10) {
            while (true) {
                long j2 = j & (-128);
                byte[] bArr = this.d;
                if (j2 == 0) {
                    int i = this.f;
                    this.f = i + 1;
                    bArr[i] = (byte) j;
                    return;
                } else {
                    try {
                        int i2 = this.f;
                        this.f = i2 + 1;
                        bArr[i2] = (byte) ((((int) j) | bc.d) & 255);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                    }
                }
                throw new j96(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        while (true) {
            long j3 = j & (-128);
            int i3 = (int) j;
            byte[] bArr2 = this.d;
            if (j3 == 0) {
                int i4 = this.f;
                this.f = i4 + 1;
                sj6.s(bArr2, i4, (byte) i3);
                return;
            } else {
                int i5 = this.f;
                this.f = i5 + 1;
                sj6.s(bArr2, i5, (byte) ((i3 | bc.d) & 255));
                j >>>= 7;
            }
        }
    }
}
