package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iz1$a {
    public final g25 a;
    public long b;
    public boolean c;
    public int d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;
    public long l;
    public boolean m;

    public iz1$a(g25 g25Var) {
        this.a = g25Var;
    }

    public static boolean b(int i) {
        return (32 <= i && i <= 35) || i == 39;
    }

    public static boolean c(int i) {
        return i < 32 || i == 40;
    }

    public void a(long j, int i, boolean z) {
        if (this.j && this.g) {
            this.m = this.c;
            this.j = false;
        } else if (this.h || this.g) {
            if (z && this.i) {
                d(i + ((int) (j - this.b)));
            }
            this.k = this.b;
            this.l = this.e;
            this.m = this.c;
            this.i = true;
        }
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
    public final void d(int i) {
        long j = this.l;
        if (j != -9223372036854775807L) {
            long j2 = this.b;
            long j3 = this.k;
            if (j2 == j3) {
                return;
            }
            int i2 = (int) (j2 - j3);
            this.a.b(j, this.m ? 1 : 0, i2, i, null);
        }
    }

    public void e(byte[] bArr, int i, int i2) {
        if (this.f) {
            int i3 = this.d;
            int i4 = (i + 2) - i3;
            if (i4 >= i2) {
                this.d = i3 + (i2 - i);
            } else {
                this.g = (bArr[i4] & 128) != 0;
                this.f = false;
            }
        }
    }

    public void f() {
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
    }

    public void g(long j, int i, int i2, long j2, boolean z) {
        this.g = false;
        this.h = false;
        this.e = j2;
        this.d = 0;
        this.b = j;
        if (!c(i2)) {
            if (this.i && !this.j) {
                if (z) {
                    d(i);
                }
                this.i = false;
            }
            if (b(i2)) {
                this.h = !this.j;
                this.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        this.c = z2;
        this.f = z2 || i2 <= 9;
    }
}
