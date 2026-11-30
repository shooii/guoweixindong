package androidx.emoji2.text;

import android.util.SparseArray;
import defpackage.f71;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$a {
    public final SparseArray a;
    public f71 b;

    public f$a(int i) {
        this.a = new SparseArray(i);
    }

    public f$a a(int i) {
        SparseArray sparseArray = this.a;
        if (sparseArray == null) {
            return null;
        }
        return (f$a) sparseArray.get(i);
    }

    public final f71 b() {
        return this.b;
    }

    public void c(f71 f71Var, int i, int i2) {
        f$a f_aA = a(f71Var.b(i));
        if (f_aA == null) {
            f_aA = new f$a();
            this.a.put(f71Var.b(i), f_aA);
        }
        if (i2 > i) {
            f_aA.c(f71Var, i + 1, i2);
        } else {
            f_aA.b = f71Var;
        }
    }

    public f$a() {
        this(1);
    }
}
