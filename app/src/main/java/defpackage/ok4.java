package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ok4 implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ int[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public ok4(int i) {
        if (i == 0) {
            this.b = bk0.a;
            this.c = bk0.c;
        } else {
            int iE = bk0.e(i);
            this.b = new int[iE];
            this.c = new Object[iE];
        }
    }

    public void a(int i, Object obj) {
        int i2 = this.d;
        if (i2 != 0 && i <= this.b[i2 - 1]) {
            f(i, obj);
            return;
        }
        if (this.a && i2 >= this.b.length) {
            pk4.a(this);
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int iE = bk0.e(i3 + 1);
            this.b = Arrays.copyOf(this.b, iE);
            this.c = Arrays.copyOf(this.c, iE);
        }
        this.b[i3] = i;
        this.c[i3] = obj;
        this.d = i3 + 1;
    }

    public void b() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    public ok4 c() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        ok4 ok4Var = (ok4) objClone;
        ok4Var.b = (int[]) this.b.clone();
        ok4Var.c = (Object[]) this.c.clone();
        return ok4Var;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return c();
    }

    public Object d(int i) {
        return pk4.c(this, i);
    }

    public int e(int i) {
        if (this.a) {
            pk4.a(this);
        }
        return this.b[i];
    }

    public void f(int i, Object obj) {
        int iA = bk0.a(this.b, this.d, i);
        if (iA >= 0) {
            this.c[iA] = obj;
            return;
        }
        int i2 = ~iA;
        if (i2 < this.d && this.c[i2] == pk4.b()) {
            this.b[i2] = i;
            this.c[i2] = obj;
            return;
        }
        if (this.a && this.d >= this.b.length) {
            pk4.a(this);
            i2 = ~bk0.a(this.b, this.d, i);
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int iE = bk0.e(i3 + 1);
            this.b = Arrays.copyOf(this.b, iE);
            this.c = Arrays.copyOf(this.c, iE);
        }
        int i4 = this.d;
        if (i4 - i2 != 0) {
            int[] iArr = this.b;
            int i5 = i2 + 1;
            ae.e(iArr, iArr, i5, i2, i4);
            Object[] objArr = this.c;
            ae.g(objArr, objArr, i5, i2, this.d);
        }
        this.b[i2] = i;
        this.c[i2] = obj;
        this.d++;
    }

    public int g() {
        if (this.a) {
            pk4.a(this);
        }
        return this.d;
    }

    public Object h(int i) {
        if (this.a) {
            pk4.a(this);
        }
        return this.c[i];
    }

    public String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(e(i2));
            sb.append('=');
            Object objH = h(i2);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public ok4() {
        this(0, 1, null);
    }

    public /* synthetic */ ok4(int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
