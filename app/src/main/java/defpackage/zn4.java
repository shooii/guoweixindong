package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zn4 implements Closeable {
    public final InputStream a;
    public final Charset b;
    public byte[] c;
    public int d;
    public int e;

    public zn4(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            xm5.a("capacity <= 0");
            throw null;
        }
        if (!charset.equals(a85.a)) {
            xm5.a("Unsupported encoding");
            throw null;
        }
        this.a = inputStream;
        this.b = charset;
        this.c = new byte[i];
    }

    public static /* synthetic */ Charset a(zn4 zn4Var) {
        return zn4Var.b;
    }

    public final void b() throws IOException {
        InputStream inputStream = this.a;
        byte[] bArr = this.c;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            xk5.a();
        } else {
            this.d = 0;
            this.e = i;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    this.c = null;
                    this.a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e() {
        return this.e == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String i() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.a) {
            try {
                if (this.c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.d >= this.e) {
                    b();
                }
                for (int i3 = this.d; i3 != this.e; i3++) {
                    byte[] bArr2 = this.c;
                    if (bArr2[i3] == 10) {
                        int i4 = this.d;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        } else {
                            i2 = i3;
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.b.name());
                        this.d = i3 + 1;
                        return str;
                    }
                }
                zn4$a zn4_a = new zn4$a(this, (this.e - this.d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.c;
                    int i5 = this.d;
                    zn4_a.write(bArr3, i5, this.e - i5);
                    this.e = -1;
                    b();
                    i = this.d;
                    while (i != this.e) {
                        bArr = this.c;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.d;
                if (i != i6) {
                    zn4_a.write(bArr, i6, i - i6);
                }
                this.d = i + 1;
                return zn4_a.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public zn4(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }
}
