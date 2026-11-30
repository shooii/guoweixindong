package defpackage;

import android.content.res.Resources$Theme;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class fo implements Cloneable {
    public int a;
    public Drawable e;
    public int f;
    public Drawable g;
    public int h;
    public boolean m;
    public Drawable o;
    public int p;
    public boolean t;
    public Resources$Theme u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean z;
    public float b = 1.0f;
    public g21 c = g21.e;
    public mx3 d = mx3.NORMAL;
    public boolean i = true;
    public int j = -1;
    public int k = -1;
    public fi2 l = y71.c();
    public boolean n = true;
    public jn3 q = new jn3();
    public Map r = new vv();
    public Class s = Object.class;
    public boolean y = true;

    public static boolean H(int i, int i2) {
        return (i & i2) != 0;
    }

    public final boolean A() {
        return this.z;
    }

    public final boolean B() {
        return this.w;
    }

    public final boolean C() {
        return this.v;
    }

    public final boolean D() {
        return this.i;
    }

    public final boolean E() {
        return G(8);
    }

    public boolean F() {
        return this.y;
    }

    public final boolean G(int i) {
        return H(this.a, i);
    }

    public final boolean I() {
        return this.n;
    }

    public final boolean J() {
        return this.m;
    }

    public final boolean K() {
        return G(2048);
    }

    public final boolean L() {
        return b85.t(this.k, this.j);
    }

    public fo M() {
        this.t = true;
        return Z();
    }

    public fo N() {
        return R(k31.e, new i90());
    }

    public fo O() {
        return Q(k31.d, new k90());
    }

    public fo P() {
        return Q(k31.c, new vp1());
    }

    public final fo Q(k31 k31Var, u25 u25Var) {
        return Y(k31Var, u25Var, false);
    }

    public final fo R(k31 k31Var, u25 u25Var) {
        if (this.v) {
            return d().R(k31Var, u25Var);
        }
        g(k31Var);
        return i0(u25Var, false);
    }

    public fo U(int i, int i2) {
        if (this.v) {
            return d().U(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        return a0();
    }

    public fo V(int i) {
        if (this.v) {
            return d().V(i);
        }
        this.h = i;
        int i2 = this.a | 128;
        this.g = null;
        this.a = i2 & (-65);
        return a0();
    }

    public fo W(mx3 mx3Var) {
        if (this.v) {
            return d().W(mx3Var);
        }
        this.d = (mx3) cw3.d(mx3Var);
        this.a |= 8;
        return a0();
    }

    public fo X(cn3 cn3Var) {
        if (this.v) {
            return d().X(cn3Var);
        }
        this.q.e(cn3Var);
        return a0();
    }

    public final fo Y(k31 k31Var, u25 u25Var, boolean z) {
        fo foVarG0 = z ? g0(k31Var, u25Var) : R(k31Var, u25Var);
        foVarG0.y = true;
        return foVarG0;
    }

    public fo a(fo foVar) {
        if (this.v) {
            return d().a(foVar);
        }
        if (H(foVar.a, 2)) {
            this.b = foVar.b;
        }
        if (H(foVar.a, 262144)) {
            this.w = foVar.w;
        }
        if (H(foVar.a, 1048576)) {
            this.z = foVar.z;
        }
        if (H(foVar.a, 4)) {
            this.c = foVar.c;
        }
        if (H(foVar.a, 8)) {
            this.d = foVar.d;
        }
        if (H(foVar.a, 16)) {
            this.e = foVar.e;
            this.f = 0;
            this.a &= -33;
        }
        if (H(foVar.a, 32)) {
            this.f = foVar.f;
            this.e = null;
            this.a &= -17;
        }
        if (H(foVar.a, 64)) {
            this.g = foVar.g;
            this.h = 0;
            this.a &= -129;
        }
        if (H(foVar.a, 128)) {
            this.h = foVar.h;
            this.g = null;
            this.a &= -65;
        }
        if (H(foVar.a, 256)) {
            this.i = foVar.i;
        }
        if (H(foVar.a, 512)) {
            this.k = foVar.k;
            this.j = foVar.j;
        }
        if (H(foVar.a, DataUtil.SIZE_1K)) {
            this.l = foVar.l;
        }
        if (H(foVar.a, 4096)) {
            this.s = foVar.s;
        }
        if (H(foVar.a, 8192)) {
            this.o = foVar.o;
            this.p = 0;
            this.a &= -16385;
        }
        if (H(foVar.a, 16384)) {
            this.p = foVar.p;
            this.o = null;
            this.a &= -8193;
        }
        if (H(foVar.a, 32768)) {
            this.u = foVar.u;
        }
        if (H(foVar.a, DataUtil.SIZE_64K)) {
            this.n = foVar.n;
        }
        if (H(foVar.a, 131072)) {
            this.m = foVar.m;
        }
        if (H(foVar.a, 2048)) {
            this.r.putAll(foVar.r);
            this.y = foVar.y;
        }
        if (H(foVar.a, 524288)) {
            this.x = foVar.x;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.a;
            this.m = false;
            this.a = i & (-133121);
            this.y = true;
        }
        this.a |= foVar.a;
        this.q.d(foVar.q);
        return a0();
    }

    public final fo a0() {
        if (!this.t) {
            return Z();
        }
        uk5.a("You cannot modify locked T, consider clone()");
        return null;
    }

    public fo b() {
        if (!this.t || this.v) {
            this.v = true;
            return M();
        }
        uk5.a("You cannot auto lock an already locked options object, try clone() first");
        return null;
    }

    public fo b0(cn3 cn3Var, Object obj) {
        if (this.v) {
            return d().b0(cn3Var, obj);
        }
        cw3.d(cn3Var);
        cw3.d(obj);
        this.q.f(cn3Var, obj);
        return a0();
    }

    public fo c() {
        return g0(k31.d, new sa0());
    }

    public fo c0(fi2 fi2Var) {
        if (this.v) {
            return d().c0(fi2Var);
        }
        this.l = (fi2) cw3.d(fi2Var);
        this.a |= DataUtil.SIZE_1K;
        return a0();
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return d();
    }

    public fo d() {
        try {
            fo foVar = (fo) super.clone();
            jn3 jn3Var = new jn3();
            foVar.q = jn3Var;
            jn3Var.d(this.q);
            vv vvVar = new vv();
            foVar.r = vvVar;
            vvVar.putAll(this.r);
            foVar.t = false;
            foVar.v = false;
            return foVar;
        } catch (CloneNotSupportedException e) {
            t42.a(e);
            return null;
        }
    }

    public fo d0(float f) {
        if (this.v) {
            return d().d0(f);
        }
        if (f < BitmapDescriptorFactory.HUE_RED || f > 1.0f) {
            xm5.a("sizeMultiplier must be between 0 and 1");
            return null;
        }
        this.b = f;
        this.a |= 2;
        return a0();
    }

    public fo e(Class cls) {
        if (this.v) {
            return d().e(cls);
        }
        this.s = (Class) cw3.d(cls);
        this.a |= 4096;
        return a0();
    }

    public fo e0(boolean z) {
        if (this.v) {
            return d().e0(true);
        }
        this.i = !z;
        this.a |= 256;
        return a0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof fo) {
            fo foVar = (fo) obj;
            if (Float.compare(foVar.b, this.b) == 0 && this.f == foVar.f && b85.c(this.e, foVar.e) && this.h == foVar.h && b85.c(this.g, foVar.g) && this.p == foVar.p && b85.c(this.o, foVar.o) && this.i == foVar.i && this.j == foVar.j && this.k == foVar.k && this.m == foVar.m && this.n == foVar.n && this.w == foVar.w && this.x == foVar.x && this.c.equals(foVar.c) && this.d == foVar.d && this.q.equals(foVar.q) && this.r.equals(foVar.r) && this.s.equals(foVar.s) && b85.c(this.l, foVar.l) && b85.c(this.u, foVar.u)) {
                return true;
            }
        }
        return false;
    }

    public fo f(g21 g21Var) {
        if (this.v) {
            return d().f(g21Var);
        }
        this.c = (g21) cw3.d(g21Var);
        this.a |= 4;
        return a0();
    }

    public fo f0(Resources$Theme resources$Theme) {
        if (this.v) {
            return d().f0(resources$Theme);
        }
        this.u = resources$Theme;
        int i = this.a;
        if (resources$Theme != null) {
            this.a = i | 32768;
            return b0(c74.b, resources$Theme);
        }
        this.a = (-32769) & i;
        return X(c74.b);
    }

    public fo g(k31 k31Var) {
        return b0(k31.h, cw3.d(k31Var));
    }

    public final fo g0(k31 k31Var, u25 u25Var) {
        if (this.v) {
            return d().g0(k31Var, u25Var);
        }
        g(k31Var);
        return h0(u25Var);
    }

    public fo h(int i) {
        if (this.v) {
            return d().h(i);
        }
        this.f = i;
        int i2 = this.a | 32;
        this.e = null;
        this.a = i2 & (-17);
        return a0();
    }

    public fo h0(u25 u25Var) {
        return i0(u25Var, true);
    }

    public int hashCode() {
        return b85.o(this.u, b85.o(this.l, b85.o(this.s, b85.o(this.r, b85.o(this.q, b85.o(this.d, b85.o(this.c, b85.p(this.x, b85.p(this.w, b85.p(this.n, b85.p(this.m, b85.n(this.k, b85.n(this.j, b85.p(this.i, b85.o(this.o, b85.n(this.p, b85.o(this.g, b85.n(this.h, b85.o(this.e, b85.n(this.f, b85.k(this.b)))))))))))))))))))));
    }

    public fo i(long j) {
        return b0(h95.d, Long.valueOf(j));
    }

    public fo i0(u25 u25Var, boolean z) {
        if (this.v) {
            return d().i0(u25Var, z);
        }
        s31 s31Var = new s31(u25Var, z);
        j0(Bitmap.class, u25Var, z);
        j0(Drawable.class, s31Var, z);
        j0(BitmapDrawable.class, s31Var.c(), z);
        j0(lx1.class, new px1(u25Var), z);
        return a0();
    }

    public final g21 j() {
        return this.c;
    }

    public fo j0(Class cls, u25 u25Var, boolean z) {
        if (this.v) {
            return d().j0(cls, u25Var, z);
        }
        cw3.d(cls);
        cw3.d(u25Var);
        this.r.put(cls, u25Var);
        int i = this.a;
        this.n = true;
        this.a = 67584 | i;
        this.y = false;
        if (z) {
            this.a = i | 198656;
            this.m = true;
        }
        return a0();
    }

    public final int k() {
        return this.f;
    }

    public fo k0(u25... u25VarArr) {
        if (u25VarArr.length > 1) {
            return i0(new z23(u25VarArr), true);
        }
        return u25VarArr.length == 1 ? h0(u25VarArr[0]) : a0();
    }

    public final Drawable l() {
        return this.e;
    }

    public fo l0(boolean z) {
        if (this.v) {
            return d().l0(z);
        }
        this.z = z;
        this.a |= 1048576;
        return a0();
    }

    public final Drawable m() {
        return this.o;
    }

    public final int n() {
        return this.p;
    }

    public final boolean o() {
        return this.x;
    }

    public final jn3 p() {
        return this.q;
    }

    public final int q() {
        return this.j;
    }

    public final int r() {
        return this.k;
    }

    public final Drawable s() {
        return this.g;
    }

    public final int t() {
        return this.h;
    }

    public final mx3 u() {
        return this.d;
    }

    public final Class v() {
        return this.s;
    }

    public final fi2 w() {
        return this.l;
    }

    public final float x() {
        return this.b;
    }

    public final Resources$Theme y() {
        return this.u;
    }

    public final Map z() {
        return this.r;
    }

    public final fo Z() {
        return this;
    }
}
