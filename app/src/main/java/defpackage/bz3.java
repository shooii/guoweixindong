package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class bz3 {
    public final String a;

    public bz3(String str) {
        this.a = str;
    }

    public static bz3 b(String str) {
        return new bz3(str);
    }

    public Object a(i54 i54Var) {
        return i54Var.a(this);
    }

    public Object c(i54 i54Var) {
        Object objA = a(i54Var);
        if (objA != null) {
            return objA;
        }
        lj5.a(this.a);
        return null;
    }

    public void d(i54 i54Var, Object obj) {
        i54Var.b(this, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bz3) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.a + "'}";
    }
}
