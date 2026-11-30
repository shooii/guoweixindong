package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hp2 implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ long[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public hp2(int i) {
        if (i == 0) {
            this.b = bk0.b;
            this.c = bk0.c;
        } else {
            int iF = bk0.f(i);
            this.b = new long[iF];
            this.c = new Object[iF];
        }
    }

    public void a() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    public hp2 b() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        hp2 hp2Var = (hp2) objClone;
        hp2Var.b = (long[]) this.b.clone();
        hp2Var.c = (Object[]) this.c.clone();
        return hp2Var;
    }

    public boolean c(long j) {
        return e(j) >= 0;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    public Object d(long j) {
        int iB = bk0.b(this.b, this.d, j);
        if (iB < 0 || this.c[iB] == ip2.a()) {
            return null;
        }
        return this.c[iB];
    }

    public int e(long j) {
        if (this.a) {
            int i = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != ip2.a()) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.a = false;
            this.d = i2;
        }
        return bk0.b(this.b, this.d, j);
    }

    public boolean f() {
        return k() == 0;
    }

    public long g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            s75.a("Expected index to be within 0..size()-1, but was ", i);
            return 0L;
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != ip2.a()) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return this.b[i];
    }

    public void h(long j, Object obj) {
        int iB = bk0.b(this.b, this.d, j);
        if (iB >= 0) {
            this.c[iB] = obj;
            return;
        }
        int i = ~iB;
        if (i < this.d && this.c[i] == ip2.a()) {
            this.b[i] = j;
            this.c[i] = obj;
            return;
        }
        if (this.a) {
            int i2 = this.d;
            long[] jArr = this.b;
            if (i2 >= jArr.length) {
                Object[] objArr = this.c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj2 = objArr[i4];
                    if (obj2 != ip2.a()) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj2;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                this.a = false;
                this.d = i3;
                i = ~bk0.b(this.b, i3, j);
            }
        }
        int i5 = this.d;
        if (i5 >= this.b.length) {
            int iF = bk0.f(i5 + 1);
            this.b = Arrays.copyOf(this.b, iF);
            this.c = Arrays.copyOf(this.c, iF);
        }
        int i6 = this.d;
        if (i6 - i != 0) {
            long[] jArr2 = this.b;
            int i7 = i + 1;
            ae.f(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = this.c;
            ae.g(objArr2, objArr2, i7, i, this.d);
        }
        this.b[i] = j;
        this.c[i] = obj;
        this.d++;
    }

    public void i(long j) {
        int iB = bk0.b(this.b, this.d, j);
        if (iB < 0 || this.c[iB] == ip2.a()) {
            return;
        }
        this.c[iB] = ip2.a();
        this.a = true;
    }

    public void j(int i) {
        if (this.c[i] != ip2.a()) {
            this.c[i] = ip2.a();
            this.a = true;
        }
    }

    public int k() {
        if (this.a) {
            int i = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != ip2.a()) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.a = false;
            this.d = i2;
        }
        return this.d;
    }

    public Object l(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            s75.a("Expected index to be within 0..size()-1, but was ", i);
            return null;
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != ip2.a()) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return this.c[i];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(g(i2));
            sb.append('=');
            Object objL = l(i2);
            if (objL != sb) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public hp2() {
        this(0, 1, null);
    }

    public /* synthetic */ hp2(int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
