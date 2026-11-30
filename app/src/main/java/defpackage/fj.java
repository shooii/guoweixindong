package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fj extends bi0$a {
    public final String a;
    public final Class b;
    public final Object c;

    public fj(String str, Class cls, Object obj) {
        if (str == null) {
            lj5.a("Null id");
            throw null;
        }
        this.a = str;
        if (cls == null) {
            lj5.a("Null valueClass");
            throw null;
        }
        this.b = cls;
        this.c = obj;
    }

    @Override // defpackage.bi0$a
    public String c() {
        return this.a;
    }

    @Override // defpackage.bi0$a
    public Object d() {
        return this.c;
    }

    @Override // defpackage.bi0$a
    public Class e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bi0$a) {
            bi0$a bi0_a = (bi0$a) obj;
            if (this.a.equals(bi0_a.c()) && this.b.equals(bi0_a.e()) && ((obj2 = this.c) != null ? obj2.equals(bi0_a.d()) : bi0_a.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        Object obj = this.c;
        return (obj == null ? 0 : obj.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Option{id=" + this.a + ", valueClass=" + this.b + ", token=" + this.c + "}";
    }
}
