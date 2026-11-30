package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xd4$a {
    public final zd4 a;
    public final zd4 b;

    public xd4$a(zd4 zd4Var, zd4 zd4Var2) {
        this.a = (zd4) fw3.n(zd4Var);
        this.b = (zd4) fw3.n(zd4Var2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xd4$a.class == obj.getClass()) {
            xd4$a xd4_a = (xd4$a) obj;
            if (this.a.equals(xd4_a.a) && this.b.equals(xd4_a.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.a);
        if (this.a.equals(this.b)) {
            str = "";
        } else {
            str = ", " + this.b;
        }
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    public xd4$a(zd4 zd4Var) {
        this(zd4Var, zd4Var);
    }
}
