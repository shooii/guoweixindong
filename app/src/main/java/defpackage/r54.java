package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bumptech.glide.a;
import com.bumptech.glide.c;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class r54 extends fo implements Cloneable {
    public static final f64 O = (f64) ((f64) ((f64) new f64().f(g21.c)).W(mx3.LOW)).e0(true);
    public final Context A;
    public final x54 B;
    public final Class C;
    public final a D;
    public final c E;
    public f35 F;
    public Object G;
    public List H;
    public r54 I;
    public r54 J;
    public Float K;
    public boolean L = true;
    public boolean M;
    public boolean N;

    public r54(a aVar, x54 x54Var, Class cls, Context context) {
        this.D = aVar;
        this.B = x54Var;
        this.C = cls;
        this.A = context;
        this.F = x54Var.o(cls);
        this.E = aVar.i();
        u0(x54Var.m());
        n0(x54Var.n());
    }

    public r54 A0(Bitmap bitmap) {
        return F0(bitmap).n0(f64.n0(g21.b));
    }

    public r54 B0(File file) {
        return F0(file);
    }

    public r54 C0(Integer num) {
        return o0(F0(num));
    }

    public r54 D0(Object obj) {
        return F0(obj);
    }

    public r54 E0(String str) {
        return F0(str);
    }

    public final r54 F0(Object obj) {
        if (C()) {
            return s0().F0(obj);
        }
        this.G = obj;
        this.M = true;
        return (r54) a0();
    }

    public final q54 G0(Object obj, dw4 dw4Var, w54 w54Var, fo foVar, s54 s54Var, f35 f35Var, mx3 mx3Var, int i, int i2, Executor executor) {
        Context context = this.A;
        c cVar = this.E;
        return ri4.x(context, cVar, obj, this.G, this.C, foVar, i, i2, mx3Var, dw4Var, w54Var, this.H, s54Var, cVar.f(), f35Var.b(), executor);
    }

    public r54 H0(r54 r54Var) {
        if (C()) {
            return s0().H0(r54Var);
        }
        this.I = r54Var;
        return (r54) a0();
    }

    @Override // defpackage.fo
    public /* bridge */ /* synthetic */ fo a(fo foVar) {
        return n0(foVar);
    }

    @Override // defpackage.fo
    public /* bridge */ /* synthetic */ Object clone() {
        return s0();
    }

    @Override // defpackage.fo
    public /* bridge */ /* synthetic */ fo d() {
        return s0();
    }

    @Override // defpackage.fo
    public boolean equals(Object obj) {
        if (obj instanceof r54) {
            r54 r54Var = (r54) obj;
            if (super.equals(r54Var) && Objects.equals(this.C, r54Var.C) && this.F.equals(r54Var.F) && Objects.equals(this.G, r54Var.G) && Objects.equals(this.H, r54Var.H) && Objects.equals(this.I, r54Var.I) && Objects.equals(this.J, r54Var.J) && Objects.equals(this.K, r54Var.K) && this.L == r54Var.L && this.M == r54Var.M) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fo
    public int hashCode() {
        return b85.p(this.M, b85.p(this.L, b85.o(this.K, b85.o(this.J, b85.o(this.I, b85.o(this.H, b85.o(this.G, b85.o(this.F, b85.o(this.C, super.hashCode())))))))));
    }

    public r54 m0(w54 w54Var) {
        if (C()) {
            return s0().m0(w54Var);
        }
        if (w54Var != null) {
            List arrayList = this.H;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.H = arrayList;
            }
            arrayList.add(w54Var);
        }
        return (r54) a0();
    }

    public r54 n0(fo foVar) {
        cw3.d(foVar);
        return (r54) super.a(foVar);
    }

    public final r54 o0(r54 r54Var) {
        return (r54) ((r54) r54Var.f0(this.A.getTheme())).c0(t9.c(this.A));
    }

    public final q54 p0(dw4 dw4Var, w54 w54Var, fo foVar, Executor executor) {
        return q0(new Object(), dw4Var, w54Var, null, this.F, foVar.u(), foVar.r(), foVar.q(), foVar, executor);
    }

    public final q54 q0(Object obj, dw4 dw4Var, w54 w54Var, s54 s54Var, f35 f35Var, mx3 mx3Var, int i, int i2, fo foVar, Executor executor) {
        f91 f91Var;
        if (this.J != null) {
            f91Var = new f91(obj, s54Var);
            s54Var = f91Var;
        } else {
            f91Var = null;
        }
        q54 q54VarR0 = r0(obj, dw4Var, w54Var, s54Var, f35Var, mx3Var, i, i2, foVar, executor);
        if (f91Var == null) {
            return q54VarR0;
        }
        int iR = this.J.r();
        int iQ = this.J.q();
        if (b85.t(i, i2) && !this.J.L()) {
            iR = foVar.r();
            iQ = foVar.q();
        }
        int i3 = iQ;
        r54 r54Var = this.J;
        f91 f91Var2 = f91Var;
        f91Var2.n(q54VarR0, r54Var.q0(obj, dw4Var, w54Var, f91Var2, r54Var.F, r54Var.u(), iR, i3, this.J, executor));
        return f91Var2;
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
    public final q54 r0(Object obj, dw4 dw4Var, w54 w54Var, s54 s54Var, f35 f35Var, mx3 mx3Var, int i, int i2, fo foVar, Executor executor) {
        r54 r54Var = this.I;
        if (r54Var == null) {
            if (this.K == null) {
                return G0(obj, dw4Var, w54Var, foVar, s54Var, f35Var, mx3Var, i, i2, executor);
            }
            az4 az4Var = new az4(obj, s54Var);
            az4Var.m(G0(obj, dw4Var, w54Var, foVar, az4Var, f35Var, mx3Var, i, i2, executor), G0(obj, dw4Var, w54Var, foVar.d().d0(this.K.floatValue()), az4Var, f35Var, t0(mx3Var), i, i2, executor));
            return az4Var;
        }
        if (this.N) {
            uk5.a("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            return null;
        }
        f35 f35Var2 = r54Var.L ? f35Var : r54Var.F;
        mx3 mx3VarU = r54Var.E() ? this.I.u() : t0(mx3Var);
        int iR = this.I.r();
        int iQ = this.I.q();
        if (b85.t(i, i2) && !this.I.L()) {
            iR = foVar.r();
            iQ = foVar.q();
        }
        az4 az4Var2 = new az4(obj, s54Var);
        q54 q54VarG0 = G0(obj, dw4Var, w54Var, foVar, az4Var2, f35Var, mx3Var, i, i2, executor);
        this.N = true;
        r54 r54Var2 = this.I;
        q54 q54VarQ0 = r54Var2.q0(obj, dw4Var, w54Var, az4Var2, f35Var2, mx3VarU, iR, iQ, r54Var2, executor);
        this.N = false;
        az4Var2.m(q54VarG0, q54VarQ0);
        return az4Var2;
    }

    public r54 s0() {
        r54 r54Var = (r54) super.d();
        r54Var.F = r54Var.F.a();
        if (r54Var.H != null) {
            r54Var.H = new ArrayList(r54Var.H);
        }
        r54 r54Var2 = r54Var.I;
        if (r54Var2 != null) {
            r54Var.I = r54Var2.s0();
        }
        r54 r54Var3 = r54Var.J;
        if (r54Var3 != null) {
            r54Var.J = r54Var3.s0();
        }
        return r54Var;
    }

    public final mx3 t0(mx3 mx3Var) {
        int i = r54$a.b[mx3Var.ordinal()];
        if (i == 1) {
            return mx3.NORMAL;
        }
        if (i == 2) {
            return mx3.HIGH;
        }
        if (i == 3 || i == 4) {
            return mx3.IMMEDIATE;
        }
        yt.a("unknown priority: ", u());
        return null;
    }

    public final void u0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ch5.a(it.next());
            m0(null);
        }
    }

    public dw4 v0(dw4 dw4Var) {
        return x0(dw4Var, null, ka1.b());
    }

    public final dw4 w0(dw4 dw4Var, w54 w54Var, fo foVar, Executor executor) {
        cw3.d(dw4Var);
        if (!this.M) {
            xm5.a("You must call #load() before calling #into()");
            return null;
        }
        q54 q54VarP0 = p0(dw4Var, w54Var, foVar, executor);
        q54 request = dw4Var.getRequest();
        if (q54VarP0.h(request) && !z0(foVar, request)) {
            if (!((q54) cw3.d(request)).isRunning()) {
                request.begin();
            }
            return dw4Var;
        }
        this.B.l(dw4Var);
        dw4Var.e(q54VarP0);
        this.B.y(dw4Var, q54VarP0);
        return dw4Var;
    }

    public dw4 x0(dw4 dw4Var, w54 w54Var, Executor executor) {
        return w0(dw4Var, w54Var, this, executor);
    }

    public ec5 y0(ImageView imageView) {
        fo foVarN;
        b85.a();
        cw3.d(imageView);
        if (!K() && I() && imageView.getScaleType() != null) {
            switch (r54$a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    foVarN = d().N();
                    break;
                case 2:
                    foVarN = d().O();
                    break;
                case 3:
                case 4:
                case 5:
                    foVarN = d().P();
                    break;
                case 6:
                    foVarN = d().O();
                    break;
                default:
                    foVarN = this;
                    break;
            }
        } else {
            foVarN = this;
        }
        return (ec5) w0(this.E.a(imageView, this.C), null, foVarN, ka1.b());
    }

    public final boolean z0(fo foVar, q54 q54Var) {
        return !foVar.D() && q54Var.g();
    }
}
