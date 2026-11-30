package androidx.emoji2.text;

import defpackage.f71;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d$b {
    public int a = 1;
    public final f$a b;
    public f$a c;
    public f$a d;
    public int e;
    public int f;
    public final boolean g;
    public final int[] h;

    public d$b(f$a f_a, boolean z, int[] iArr) {
        this.b = f_a;
        this.c = f_a;
        this.g = z;
        this.h = iArr;
    }

    public static boolean d(int i) {
        return i == 65039;
    }

    public static boolean f(int i) {
        return i == 65038;
    }

    public int a(int i) {
        f$a f_aA = this.c.a(i);
        int iG = 2;
        if (this.a != 2) {
            if (f_aA == null) {
                iG = g();
            } else {
                this.a = 2;
                this.c = f_aA;
                this.f = 1;
            }
        } else if (f_aA != null) {
            this.c = f_aA;
            this.f++;
        } else if (f(i)) {
            iG = g();
        } else if (!d(i)) {
            if (this.c.b() != null) {
                iG = 3;
                if (this.f != 1 || h()) {
                    this.d = this.c;
                    g();
                } else {
                    iG = g();
                }
            } else {
                iG = g();
            }
        }
        this.e = i;
        return iG;
    }

    public f71 b() {
        return this.c.b();
    }

    public f71 c() {
        return this.d.b();
    }

    public boolean e() {
        if (this.a != 2 || this.c.b() == null) {
            return false;
        }
        return this.f > 1 || h();
    }

    public final int g() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
        return 1;
    }

    public final boolean h() {
        if (this.c.b().j() || d(this.e)) {
            return true;
        }
        if (this.g) {
            if (this.h == null) {
                return true;
            }
            if (Arrays.binarySearch(this.h, this.c.b().b(0)) < 0) {
                return true;
            }
        }
        return false;
    }
}
