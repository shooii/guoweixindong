package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oa1$b extends InputStream implements DataInput {
    public static final ByteOrder e = ByteOrder.LITTLE_ENDIAN;
    public static final ByteOrder f = ByteOrder.BIG_ENDIAN;
    public final DataInputStream a;
    public ByteOrder b;
    public int c;
    public byte[] d;

    public oa1$b(InputStream inputStream, ByteOrder byteOrder) {
        this.b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.a = dataInputStream;
        dataInputStream.mark(0);
        this.c = 0;
        this.b = byteOrder;
    }

    public int a() {
        return this.c;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.a.available();
    }

    public long b() {
        return ((long) readInt()) & 4294967295L;
    }

    public void e(ByteOrder byteOrder) {
        this.b = byteOrder;
    }

    public void i(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            int iSkip = (int) this.a.skip(i3);
            if (iSkip <= 0) {
                if (this.d == null) {
                    this.d = new byte[8192];
                }
                iSkip = this.a.read(this.d, 0, Math.min(8192, i3));
                if (iSkip == -1) {
                    throw new EOFException("Reached EOF while skipping " + i + " bytes.");
                }
            }
            i2 += iSkip;
        }
        this.c += i2;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public int read() {
        this.c++;
        return this.a.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        this.c++;
        return this.a.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        this.c++;
        int i = this.a.read();
        if (i >= 0) {
            return (byte) i;
        }
        xk5.a();
        return (byte) 0;
    }

    @Override // java.io.DataInput
    public char readChar() {
        this.c += 2;
        return this.a.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.c += bArr.length;
        this.a.readFully(bArr);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        this.c += 4;
        int i = this.a.read();
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        if ((i | i2 | i3 | i4) < 0) {
            xk5.a();
            return 0;
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
        }
        if (byteOrder == f) {
            return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
        }
        ii5.a("Invalid byte order: ", this.b);
        return 0;
    }

    @Override // java.io.DataInput
    public String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        this.c += 8;
        int i = this.a.read();
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        int i5 = this.a.read();
        int i6 = this.a.read();
        int i7 = this.a.read();
        int i8 = this.a.read();
        if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
            xk5.a();
            return 0L;
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
        }
        if (byteOrder == f) {
            return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
        }
        ii5.a("Invalid byte order: ", this.b);
        return 0L;
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        this.c += 2;
        int i = this.a.read();
        int i2 = this.a.read();
        if ((i | i2) < 0) {
            xk5.a();
            return (short) 0;
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (short) ((i2 << 8) + i);
        }
        if (byteOrder == f) {
            return (short) ((i << 8) + i2);
        }
        ii5.a("Invalid byte order: ", this.b);
        return (short) 0;
    }

    @Override // java.io.DataInput
    public String readUTF() {
        this.c += 2;
        return this.a.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        this.c++;
        return this.a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        this.c += 2;
        int i = this.a.read();
        int i2 = this.a.read();
        if ((i | i2) < 0) {
            xk5.a();
            return 0;
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (i2 << 8) + i;
        }
        if (byteOrder == f) {
            return (i << 8) + i2;
        }
        ii5.a("Invalid byte order: ", this.b);
        return 0;
    }

    @Override // java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.c += i2;
        this.a.readFully(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a.read(bArr, i, i2);
        this.c += i3;
        return i3;
    }

    public oa1$b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public oa1$b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }
}
