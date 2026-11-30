package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class se7 {
    public static v66 k;
    public static final b76 l = b76.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public final String a;
    public final String b;
    public final ie7 c;
    public final ug4 d;
    public final kw4 e;
    public final kw4 f;
    public final String g;
    public final int h;
    public final Map i = new HashMap();
    public final Map j = new HashMap();

    public se7(Context context, ug4 ug4Var, ie7 ie7Var, String str) {
        this.a = context.getPackageName();
        this.b = ag0.a(context);
        this.d = ug4Var;
        this.c = ie7Var;
        lf7.a();
        this.g = str;
        this.e = yp2.a().b(new oe7(this));
        yp2 yp2VarA = yp2.a();
        Objects.requireNonNull(ug4Var);
        this.f = yp2VarA.b(new pe7(ug4Var));
        b76 b76Var = l;
        this.h = b76Var.containsKey(str) ? DynamiteModule.b(context, (String) b76Var.get(str)) : -1;
    }

    public static long a(List list, double d) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    public static synchronized v66 i() {
        try {
            v66 v66Var = k;
            if (v66Var != null) {
                return v66Var;
            }
            xm2 xm2VarA = ci0.a(Resources.getSystem().getConfiguration());
            n66 n66Var = new n66();
            for (int i = 0; i < xm2VarA.f(); i++) {
                n66Var.e(ag0.b(xm2VarA.c(i)));
            }
            v66 v66VarG = n66Var.g();
            k = v66VarG;
            return v66VarG;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ String b() {
        return fk2.a().b(this.g);
    }

    public final /* synthetic */ void c(he7 he7Var, w67 w67Var, String str) {
        he7Var.a(w67Var);
        String strO = he7Var.o();
        vc7 vc7Var = new vc7();
        vc7Var.b(this.a);
        vc7Var.c(this.b);
        vc7Var.h(i());
        vc7Var.g(Boolean.TRUE);
        vc7Var.l(strO);
        vc7Var.j(str);
        vc7Var.i(this.f.l() ? (String) this.f.i() : this.d.a());
        vc7Var.d(10);
        vc7Var.k(Integer.valueOf(this.h));
        he7Var.c(vc7Var);
        this.c.a(he7Var);
    }

    public final void d(he7 he7Var, w67 w67Var) {
        e(he7Var, w67Var, j());
    }

    public final void e(he7 he7Var, w67 w67Var, String str) {
        yp2.d().execute(new me7(this, he7Var, w67Var, str));
    }

    public final void f(re7 re7Var, w67 w67Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(w67Var, jElapsedRealtime, 30L)) {
            this.i.put(w67Var, Long.valueOf(jElapsedRealtime));
            e(re7Var.zza(), w67Var, j());
        }
    }

    public final /* synthetic */ void g(w67 w67Var, bu6 bu6Var) {
        o76 o76Var = (o76) this.j.get(w67Var);
        if (o76Var != null) {
            for (Object obj : o76Var.zzw()) {
                ArrayList arrayList = new ArrayList(o76Var.zze(obj));
                Collections.sort(arrayList);
                m57 m57Var = new m57();
                int size = arrayList.size();
                int i = 0;
                long jLongValue = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    jLongValue += ((Long) obj2).longValue();
                }
                m57Var.a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                m57Var.c(Long.valueOf(a(arrayList, 100.0d)));
                m57Var.f(Long.valueOf(a(arrayList, 75.0d)));
                m57Var.d(Long.valueOf(a(arrayList, 50.0d)));
                m57Var.b(Long.valueOf(a(arrayList, 25.0d)));
                m57Var.e(Long.valueOf(a(arrayList, 0.0d)));
                e(bu6Var.a(obj, arrayList.size(), m57Var.g()), w67Var, j());
            }
            this.j.remove(w67Var);
        }
    }

    public final /* synthetic */ void h(w67 w67Var, Object obj, long j, bu6 bu6Var) {
        if (!this.j.containsKey(w67Var)) {
            this.j.put(w67Var, v36.zzz());
        }
        ((o76) this.j.get(w67Var)).zzt(obj, Long.valueOf(j));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(w67Var, jElapsedRealtime, 30L)) {
            this.i.put(w67Var, Long.valueOf(jElapsedRealtime));
            yp2.d().execute(new ne7(this, w67Var, bu6Var));
        }
    }

    public final String j() {
        if (this.e.l()) {
            return (String) this.e.i();
        }
        return fk2.a().b(this.g);
    }

    public final boolean k(w67 w67Var, long j, long j2) {
        return this.i.get(w67Var) == null || j - ((Long) this.i.get(w67Var)).longValue() > 30000;
    }
}
