package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class tb6 extends o66 {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected aj6 zzc = aj6.c();

    public static final boolean A(tb6 tb6Var, boolean z) {
        byte bByteValue = ((Byte) tb6Var.E(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zH = uf6.a().b(tb6Var.getClass()).h(tb6Var);
        if (z) {
            tb6Var.E(2, true != zH ? null : tb6Var, null);
        }
        return zH;
    }

    public static tb6 D(tb6 tb6Var, byte[] bArr, int i, int i2, da6 da6Var) throws nc6 {
        if (i2 == 0) {
            return tb6Var;
        }
        tb6 tb6VarN = tb6Var.n();
        try {
            ih6 ih6VarB = uf6.a().b(tb6VarN.getClass());
            ih6VarB.d(tb6VarN, bArr, 0, i2, new z66(da6Var));
            ih6VarB.a(tb6VarN);
            return tb6VarN;
        } catch (nc6 e) {
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof nc6) {
                throw ((nc6) e2.getCause());
            }
            throw new nc6(e2);
        } catch (IndexOutOfBoundsException unused) {
            c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        } catch (ui6 e3) {
            throw e3.zza();
        }
    }

    public static qb6 l(xe6 xe6Var, Object obj, xe6 xe6Var2, zb6 zb6Var, int i, uk6 uk6Var, Class cls) {
        return new qb6(xe6Var, obj, xe6Var2, new ob6(null, i, uk6Var, false, false), cls);
    }

    public static tb6 m(Class cls) {
        Map map = zzb;
        tb6 tb6Var = (tb6) map.get(cls);
        if (tb6Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                tb6Var = (tb6) map.get(cls);
            } catch (ClassNotFoundException e) {
                wk0.a("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (tb6Var != null) {
            return tb6Var;
        }
        tb6 tb6Var2 = (tb6) ((tb6) sj6.j(cls)).E(6, null, null);
        if (tb6Var2 != null) {
            map.put(cls, tb6Var2);
            return tb6Var2;
        }
        mq5.a();
        return null;
    }

    public static tb6 o(tb6 tb6Var, byte[] bArr, da6 da6Var) throws nc6 {
        tb6 tb6VarD = D(tb6Var, bArr, 0, bArr.length, da6Var);
        if (tb6VarD == null || A(tb6VarD, true)) {
            return tb6VarD;
        }
        throw new ui6(tb6VarD).zza();
    }

    public static dc6 p() {
        return ya6.d();
    }

    public static dc6 q(dc6 dc6Var) {
        int size = dc6Var.size();
        return dc6Var.k(size == 0 ? 10 : size + size);
    }

    public static fc6 r() {
        return vb6.d();
    }

    public static hc6 s() {
        return xf6.c();
    }

    public static hc6 t(hc6 hc6Var) {
        int size = hc6Var.size();
        return hc6Var.b(size == 0 ? 10 : size + size);
    }

    public static Object u(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            uy4.a("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            uy4.a("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static Object v(xe6 xe6Var, String str, Object[] objArr) {
        return new ag6(xe6Var, str, objArr);
    }

    public static void y(Class cls, tb6 tb6Var) {
        tb6Var.x();
        zzb.put(cls, tb6Var);
    }

    public final boolean B() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int C(ih6 ih6Var) {
        return uf6.a().b(getClass()).e(this);
    }

    public abstract Object E(int i, Object obj, Object obj2);

    @Override // defpackage.xe6
    public final int a() {
        if (B()) {
            int iC = C(null);
            if (iC >= 0) {
                return iC;
            }
            ih2.a("serialized size must be non-negative, was ", iC);
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iC2 = C(null);
        if (iC2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
            return iC2;
        }
        ih2.a("serialized size must be non-negative, was ", iC2);
        return 0;
    }

    @Override // defpackage.xe6
    public final void b(p96 p96Var) {
        uf6.a().b(getClass()).b(this, s96.L(p96Var));
    }

    @Override // defpackage.xe6
    public final /* synthetic */ ue6 c() {
        return (ib6) E(5, null, null);
    }

    @Override // defpackage.af6
    public final /* synthetic */ xe6 d() {
        return (tb6) E(6, null, null);
    }

    @Override // defpackage.af6
    public final boolean e() {
        return A(this, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return uf6.a().b(getClass()).g(this, (tb6) obj);
    }

    @Override // defpackage.xe6
    public final /* synthetic */ ue6 f() {
        ib6 ib6Var = (ib6) E(5, null, null);
        ib6Var.i(this);
        return ib6Var;
    }

    @Override // defpackage.o66
    public final int g(ih6 ih6Var) {
        if (B()) {
            int iE = ih6Var.e(this);
            if (iE >= 0) {
                return iE;
            }
            ih2.a("serialized size must be non-negative, was ", iE);
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = ih6Var.e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
            return iE2;
        }
        ih2.a("serialized size must be non-negative, was ", iE2);
        return 0;
    }

    public final int hashCode() {
        if (B()) {
            return i();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int i2 = i();
        this.zza = i2;
        return i2;
    }

    public final int i() {
        return uf6.a().b(getClass()).c(this);
    }

    public final ib6 j() {
        return (ib6) E(5, null, null);
    }

    public final ib6 k() {
        ib6 ib6Var = (ib6) E(5, null, null);
        ib6Var.i(this);
        return ib6Var;
    }

    public final tb6 n() {
        return (tb6) E(4, null, null);
    }

    public final String toString() {
        return df6.a(this, super.toString());
    }

    public final void w() {
        uf6.a().b(getClass()).a(this);
        x();
    }

    public final void x() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void z(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }
}
