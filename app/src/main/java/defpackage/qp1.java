package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qp1 {
    public final int a;
    public final int[] b;
    public final z74[] c;

    public qp1(int i, int[] iArr, int i2, int i3, int i4) {
        this.a = i;
        this.b = iArr;
        float f = i2;
        float f2 = i4;
        this.c = new z74[]{new z74(f, f2), new z74(i3, f2)};
    }

    public z74[] a() {
        return this.c;
    }

    public int[] b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof qp1) && this.a == ((qp1) obj).a;
    }

    public int hashCode() {
        return this.a;
    }
}
