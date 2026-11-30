package defpackage;

import com.umeng.analytics.pro.bc;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class iq5 {
    public static final Charset o = Charset.forName("UTF-8");
    public static final /* synthetic */ boolean p = true;
    public ByteBuffer a;
    public int b;
    public int h;
    public ByteBuffer n;
    public int c = 1;
    public int[] d = null;
    public int e = 0;
    public boolean f = false;
    public boolean g = false;
    public int[] i = new int[16];
    public int j = 0;
    public int k = 0;
    public boolean l = false;
    public CharsetEncoder m = o.newEncoder();

    public iq5(ByteBuffer byteBuffer) {
        c(byteBuffer);
    }

    public static ByteBuffer B(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferAllocate;
    }

    public static ByteBuffer o(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        if (((-1073741824) & iCapacity) != 0) {
            nj5.a("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
            return null;
        }
        int i = iCapacity << 1;
        byteBuffer.position(0);
        ByteBuffer byteBufferB = B(i);
        byteBufferB.position(i - iCapacity);
        byteBufferB.put(byteBuffer);
        return byteBufferB;
    }

    public final int A() {
        return this.a.capacity() - this.b;
    }

    public final byte[] C(int i, int i2) {
        D();
        byte[] bArr = new byte[i2];
        this.a.position(i);
        this.a.get(bArr);
        return bArr;
    }

    public final void D() {
        if (this.g) {
            return;
        }
        nj5.a("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
    }

    public final void E(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ByteBuffer byteBuffer = this.a;
            int i3 = this.b - 1;
            this.b = i3;
            byteBuffer.put(i3, (byte) 0);
        }
    }

    public final void F() {
        if (this.f) {
            nj5.a("FlatBuffers: object serialization must not be nested.");
        }
    }

    public final void G(int i) {
        ByteBuffer byteBuffer = this.a;
        int i2 = this.b - 4;
        this.b = i2;
        byteBuffer.putInt(i2, i);
    }

    public final void H(int i) {
        x(4, 0);
        G(i);
    }

    public final void I(int i) {
        this.d[i] = A();
    }

    public final int a() {
        if (!this.f) {
            nj5.a("FlatBuffers: endVector called without startVector");
            return 0;
        }
        this.f = false;
        G(this.k);
        return A();
    }

    public int b(CharSequence charSequence) {
        int length = (int) (charSequence.length() * this.m.maxBytesPerChar());
        ByteBuffer byteBuffer = this.n;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            this.n = ByteBuffer.allocate(Math.max(bc.d, length));
        }
        this.n.clear();
        CoderResult coderResultEncode = this.m.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), this.n, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e) {
                throw new Error(e);
            }
        }
        this.n.flip();
        return v(this.n);
    }

    public final iq5 c(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
        byteBuffer.clear();
        this.a.order(ByteOrder.LITTLE_ENDIAN);
        this.c = 1;
        this.b = this.a.capacity();
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = 0;
        this.j = 0;
        this.k = 0;
        return this;
    }

    public final void d(byte b) {
        x(1, 0);
        p(b);
    }

    public final void e(int i) {
        x(4, 0);
        if (p || i <= A()) {
            G((A() - i) + 4);
        } else {
            mj5.a();
        }
    }

    public final void f(int i, byte b) {
        if (this.l || b != 0) {
            d(b);
            I(i);
        }
    }

    public final void g(int i, int i2) {
        if (this.l || i2 != 0) {
            H(i2);
            I(i);
        }
    }

    public final void h(int i, int i2, int i3) {
        F();
        this.k = i2;
        int i4 = i * i2;
        x(4, i4);
        x(i3, i4);
        this.f = true;
    }

    public final void i(int i, long j) {
        if (this.l || j != 0) {
            s(j);
            I(i);
        }
    }

    public final void j(int i, short s) {
        if (this.l || s != 0) {
            t(s);
            I(i);
        }
    }

    public final void k(long j) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 8;
        this.b = i;
        byteBuffer.putLong(i, j);
    }

    public final void l(short s) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 2;
        this.b = i;
        byteBuffer.putShort(i, s);
    }

    public final void m(boolean z) {
        if (this.l || z) {
            y(z);
            I(0);
        }
    }

    public final int n() {
        int i;
        if (this.d == null || !this.f) {
            nj5.a("FlatBuffers: endObject called without startObject");
            return 0;
        }
        H(0);
        int iA = A();
        for (int i2 = this.e - 1; i2 >= 0; i2--) {
            int i3 = this.d[i2];
            t((short) (i3 != 0 ? iA - i3 : 0));
        }
        t((short) (iA - this.h));
        t((short) ((this.e + 2) * 2));
        int i4 = 0;
        loop1: while (true) {
            if (i4 >= this.j) {
                i = 0;
                break;
            }
            int iCapacity = this.a.capacity() - this.i[i4];
            int i5 = this.b;
            short s = this.a.getShort(iCapacity);
            if (s == this.a.getShort(i5)) {
                int i6 = 2;
                while (true) {
                    if (i6 >= s) {
                        i = this.i[i4];
                        break loop1;
                    }
                    if (this.a.getShort(iCapacity + i6) != this.a.getShort(i5 + i6)) {
                        break;
                    }
                    i6 += 2;
                }
            }
            i4++;
        }
        if (i != 0) {
            int iCapacity2 = this.a.capacity() - iA;
            this.b = iCapacity2;
            this.a.putInt(iCapacity2, i - iA);
        } else {
            int i7 = this.j;
            int[] iArrCopyOf = this.i;
            if (i7 == iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i7 * 2);
                this.i = iArrCopyOf;
            }
            int i8 = this.j;
            this.j = i8 + 1;
            iArrCopyOf[i8] = A();
            ByteBuffer byteBuffer = this.a;
            byteBuffer.putInt(byteBuffer.capacity() - iA, A() - iA);
        }
        this.f = false;
        return iA;
    }

    public final void p(byte b) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 1;
        this.b = i;
        byteBuffer.put(i, b);
    }

    public final void q(int i) {
        F();
        int[] iArr = this.d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
            this.d = iArr;
        }
        this.e = i;
        Arrays.fill(iArr, 0, i, 0);
        this.f = true;
        this.h = A();
    }

    public final void r(int i, int i2) {
        if (this.l || i2 != 0) {
            e(i2);
            I(i);
        }
    }

    public final void s(long j) {
        x(8, 0);
        k(j);
    }

    public final void t(short s) {
        x(2, 0);
        l(s);
    }

    public final void u(boolean z) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 1;
        this.b = i;
        byteBuffer.put(i, z ? (byte) 1 : (byte) 0);
    }

    public final int v(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        d((byte) 0);
        h(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.a;
        int i = this.b - iRemaining;
        this.b = i;
        byteBuffer2.position(i);
        this.a.put(byteBuffer);
        return a();
    }

    public final void w(int i) {
        x(this.c, 4);
        e(i);
        this.a.position(this.b);
        this.g = true;
    }

    public final void x(int i, int i2) {
        if (i > this.c) {
            this.c = i;
        }
        int i3 = ((~((this.a.capacity() - this.b) + i2)) + 1) & (i - 1);
        while (this.b < i3 + i + i2) {
            int iCapacity = this.a.capacity();
            ByteBuffer byteBufferO = o(this.a);
            this.a = byteBufferO;
            this.b += byteBufferO.capacity() - iCapacity;
        }
        E(i3);
    }

    public final void y(boolean z) {
        x(1, 0);
        u(z);
    }

    public final byte[] z() {
        return C(this.b, this.a.capacity() - this.b);
    }
}
