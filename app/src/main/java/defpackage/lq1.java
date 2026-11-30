package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lq1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final lq1$a k;
    public final wx2 l;

    public lq1(byte[] bArr, int i) {
        np3 np3Var = new np3(bArr);
        np3Var.p(i * 8);
        this.a = np3Var.h(16);
        this.b = np3Var.h(16);
        this.c = np3Var.h(24);
        this.d = np3Var.h(24);
        int iH = np3Var.h(20);
        this.e = iH;
        this.f = j(iH);
        this.g = np3Var.h(3) + 1;
        int iH2 = np3Var.h(5) + 1;
        this.h = iH2;
        this.i = e(iH2);
        this.j = np3Var.j(36);
        this.k = null;
        this.l = null;
    }

    public static int e(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int j(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public lq1 a(List list) {
        return new lq1(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, h(new wx2(list)));
    }

    public lq1 b(lq1$a lq1_a) {
        return new lq1(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, lq1_a, this.l);
    }

    public lq1 c(List list) {
        return new lq1(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, h(ie5.d(list)));
    }

    public long d() {
        long j;
        long j2;
        int i = this.d;
        if (i > 0) {
            j = (((long) i) + ((long) this.c)) / 2;
            j2 = 1;
        } else {
            int i2 = this.a;
            j = ((((i2 != this.b || i2 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i2) * ((long) this.g)) * ((long) this.h)) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    public long f() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.e);
    }

    public zr1 g(byte[] bArr, wx2 wx2Var) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        return new zr1$b().y0("audio/flac").o0(i).T(this.g).z0(this.e).s0(f85.f0(this.h)).k0(Collections.singletonList(bArr)).r0(h(wx2Var)).P();
    }

    public wx2 h(wx2 wx2Var) {
        wx2 wx2Var2 = this.l;
        return wx2Var2 == null ? wx2Var : wx2Var2.b(wx2Var);
    }

    public long i(long j) {
        return f85.o((j * ((long) this.e)) / 1000000, 0L, this.j - 1);
    }

    public lq1(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, lq1$a lq1_a, wx2 wx2Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = j(i5);
        this.g = i6;
        this.h = i7;
        this.i = e(i7);
        this.j = j;
        this.k = lq1_a;
        this.l = wx2Var;
    }
}
