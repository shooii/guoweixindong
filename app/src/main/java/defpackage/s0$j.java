package defpackage;

import com.umeng.analytics.pro.bv;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s0$j extends s0$b {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new s0$j$a());
            }
            try {
                c = unsafe.objectFieldOffset(s0.class.getDeclaredField(bv.aF));
                b = unsafe.objectFieldOffset(s0.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(s0.class.getDeclaredField(bv.av));
                e = unsafe.objectFieldOffset(s0$k.class.getDeclaredField(bv.av));
                f = unsafe.objectFieldOffset(s0$k.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                t42.a(e2);
            }
        } catch (PrivilegedActionException e3) {
            uy4.a("Could not initialize intrinsics", e3.getCause());
        }
    }

    public s0$j() {
        super(null);
    }

    @Override // defpackage.s0$b
    public boolean a(s0 s0Var, s0$e s0_e, s0$e s0_e2) {
        return t0.a(a, s0Var, b, s0_e, s0_e2);
    }

    @Override // defpackage.s0$b
    public boolean b(s0 s0Var, Object obj, Object obj2) {
        return t0.a(a, s0Var, d, obj, obj2);
    }

    @Override // defpackage.s0$b
    public boolean c(s0 s0Var, s0$k s0_k, s0$k s0_k2) {
        return t0.a(a, s0Var, c, s0_k, s0_k2);
    }

    @Override // defpackage.s0$b
    public s0$e d(s0 s0Var, s0$e s0_e) {
        s0$e s0_eF;
        do {
            s0_eF = s0.f(s0Var);
            if (s0_e == s0_eF) {
                break;
            }
        } while (!a(s0Var, s0_eF, s0_e));
        return s0_eF;
    }

    @Override // defpackage.s0$b
    public s0$k e(s0 s0Var, s0$k s0_k) {
        s0$k s0_kH;
        do {
            s0_kH = s0.h(s0Var);
            if (s0_k == s0_kH) {
                break;
            }
        } while (!c(s0Var, s0_kH, s0_k));
        return s0_kH;
    }

    @Override // defpackage.s0$b
    public void f(s0$k s0_k, s0$k s0_k2) {
        a.putObject(s0_k, f, s0_k2);
    }

    @Override // defpackage.s0$b
    public void g(s0$k s0_k, Thread thread) {
        a.putObject(s0_k, e, thread);
    }

    public /* synthetic */ s0$j(s0$a s0_a) {
        this();
    }
}
