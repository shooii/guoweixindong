package defpackage;

import com.google.common.collect.p;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e25 {
    public static final e25 d = new e25(new d25[0]);
    public static final String e = f85.A0(0);
    public final int a;
    public final p b;
    public int c;

    public e25(d25... d25VarArr) {
        this.b = p.copyOf(d25VarArr);
        this.a = d25VarArr.length;
        c();
    }

    public d25 a(int i) {
        return (d25) this.b.get(i);
    }

    public int b(d25 d25Var) {
        int iIndexOf = this.b.indexOf(d25Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final void c() {
        int i = 0;
        while (i < this.b.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.b.size(); i3++) {
                if (((d25) this.b.get(i)).equals(this.b.get(i3))) {
                    nn2.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e25.class == obj.getClass()) {
            e25 e25Var = (e25) obj;
            if (this.a == e25Var.a && this.b.equals(e25Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode();
        this.c = iHashCode;
        return iHashCode;
    }

    public String toString() {
        return this.b.toString();
    }
}
