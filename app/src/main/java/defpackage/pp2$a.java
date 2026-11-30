package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pp2$a implements ov3 {
    public final pp2$b a;
    public int b;
    public Class c;

    public pp2$a(pp2$b pp2_b) {
        this.a = pp2_b;
    }

    @Override // defpackage.ov3
    public void a() {
        this.a.c(this);
    }

    public void b(int i, Class cls) {
        this.b = i;
        this.c = cls;
    }

    public boolean equals(Object obj) {
        if (obj instanceof pp2$a) {
            pp2$a pp2_a = (pp2$a) obj;
            if (this.b == pp2_a.b && this.c == pp2_a.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.b * 31;
        Class cls = this.c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "Key{size=" + this.b + "array=" + this.c + '}';
    }
}
