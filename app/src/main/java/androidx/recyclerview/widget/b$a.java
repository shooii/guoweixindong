package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a {
    public long a = 0;
    public b$a b;

    public void a(int i) {
        if (i < 64) {
            this.a &= ~(1 << i);
            return;
        }
        b$a b_a = this.b;
        if (b_a != null) {
            b_a.a(i - 64);
        }
    }

    public int b(int i) {
        b$a b_a = this.b;
        if (b_a == null) {
            long j = this.a;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.a);
        }
        return b_a.b(i - 64) + Long.bitCount(this.a);
    }

    public final void c() {
        if (this.b == null) {
            this.b = new b$a();
        }
    }

    public boolean d(int i) {
        if (i < 64) {
            return ((1 << i) & this.a) != 0;
        }
        c();
        return this.b.d(i - 64);
    }

    public void e(int i, boolean z) {
        if (i >= 64) {
            c();
            this.b.e(i - 64, z);
            return;
        }
        long j = this.a;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.a = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            h(i);
        } else {
            a(i);
        }
        if (z2 || this.b != null) {
            c();
            this.b.e(0, z2);
        }
    }

    public boolean f(int i) {
        if (i >= 64) {
            c();
            return this.b.f(i - 64);
        }
        long j = 1 << i;
        long j2 = this.a;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.a = j3;
        long j4 = j - 1;
        this.a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        b$a b_a = this.b;
        if (b_a != null) {
            if (b_a.d(0)) {
                h(63);
            }
            this.b.f(0);
        }
        return z;
    }

    public void g() {
        this.a = 0L;
        b$a b_a = this.b;
        if (b_a != null) {
            b_a.g();
        }
    }

    public void h(int i) {
        if (i < 64) {
            this.a |= 1 << i;
        } else {
            c();
            this.b.h(i - 64);
        }
    }

    public String toString() {
        if (this.b == null) {
            return Long.toBinaryString(this.a);
        }
        return this.b.toString() + "xx" + Long.toBinaryString(this.a);
    }
}
