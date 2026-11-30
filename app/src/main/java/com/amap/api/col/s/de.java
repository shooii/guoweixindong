package com.amap.api.col.s;

import defpackage.xk5;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class de implements Closeable {
    public static final Charset a = Charset.forName("US-ASCII");
    private final InputStream b;
    private final Charset c;
    private byte[] d;
    private int e;
    private int f;

    private de(InputStream inputStream, Charset charset, byte b) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (!charset.equals(a)) {
            xm5.a("Unsupported encoding");
            throw null;
        }
        this.b = inputStream;
        this.c = charset;
        this.d = new byte[8192];
    }

    private void b() throws IOException {
        InputStream inputStream = this.b;
        byte[] bArr = this.d;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            xk5.a();
        } else {
            this.e = 0;
            this.f = i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public final String a() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.b) {
            try {
                if (this.d == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.e >= this.f) {
                    b();
                }
                for (int i3 = this.e; i3 != this.f; i3++) {
                    byte[] bArr2 = this.d;
                    if (bArr2[i3] == 10) {
                        int i4 = this.e;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        } else {
                            i2 = i3;
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.c.name());
                        this.e = i3 + 1;
                        return str;
                    }
                }
                de$1 de_1 = new de$1(this, (this.f - this.e) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.d;
                    int i5 = this.e;
                    de_1.write(bArr3, i5, this.f - i5);
                    this.f = -1;
                    b();
                    i = this.e;
                    while (i != this.f) {
                        bArr = this.d;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.e;
                if (i != i6) {
                    de_1.write(bArr, i6, i - i6);
                }
                this.e = i + 1;
                return de_1.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.b) {
            try {
                if (this.d != null) {
                    this.d = null;
                    this.b.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public de(InputStream inputStream, Charset charset) {
        this(inputStream, charset, (byte) 0);
    }

    public static /* synthetic */ Charset a(de deVar) {
        return deVar.c;
    }
}
