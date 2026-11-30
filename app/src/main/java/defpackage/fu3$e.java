package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fu3$e {
    public static final String k = f85.A0(0);
    public static final String l = f85.A0(1);
    public static final String m = f85.A0(2);
    public static final String n = f85.A0(3);
    public static final String o = f85.A0(4);
    public static final String p = f85.A0(5);
    public static final String q = f85.A0(6);
    public final Object a;
    public final int b;
    public final int c;
    public final eu2 d;
    public final Object e;
    public final int f;
    public final long g;
    public final long h;
    public final int i;
    public final int j;

    public fu3$e(Object obj, int i, eu2 eu2Var, Object obj2, int i2, long j, long j2, int i3, int i4) {
        fw3.d(i >= 0);
        fw3.d(i2 >= 0);
        this.a = obj;
        this.b = i;
        this.c = i;
        this.d = eu2Var;
        this.e = obj2;
        this.f = i2;
        this.g = j;
        this.h = j2;
        this.i = i3;
        this.j = i4;
    }

    public boolean a(fu3$e fu3_e) {
        return this.c == fu3_e.c && this.f == fu3_e.f && this.g == fu3_e.g && this.h == fu3_e.h && this.i == fu3_e.i && this.j == fu3_e.j && Objects.equals(this.d, fu3_e.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fu3$e.class == obj.getClass()) {
            fu3$e fu3_e = (fu3$e) obj;
            if (a(fu3_e) && Objects.equals(this.a, fu3_e.a) && Objects.equals(this.e, fu3_e.e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.c), this.d, this.e, Integer.valueOf(this.f), Long.valueOf(this.g), Long.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j));
    }

    public String toString() {
        String str = "mediaItem=" + this.c + ", period=" + this.f + ", pos=" + this.g;
        if (this.i == -1) {
            return str;
        }
        return str + ", contentPos=" + this.h + ", adGroup=" + this.i + ", ad=" + this.j;
    }
}
