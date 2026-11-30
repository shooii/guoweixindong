package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kj4 {
    public static final Comparator h = new ij4();
    public static final Comparator i = new jj4();
    public final int a;
    public int e;
    public int f;
    public int g;
    public final kj4$b[] c = new kj4$b[5];
    public final ArrayList b = new ArrayList();
    public int d = -1;

    public kj4(int i2) {
        this.a = i2;
    }

    public static /* synthetic */ int a(kj4$b kj4_b, kj4$b kj4_b2) {
        return Float.compare(kj4_b.c, kj4_b2.c);
    }

    public static /* synthetic */ int b(kj4$b kj4_b, kj4$b kj4_b2) {
        return kj4_b.a - kj4_b2.a;
    }

    public void c(int i2, float f) {
        kj4$b kj4_b;
        d();
        int i3 = this.g;
        if (i3 > 0) {
            kj4$b[] kj4_bArr = this.c;
            int i4 = i3 - 1;
            this.g = i4;
            kj4_b = kj4_bArr[i4];
        } else {
            kj4_b = new kj4$b(null);
        }
        int i5 = this.e;
        this.e = i5 + 1;
        kj4_b.a = i5;
        kj4_b.b = i2;
        kj4_b.c = f;
        this.b.add(kj4_b);
        this.f += i2;
        while (true) {
            int i6 = this.f;
            int i7 = this.a;
            if (i6 <= i7) {
                return;
            }
            int i8 = i6 - i7;
            kj4$b kj4_b2 = (kj4$b) this.b.get(0);
            int i9 = kj4_b2.b;
            if (i9 <= i8) {
                this.f -= i9;
                this.b.remove(0);
                int i10 = this.g;
                if (i10 < 5) {
                    kj4$b[] kj4_bArr2 = this.c;
                    this.g = i10 + 1;
                    kj4_bArr2[i10] = kj4_b2;
                }
            } else {
                kj4_b2.b = i9 - i8;
                this.f -= i8;
            }
        }
    }

    public final void d() {
        if (this.d != 1) {
            Collections.sort(this.b, h);
            this.d = 1;
        }
    }

    public final void e() {
        if (this.d != 0) {
            Collections.sort(this.b, i);
            this.d = 0;
        }
    }

    public float f(float f) {
        e();
        float f2 = f * this.f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.b.size();
            ArrayList arrayList = this.b;
            if (i2 >= size) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                ArrayList arrayList2 = this.b;
                return ((kj4$b) arrayList2.get(arrayList2.size() - 1)).c;
            }
            kj4$b kj4_b = (kj4$b) arrayList.get(i2);
            i3 += kj4_b.b;
            if (i3 >= f2) {
                return kj4_b.c;
            }
            i2++;
        }
    }

    public void g() {
        this.b.clear();
        this.d = -1;
        this.e = 0;
        this.f = 0;
    }
}
