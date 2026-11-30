package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qa0 {
    public final il a;
    public final g25 b;
    public final int c;
    public final int d;
    public final long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public long[] m;
    public int[] n;

    public qa0(int i, il ilVar, g25 g25Var) {
        this.a = ilVar;
        int iB = ilVar.b();
        boolean z = true;
        if (iB != 1 && iB != 2) {
            z = false;
        }
        fw3.d(z);
        this.c = d(i, iB == 2 ? 1667497984 : 1651965952);
        this.e = ilVar.a();
        this.b = g25Var;
        this.d = iB == 2 ? d(i, 1650720768) : -1;
        this.l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f = ilVar.e;
    }

    public static int d(int i, int i2) {
        return (((i % 10) + 48) << 8) | ((i / 10) + 48) | i2;
    }

    public void a() {
        this.i++;
    }

    public void b(long j, boolean z) {
        if (this.l == -1) {
            this.l = j;
        }
        if (z) {
            int i = this.k;
            int[] iArrCopyOf = this.n;
            if (i == iArrCopyOf.length) {
                long[] jArr = this.m;
                this.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.n;
                iArrCopyOf = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                this.n = iArrCopyOf;
            }
            long[] jArr2 = this.m;
            int i2 = this.k;
            jArr2[i2] = j;
            iArrCopyOf[i2] = this.j;
            this.k = i2 + 1;
        }
        this.j++;
    }

    public void c() {
        int i;
        this.m = Arrays.copyOf(this.m, this.k);
        this.n = Arrays.copyOf(this.n, this.k);
        if (!k() || this.a.g == 0 || (i = this.k) <= 0) {
            return;
        }
        this.f = i;
    }

    public final long e(int i) {
        return (this.e * ((long) i)) / ((long) this.f);
    }

    public long f() {
        return e(this.i);
    }

    public long g() {
        return e(1);
    }

    public final zd4 h(int i) {
        return new zd4(((long) this.n[i]) * g(), this.m[i]);
    }

    public xd4$a i(long j) {
        if (this.k == 0) {
            return new xd4$a(new zd4(0L, this.l));
        }
        int iG = (int) (j / g());
        int iF = f85.f(this.n, iG, true, true);
        if (this.n[iF] == iG) {
            return new xd4$a(h(iF));
        }
        zd4 zd4VarH = h(iF);
        int i = iF + 1;
        return i < this.m.length ? new xd4$a(zd4VarH, h(i)) : new xd4$a(zd4VarH);
    }

    public boolean j(int i) {
        return this.c == i || this.d == i;
    }

    public boolean k() {
        return (this.c & 1651965952) == 1651965952;
    }

    public boolean l() {
        return Arrays.binarySearch(this.n, this.i) >= 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean m(od1 od1Var) {
        int i = this.h;
        int iD = i - this.b.d(od1Var, i, false);
        this.h = iD;
        boolean z = iD == 0;
        if (z) {
            if (this.g > 0) {
                this.b.b(f(), l() ? 1 : 0, this.g, 0, null);
            }
            a();
        }
        return z;
    }

    public void n(int i) {
        this.g = i;
        this.h = i;
    }

    public void o(long j) {
        if (this.k == 0) {
            this.i = 0;
        } else {
            this.i = this.n[f85.g(this.m, j, true, true)];
        }
    }
}
