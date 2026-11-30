package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ba2 extends z92 {
    public static final ba2$a e = new ba2$a(null);
    public static final ba2 f = new ba2(1, 0);

    public ba2(int i, int i2) {
        super(i, i2, 1);
    }

    public static final /* synthetic */ ba2 g() {
        return f;
    }

    @Override // defpackage.z92
    public boolean equals(Object obj) {
        if (!(obj instanceof ba2)) {
            return false;
        }
        if (isEmpty() && ((ba2) obj).isEmpty()) {
            return true;
        }
        ba2 ba2Var = (ba2) obj;
        return a() == ba2Var.a() && c() == ba2Var.c();
    }

    public boolean h(int i) {
        return a() <= i && i <= c();
    }

    @Override // defpackage.z92
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + c();
    }

    public Integer i() {
        return Integer.valueOf(c());
    }

    @Override // defpackage.z92
    public boolean isEmpty() {
        return a() > c();
    }

    public Integer j() {
        return Integer.valueOf(a());
    }

    @Override // defpackage.z92
    public String toString() {
        return a() + ".." + c();
    }
}
