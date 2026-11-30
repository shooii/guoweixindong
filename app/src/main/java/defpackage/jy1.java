package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class jy1 {
    public final Context a;
    public final String b;
    public final pa c;
    public final pa$d d;
    public final za e;
    public final Looper f;
    public final int g;
    public final my1 h;
    public final sm4 i;
    public final ny1 j;

    public jy1(Context context, Activity activity, pa paVar, pa$d pa_d, jy1$a jy1_a) {
        ew3.l(context, "Null context is not permitted.");
        ew3.l(paVar, "Api must not be null.");
        ew3.l(jy1_a, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) ew3.l(context.getApplicationContext(), "The provided context did not have an application context.");
        this.a = context2;
        String attributionTag = Build$VERSION.SDK_INT >= 30 ? context.getAttributionTag() : g(context);
        this.b = attributionTag;
        this.c = paVar;
        this.d = pa_d;
        this.f = jy1_a.b;
        za zaVarA = za.a(paVar, pa_d, attributionTag);
        this.e = zaVarA;
        this.h = new ls5(this);
        ny1 ny1VarT = ny1.t(context2);
        this.j = ny1VarT;
        this.g = ny1VarT.k();
        this.i = jy1_a.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            sr5.u(activity, ny1VarT, zaVarA);
        }
        ny1VarT.D(this);
    }

    public cc0$a d() {
        cc0$a cc0_a = new cc0$a();
        cc0_a.d(null);
        cc0_a.c(Collections.EMPTY_SET);
        cc0_a.e(this.a.getClass().getName());
        cc0_a.b(this.a.getPackageName());
        return cc0_a;
    }

    public kw4 e(lw4 lw4Var) {
        return m(2, lw4Var);
    }

    public kw4 f(lw4 lw4Var) {
        return m(0, lw4Var);
    }

    public String g(Context context) {
        return null;
    }

    public final za h() {
        return this.e;
    }

    public String i() {
        return this.b;
    }

    public final int j() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final pa$f k(Looper looper, gs5 gs5Var) {
        cc0 cc0VarA = d().a();
        pa$f pa_fB = ((pa$a) ew3.k(this.c.a())).b(this.a, looper, cc0VarA, this.d, gs5Var, gs5Var);
        String strI = i();
        if (strI != null && (pa_fB instanceof xn)) {
            ((xn) pa_fB).L(strI);
        }
        if (strI == null || !(pa_fB instanceof c53)) {
            return pa_fB;
        }
        ch5.a(pa_fB);
        throw null;
    }

    public final bt5 l(Context context, Handler handler) {
        return new bt5(context, handler, d().a());
    }

    public final kw4 m(int i, lw4 lw4Var) {
        mw4 mw4Var = new mw4();
        this.j.z(this, i, lw4Var, mw4Var, this.i);
        return mw4Var.a();
    }

    public jy1(Context context, pa paVar, pa$d pa_d, jy1$a jy1_a) {
        this(context, null, paVar, pa_d, jy1_a);
    }
}
