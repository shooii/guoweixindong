package defpackage;

import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u85 {
    public static final u85[] h = a();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final u85$c f;
    public final int g;

    public u85(int i, int i2, int i3, int i4, int i5, u85$c u85_c) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = u85_c;
        int iB = u85_c.b();
        int iA = 0;
        for (u85$b u85_b : u85_c.a()) {
            iA += u85_b.a() * (u85_b.b() + iB);
        }
        this.g = iA;
    }

    public static u85[] a() {
        return new u85[]{new u85(1, 10, 10, 8, 8, new u85$c(5, new u85$b(1, 3, null), (u85$a) null)), new u85(2, 12, 12, 10, 10, new u85$c(7, new u85$b(1, 5, null), (u85$a) null)), new u85(3, 14, 14, 12, 12, new u85$c(10, new u85$b(1, 8, null), (u85$a) null)), new u85(4, 16, 16, 14, 14, new u85$c(12, new u85$b(1, 12, null), (u85$a) null)), new u85(5, 18, 18, 16, 16, new u85$c(14, new u85$b(1, 18, null), (u85$a) null)), new u85(6, 20, 20, 18, 18, new u85$c(18, new u85$b(1, 22, null), (u85$a) null)), new u85(7, 22, 22, 20, 20, new u85$c(20, new u85$b(1, 30, null), (u85$a) null)), new u85(8, 24, 24, 22, 22, new u85$c(24, new u85$b(1, 36, null), (u85$a) null)), new u85(9, 26, 26, 24, 24, new u85$c(28, new u85$b(1, 44, null), (u85$a) null)), new u85(10, 32, 32, 14, 14, new u85$c(36, new u85$b(1, 62, null), (u85$a) null)), new u85(11, 36, 36, 16, 16, new u85$c(42, new u85$b(1, 86, null), (u85$a) null)), new u85(12, 40, 40, 18, 18, new u85$c(48, new u85$b(1, 114, null), (u85$a) null)), new u85(13, 44, 44, 20, 20, new u85$c(56, new u85$b(1, 144, null), (u85$a) null)), new u85(14, 48, 48, 22, 22, new u85$c(68, new u85$b(1, 174, null), (u85$a) null)), new u85(15, 52, 52, 24, 24, new u85$c(42, new u85$b(2, 102, null), (u85$a) null)), new u85(16, 64, 64, 14, 14, new u85$c(56, new u85$b(2, 140, null), (u85$a) null)), new u85(17, 72, 72, 16, 16, new u85$c(36, new u85$b(4, 92, null), (u85$a) null)), new u85(18, 80, 80, 18, 18, new u85$c(48, new u85$b(4, 114, null), (u85$a) null)), new u85(19, 88, 88, 20, 20, new u85$c(56, new u85$b(4, 144, null), (u85$a) null)), new u85(20, 96, 96, 22, 22, new u85$c(68, new u85$b(4, 174, null), (u85$a) null)), new u85(21, 104, 104, 24, 24, new u85$c(56, new u85$b(6, 136, null), (u85$a) null)), new u85(22, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 18, 18, new u85$c(68, new u85$b(6, 175, null), (u85$a) null)), new u85(23, 132, 132, 20, 20, new u85$c(62, new u85$b(8, 163, null), (u85$a) null)), new u85(24, 144, 144, 22, 22, new u85$c(62, new u85$b(8, 156, null), new u85$b(2, 155, null), null)), new u85(25, 8, 18, 6, 16, new u85$c(7, new u85$b(1, 5, null), (u85$a) null)), new u85(26, 8, 32, 6, 14, new u85$c(11, new u85$b(1, 10, null), (u85$a) null)), new u85(27, 12, 26, 10, 24, new u85$c(14, new u85$b(1, 16, null), (u85$a) null)), new u85(28, 12, 36, 10, 16, new u85$c(18, new u85$b(1, 22, null), (u85$a) null)), new u85(29, 16, 36, 14, 16, new u85$c(24, new u85$b(1, 32, null), (u85$a) null)), new u85(30, 16, 48, 14, 22, new u85$c(28, new u85$b(1, 49, null), (u85$a) null))};
    }

    public static u85 h(int i, int i2) throws as1 {
        if ((i & 1) != 0 || (i2 & 1) != 0) {
            throw as1.getFormatInstance();
        }
        for (u85 u85Var : h) {
            if (u85Var.b == i && u85Var.c == i2) {
                return u85Var;
            }
        }
        throw as1.getFormatInstance();
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.d;
    }

    public u85$c d() {
        return this.f;
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.g;
    }

    public int i() {
        return this.a;
    }

    public String toString() {
        return String.valueOf(this.a);
    }
}
