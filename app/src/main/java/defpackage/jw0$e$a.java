package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jw0$e$a extends k25$c {
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public final SparseArray Y;
    public final SparseBooleanArray Z;

    public jw0$e$a(jw0$e jw0_e) {
        super(jw0_e);
        this.J = jw0_e.x0;
        this.K = jw0_e.y0;
        this.L = jw0_e.z0;
        this.M = jw0_e.A0;
        this.N = jw0_e.B0;
        this.O = jw0_e.C0;
        this.P = jw0_e.D0;
        this.Q = jw0_e.E0;
        this.R = jw0_e.F0;
        this.S = jw0_e.G0;
        this.T = jw0_e.H0;
        this.U = jw0_e.I0;
        this.V = jw0_e.J0;
        this.W = jw0_e.K0;
        this.X = jw0_e.L0;
        this.Y = o0(jw0$e.b(jw0_e));
        this.Z = jw0$e.c(jw0_e).clone();
    }

    public static /* synthetic */ boolean V(jw0$e$a jw0_e_a) {
        return jw0_e_a.J;
    }

    public static /* synthetic */ boolean W(jw0$e$a jw0_e_a) {
        return jw0_e_a.K;
    }

    public static /* synthetic */ boolean X(jw0$e$a jw0_e_a) {
        return jw0_e_a.L;
    }

    public static /* synthetic */ boolean Y(jw0$e$a jw0_e_a) {
        return jw0_e_a.M;
    }

    public static /* synthetic */ boolean Z(jw0$e$a jw0_e_a) {
        return jw0_e_a.N;
    }

    public static /* synthetic */ boolean a0(jw0$e$a jw0_e_a) {
        return jw0_e_a.O;
    }

    public static /* synthetic */ boolean b0(jw0$e$a jw0_e_a) {
        return jw0_e_a.P;
    }

    public static /* synthetic */ boolean c0(jw0$e$a jw0_e_a) {
        return jw0_e_a.Q;
    }

    public static /* synthetic */ boolean d0(jw0$e$a jw0_e_a) {
        return jw0_e_a.R;
    }

    public static /* synthetic */ boolean e0(jw0$e$a jw0_e_a) {
        return jw0_e_a.S;
    }

    public static /* synthetic */ boolean f0(jw0$e$a jw0_e_a) {
        return jw0_e_a.T;
    }

    public static /* synthetic */ boolean g0(jw0$e$a jw0_e_a) {
        return jw0_e_a.U;
    }

    public static /* synthetic */ boolean h0(jw0$e$a jw0_e_a) {
        return jw0_e_a.V;
    }

    public static /* synthetic */ boolean i0(jw0$e$a jw0_e_a) {
        return jw0_e_a.W;
    }

    public static /* synthetic */ boolean j0(jw0$e$a jw0_e_a) {
        return jw0_e_a.X;
    }

    public static /* synthetic */ SparseArray k0(jw0$e$a jw0_e_a) {
        return jw0_e_a.Y;
    }

    public static /* synthetic */ SparseBooleanArray l0(jw0$e$a jw0_e_a) {
        return jw0_e_a.Z;
    }

    public static SparseArray o0(SparseArray sparseArray) {
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        return sparseArray2;
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25 J() {
        return m0();
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c K(int i) {
        return n0(i);
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c O(Set set) {
        return r0(set);
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c P(int i) {
        return s0(i);
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c Q(j25 j25Var) {
        return t0(j25Var);
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c R(String str) {
        return u0(str);
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c S(String[] strArr) {
        return v0(strArr);
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c T(int i) {
        return w0(i);
    }

    @Override // defpackage.k25$c
    public /* bridge */ /* synthetic */ k25$c U(int i, boolean z) {
        return x0(i, z);
    }

    public jw0$e m0() {
        return new jw0$e(this, null);
    }

    public jw0$e$a n0(int i) {
        super.K(i);
        return this;
    }

    public final void p0() {
        this.J = true;
        this.K = false;
        this.L = true;
        this.M = false;
        this.N = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = true;
        this.T = true;
        this.U = true;
        this.V = false;
        this.W = true;
        this.X = false;
    }

    public jw0$e$a q0(k25 k25Var) {
        super.N(k25Var);
        return this;
    }

    public jw0$e$a r0(Set set) {
        super.O(set);
        return this;
    }

    public jw0$e$a s0(int i) {
        super.P(i);
        return this;
    }

    public jw0$e$a t0(j25 j25Var) {
        super.Q(j25Var);
        return this;
    }

    public jw0$e$a u0(String str) {
        super.R(str);
        return this;
    }

    public jw0$e$a v0(String... strArr) {
        super.S(strArr);
        return this;
    }

    public jw0$e$a w0(int i) {
        super.T(i);
        return this;
    }

    public jw0$e$a x0(int i, boolean z) {
        super.U(i, z);
        return this;
    }

    public jw0$e$a() {
        this.Y = new SparseArray();
        this.Z = new SparseBooleanArray();
        p0();
    }

    public /* synthetic */ jw0$e$a(jw0$e jw0_e, jw0$a jw0_a) {
        this(jw0_e);
    }
}
