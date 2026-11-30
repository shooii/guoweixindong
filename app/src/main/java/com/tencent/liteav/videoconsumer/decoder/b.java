package com.tencent.liteav.videoconsumer.decoder;

import com.umeng.analytics.pro.bc;
import defpackage.xm5;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b {
    int b;
    private InputStream c;
    private int d;
    private int e;
    private final OutputStream f;
    private int h;
    protected a a = new a();
    private int[] g = new int[8];

    public b(InputStream inputStream, OutputStream outputStream) throws IOException {
        this.c = inputStream;
        this.f = outputStream;
        this.d = inputStream.read();
        this.e = inputStream.read();
    }

    private void f(int i) throws IOException {
        if (this.h == 8) {
            this.h = 0;
            h();
        }
        int[] iArr = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        iArr[i2] = i;
    }

    private int g() throws IOException {
        int i = 0;
        while (c(true) == 0) {
            i++;
        }
        if (i <= 0) {
            return 0;
        }
        return (int) (((long) ((1 << i) - 1)) + e(i));
    }

    private void h() throws IOException {
        int[] iArr = this.g;
        this.f.write(iArr[7] | (iArr[0] << 7) | (iArr[1] << 6) | (iArr[2] << 5) | (iArr[3] << 4) | (iArr[4] << 3) | (iArr[5] << 2) | (iArr[6] << 1));
    }

    public final void a(int i) throws IOException {
        if (i > 64) {
            xm5.a("Can not skip more then 64 bit");
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            c(true);
        }
    }

    public final int b() throws IOException {
        int i = 0;
        while (c(false) == 0) {
            i++;
        }
        if (i <= 0) {
            return 0;
        }
        if (i > 64) {
            xm5.a("Can not readByte more then 64 bit");
            return 0;
        }
        long jC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            jC = (jC << 1) | ((long) c(false));
        }
        return (int) (((long) ((1 << i) - 1)) + jC);
    }

    public final void c(int i) throws IOException {
        int[] iArr = new int[i];
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                int iG = g();
                int i5 = iG & 1;
                int i6 = ((iG >> 1) + i5) * ((i5 << 1) - 1);
                String.valueOf(i6);
                i2 = ((i6 + i3) + bc.e) % bc.e;
            }
            if (i2 != 0) {
                i3 = i2;
            }
            iArr[i4] = i3;
        }
    }

    public final void d(int i) throws IOException {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < 15) {
            int i5 = (1 << i3) + i4;
            if (i < i5) {
                i2 = i3;
                break;
            } else {
                i3++;
                i4 = i5;
            }
        }
        a(0L, i2);
        f(1);
        a(i - i4, i2);
    }

    public final void e() throws IOException {
        f(1);
        a(0L, 8 - this.h);
        for (int i = this.h; i < 8; i++) {
            this.g[i] = 0;
        }
        this.h = 0;
        h();
    }

    public final long a() throws IOException {
        long jE = e(8);
        String.valueOf(jE);
        return jE;
    }

    private void f() throws IOException {
        this.d = this.e;
        this.e = this.c.read();
        this.b = 0;
    }

    public final boolean a(boolean z) throws IOException {
        return c(z) == 1;
    }

    private void a(long j, int i) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            f(((int) (j >> ((i - i2) - 1))) & 1);
        }
    }

    private long e(int i) throws IOException {
        if (i > 64) {
            xm5.a("Can not readByte more then 64 bit");
            return 0L;
        }
        long jC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            jC = (jC << 1) | ((long) c(true));
        }
        return jC;
    }

    public final void d() throws IOException {
        int i = 0;
        while (c(true) == 0) {
            i++;
        }
        if (i > 0) {
            a(i);
        }
    }

    public final int c() throws IOException {
        int iG = g();
        String.valueOf(iG);
        return iG;
    }

    private int c(boolean z) throws IOException {
        if (this.b == 8) {
            f();
            if (this.d == -1) {
                return -1;
            }
        }
        int i = this.d;
        int i2 = this.b;
        int i3 = (i >> (7 - i2)) & 1;
        this.b = i2 + 1;
        if (z && this.f != null) {
            f(i3);
        }
        return i3;
    }

    public final void b(int i) throws IOException {
        a(i);
    }

    public final void b(boolean z) throws IOException {
        f(z ? 1 : 0);
    }
}
