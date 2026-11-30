package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rh4 extends ln {
    public final float i;
    public final short j;
    public final int k;
    public final long l;
    public final long m;
    public int n;
    public boolean o;
    public int p;
    public long q;
    public int r;
    public byte[] s;
    public int t;
    public int u;
    public byte[] v;

    public rh4(long j, float f, long j2, int i, short s) {
        boolean z = false;
        this.r = 0;
        this.t = 0;
        this.u = 0;
        if (f >= BitmapDescriptorFactory.HUE_RED && f <= 1.0f) {
            z = true;
        }
        fw3.d(z);
        this.l = j;
        this.i = f;
        this.m = j2;
        this.k = i;
        this.j = s;
        byte[] bArr = f85.f;
        this.s = bArr;
        this.v = bArr;
    }

    public static void E(byte[] bArr, int i, int i2) {
        if (i2 >= 32767) {
            bArr[i] = -1;
            bArr[i + 1] = 127;
        } else if (i2 <= -32768) {
            bArr[i] = 0;
            bArr[i + 1] = -128;
        } else {
            bArr[i] = (byte) (i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArr[i + 1] = (byte) (i2 >> 8);
        }
    }

    public static int H(byte b, byte b2) {
        return (b << 8) | (b2 & Command.INFO_MAX_PACKET_SIZE);
    }

    public final void A(byte[] bArr, int i, int i2) {
        fw3.g(i % this.n == 0, "byteOutput size is not aligned to frame size %s", i);
        y(bArr, i, i2);
        n(i).put(bArr, 0, i).flip();
    }

    public final void B(boolean z) {
        int length;
        int iS;
        int i = this.u;
        byte[] bArr = this.s;
        if (i == bArr.length || z) {
            if (this.r == 0) {
                if (z) {
                    C(i, 3);
                    length = i;
                } else {
                    fw3.s(i >= bArr.length / 2);
                    length = this.s.length / 2;
                    C(length, 0);
                }
                iS = length;
            } else if (z) {
                int length2 = i - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iS2 = s(length2) + (this.s.length / 2);
                C(iS2, 2);
                iS = iS2;
                length = length3;
            } else {
                length = i - (bArr.length / 2);
                iS = s(length);
                C(iS, 1);
            }
            fw3.v(length % this.n == 0, "bytesConsumed is not aligned to frame size: %s", length);
            fw3.s(i >= iS);
            this.u -= length;
            int i2 = this.t + length;
            this.t = i2;
            this.t = i2 % this.s.length;
            int i3 = this.r;
            int i4 = this.n;
            this.r = i3 + (iS / i4);
            this.q += (long) ((length - iS) / i4);
        }
    }

    public final void C(int i, int i2) {
        if (i == 0) {
            return;
        }
        fw3.d(this.u >= i);
        int i3 = this.t;
        if (i2 == 2) {
            int i4 = this.u;
            int i5 = i3 + i4;
            byte[] bArr = this.s;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, (i3 + i4) - i, this.v, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                if (length >= i) {
                    System.arraycopy(bArr, length - i, this.v, 0, i);
                } else {
                    int i6 = i - length;
                    System.arraycopy(bArr, bArr.length - i6, this.v, 0, i6);
                    System.arraycopy(this.s, 0, this.v, i6, length);
                }
            }
        } else {
            int i7 = i3 + i;
            byte[] bArr2 = this.s;
            if (i7 <= bArr2.length) {
                System.arraycopy(bArr2, i3, this.v, 0, i);
            } else {
                int length2 = bArr2.length - i3;
                System.arraycopy(bArr2, i3, this.v, 0, length2);
                System.arraycopy(this.s, 0, this.v, length2, i - length2);
            }
        }
        fw3.g(i % this.n == 0, "sizeToOutput is not aligned to frame size: %s", i);
        fw3.s(this.t < this.s.length);
        A(this.v, i, i2);
    }

    public final void D(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.s.length));
        int iU = u(byteBuffer);
        if (iU == byteBuffer.position()) {
            this.p = 1;
        } else {
            byteBuffer.limit(Math.min(iU, byteBuffer.capacity()));
            z(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    public void F(boolean z) {
        this.o = z;
    }

    public final void G(ByteBuffer byteBuffer) {
        int length;
        int i;
        fw3.s(this.t < this.s.length);
        int iLimit = byteBuffer.limit();
        int iV = v(byteBuffer);
        int iPosition = iV - byteBuffer.position();
        int i2 = this.t;
        int i3 = this.u;
        int i4 = i2 + i3;
        byte[] bArr = this.s;
        if (i4 < bArr.length) {
            length = bArr.length - (i3 + i2);
            i = i2 + i3;
        } else {
            int length2 = i3 - (bArr.length - i2);
            length = i2 - length2;
            i = length2;
        }
        boolean z = iV < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.s, i, iMin);
        int i5 = this.u + iMin;
        this.u = i5;
        fw3.s(i5 <= this.s.length);
        boolean z2 = z && iPosition < length;
        B(z2);
        if (z2) {
            this.p = 0;
            this.r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    @Override // defpackage.ln
    public ng$a b(ng$a ng_a) throws ng$c {
        if (ng_a.c == 2) {
            return ng_a.a == -1 ? ng$a.e : ng_a;
        }
        throw new ng$c(ng_a);
    }

    @Override // defpackage.ln
    public void c() {
        if (isActive()) {
            this.n = this.b.b * 2;
            int iP = p(t(this.l) / 2) * 2;
            if (this.s.length != iP) {
                this.s = new byte[iP];
                this.v = new byte[iP];
            }
        }
        this.p = 0;
        this.q = 0L;
        this.r = 0;
        this.t = 0;
        this.u = 0;
    }

    @Override // defpackage.ng
    public void g(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i = this.p;
            if (i == 0) {
                D(byteBuffer);
            } else {
                if (i != 1) {
                    mq5.a();
                    return;
                }
                G(byteBuffer);
            }
        }
    }

    @Override // defpackage.ln, defpackage.ng
    public boolean isActive() {
        return super.isActive() && this.o;
    }

    @Override // defpackage.ln
    public void l() {
        if (this.u > 0) {
            B(true);
            this.r = 0;
        }
    }

    @Override // defpackage.ln
    public void m() {
        this.o = false;
        byte[] bArr = f85.f;
        this.s = bArr;
        this.v = bArr;
    }

    public final int o(float f) {
        return p((int) f);
    }

    public final int p(int i) {
        int i2 = this.n;
        return (i / i2) * i2;
    }

    public final int q(int i, int i2) {
        int i3 = this.k;
        return i3 + ((((100 - i3) * (i * 1000)) / i2) / 1000);
    }

    public final int r(int i, int i2) {
        return (((this.k - 100) * ((i * 1000) / i2)) / 1000) + 100;
    }

    public final int s(int i) {
        int iT = ((t(this.m) - this.r) * this.n) - (this.s.length / 2);
        fw3.s(iT >= 0);
        return o(Math.min((i * this.i) + 0.5f, iT));
    }

    public final int t(long j) {
        return (int) ((j * ((long) this.b.a)) / 1000000);
    }

    public final int u(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (x(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i = this.n;
                return ((iLimit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }

    public final int v(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (x(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i = this.n;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }

    public long w() {
        return this.q;
    }

    public final boolean x(byte b, byte b2) {
        return Math.abs(H(b, b2)) > this.j;
    }

    public final void y(byte[] bArr, int i, int i2) {
        if (i2 == 3) {
            return;
        }
        for (int i3 = 0; i3 < i; i3 += 2) {
            E(bArr, i3, (H(bArr[i3 + 1], bArr[i3]) * (i2 == 0 ? r(i3, i - 1) : i2 == 2 ? q(i3, i - 1) : this.k)) / 100);
        }
    }

    public final void z(ByteBuffer byteBuffer) {
        n(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    public rh4() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }
}
