package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sz6 {
    public static u37 k;
    public static final o67 l = o67.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public final String a;
    public final String b;
    public final ez6 c;
    public final ug4 d;
    public final kw4 e;
    public final kw4 f;
    public final String g;
    public final int h;
    public final Map i = new HashMap();
    public final Map j = new HashMap();

    public sz6(Context context, ug4 ug4Var, ez6 ez6Var, String str) {
        this.a = context.getPackageName();
        this.b = ag0.a(context);
        this.d = ug4Var;
        this.c = ez6Var;
        s07.a();
        this.g = str;
        this.e = yp2.a().b(new mz6(this));
        yp2 yp2VarA = yp2.a();
        ug4Var.getClass();
        this.f = yp2VarA.b(new oz6(ug4Var));
        o67 o67Var = l;
        this.h = o67Var.containsKey(str) ? DynamiteModule.b(context, (String) o67Var.get(str)) : -1;
    }

    public static synchronized u37 d() {
        try {
            u37 u37Var = k;
            if (u37Var != null) {
                return u37Var;
            }
            xm2 xm2VarA = ci0.a(Resources.getSystem().getConfiguration());
            uy6 uy6Var = new uy6();
            for (int i = 0; i < xm2VarA.f(); i++) {
                uy6Var.c(ag0.b(xm2VarA.c(i)));
            }
            u37 u37VarD = uy6Var.d();
            k = u37VarD;
            return u37VarD;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ String a() {
        return fk2.a().b(this.g);
    }

    public final /* synthetic */ void b(cz6 cz6Var, bq6 bq6Var, String str) {
        cz6Var.a(bq6Var);
        String strE = cz6Var.e();
        aw6 aw6Var = new aw6();
        aw6Var.b(this.a);
        aw6Var.c(this.b);
        aw6Var.h(d());
        aw6Var.g(Boolean.TRUE);
        aw6Var.l(strE);
        aw6Var.j(str);
        aw6Var.i(this.f.l() ? (String) this.f.i() : this.d.a());
        aw6Var.d(10);
        aw6Var.k(Integer.valueOf(this.h));
        cz6Var.c(aw6Var);
        this.c.a(cz6Var);
    }

    public final void c(m07 m07Var, bq6 bq6Var) {
        oo6 oo6Var;
        gp6 gp6Var;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.i.get(bq6Var) != null && jElapsedRealtime - ((Long) this.i.get(bq6Var)).longValue() <= 30000) {
            return;
        }
        this.i.put(bq6Var, Long.valueOf(jElapsedRealtime));
        int i = m07Var.a;
        int i2 = m07Var.b;
        int i3 = m07Var.c;
        int i4 = m07Var.d;
        int i5 = m07Var.e;
        long j = m07Var.f;
        int i6 = m07Var.g;
        dp6 dp6Var = new dp6();
        if (i == -1) {
            oo6Var = oo6.BITMAP;
        } else if (i == 35) {
            oo6Var = oo6.YUV_420_888;
        } else if (i == 842094169) {
            oo6Var = oo6.YV12;
        } else if (i != 16) {
            oo6Var = i != 17 ? oo6.UNKNOWN_FORMAT : oo6.NV21;
        } else {
            oo6Var = oo6.NV16;
        }
        dp6Var.d(oo6Var);
        if (i2 == 1) {
            gp6Var = gp6.BITMAP;
        } else if (i2 == 2) {
            gp6Var = gp6.BYTEARRAY;
        } else if (i2 != 3) {
            gp6Var = i2 != 4 ? gp6.ANDROID_MEDIA_IMAGE : gp6.FILEPATH;
        } else {
            gp6Var = gp6.BYTEBUFFER;
        }
        dp6Var.f(gp6Var);
        dp6Var.c(Integer.valueOf(i3));
        dp6Var.e(Integer.valueOf(i4));
        dp6Var.g(Integer.valueOf(i5));
        dp6Var.b(Long.valueOf(j));
        dp6Var.h(Integer.valueOf(i6));
        mp6 mp6VarJ = dp6Var.j();
        eq6 eq6Var = new eq6();
        eq6Var.d(mp6VarJ);
        yp2.d().execute(new qz6(this, uz6.d(eq6Var), bq6Var, this.e.l() ? (String) this.e.i() : fk2.a().b(this.g)));
    }
}
