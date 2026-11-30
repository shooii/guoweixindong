package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d23$a {
    public final int a;
    public final int b;
    public final float c;

    public d23$a(int i, int i2, float f) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }

    public static /* synthetic */ d23$a a(int i) {
        return b(i);
    }

    public static d23$a b(int i) {
        int i2 = (i >> 13) & 7;
        if (i2 == 0) {
            return null;
        }
        return new d23$a(i2, (i >> 10) & 7, ((i & 511) * ((i & 512) != 0 ? -1 : 1)) / 10.0f);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d23$a)) {
            return false;
        }
        d23$a d23_a = (d23$a) obj;
        return this.a == d23_a.a && this.b == d23_a.b && Float.compare(this.c, d23_a.c) == 0;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + Float.hashCode(this.c);
    }

    public String toString() {
        return "GainField{name=" + this.a + ", originator=" + this.b + ", gain=" + this.c + '}';
    }
}
