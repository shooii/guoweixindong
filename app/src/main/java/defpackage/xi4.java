package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class xi4 implements Comparable {
    public final int a;
    public final int b;

    public xi4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public int a(xi4 xi4Var) {
        int i = this.b * this.a;
        int i2 = xi4Var.b * xi4Var.a;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public xi4 b() {
        return new xi4(this.b, this.a);
    }

    public xi4 c(xi4 xi4Var) {
        int i = this.a;
        int i2 = xi4Var.b;
        int i3 = i * i2;
        int i4 = xi4Var.a;
        int i5 = this.b;
        return i3 <= i4 * i5 ? new xi4(i4, (i5 * i4) / i) : new xi4((i * i2) / i5, i2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((xi4) obj);
    }

    public xi4 d(xi4 xi4Var) {
        int i = this.a;
        int i2 = xi4Var.b;
        int i3 = i * i2;
        int i4 = xi4Var.a;
        int i5 = this.b;
        return i3 >= i4 * i5 ? new xi4(i4, (i5 * i4) / i) : new xi4((i * i2) / i5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            xi4 xi4Var = (xi4) obj;
            if (this.a == xi4Var.a && this.b == xi4Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    public String toString() {
        return this.a + "x" + this.b;
    }
}
