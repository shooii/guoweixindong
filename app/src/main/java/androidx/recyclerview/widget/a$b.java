package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a$b {
    public int a;
    public int b;
    public Object c;
    public int d;

    public a$b(int i, int i2, int i3, Object obj) {
        this.a = i;
        this.b = i2;
        this.d = i3;
        this.c = obj;
    }

    public String a() {
        int i = this.a;
        if (i == 1) {
            return "add";
        }
        if (i == 2) {
            return "rm";
        }
        if (i != 4) {
            return i != 8 ? "??" : "mv";
        }
        return "up";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a$b)) {
            return false;
        }
        a$b a_b = (a$b) obj;
        int i = this.a;
        if (i != a_b.a) {
            return false;
        }
        if (i == 8 && Math.abs(this.d - this.b) == 1 && this.d == a_b.b && this.b == a_b.d) {
            return true;
        }
        if (this.d != a_b.d || this.b != a_b.b) {
            return false;
        }
        Object obj2 = this.c;
        Object obj3 = a_b.c;
        if (obj2 != null) {
            if (!obj2.equals(obj3)) {
                return false;
            }
        } else if (obj3 != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.d;
    }

    public String toString() {
        return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.b + "c:" + this.d + ",p:" + this.c + "]";
    }
}
