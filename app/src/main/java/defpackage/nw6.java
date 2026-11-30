package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class nw6 extends xp2 {
    public static final u72 j = u72.b();
    public static boolean k = true;
    public final en d;
    public final yy6 e;
    public final se7 f;
    public final ue7 g;
    public final cr h = new cr();
    public boolean i;

    public nw6(yz2 yz2Var, en enVar, yy6 yy6Var, se7 se7Var) {
        ew3.l(yz2Var, "MlKitContext can not be null");
        ew3.l(enVar, "BarcodeScannerOptions can not be null");
        this.d = enVar;
        this.e = yy6Var;
        this.f = se7Var;
        this.g = ue7.a(yz2Var.b());
    }

    @Override // defpackage.k03
    public final synchronized void b() {
        this.i = this.e.e();
    }

    @Override // defpackage.k03
    public final synchronized void d() {
        try {
            this.e.zzb();
            k = true;
            x67 x67Var = new x67();
            u67 u67Var = this.i ? u67.TYPE_THICK : u67.TYPE_THIN;
            se7 se7Var = this.f;
            x67Var.e(u67Var);
            j77 j77Var = new j77();
            j77Var.i(v06.c(this.d));
            x67Var.g(j77Var.j());
            se7Var.d(ve7.d(x67Var), w67.ON_DEVICE_BARCODE_CLOSE);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.xp2
    public final /* bridge */ /* synthetic */ Object i(zp2 zp2Var) {
        return l((p92) zp2Var);
    }

    public final /* synthetic */ he7 j(long j2, v67 v67Var, n66 n66Var, n66 n66Var2, p92 p92Var) {
        t57 t57Var;
        j77 j77Var = new j77();
        z57 z57Var = new z57();
        z57Var.c(Long.valueOf(j2));
        z57Var.d(v67Var);
        z57Var.e(Boolean.valueOf(k));
        Boolean bool = Boolean.TRUE;
        z57Var.a(bool);
        z57Var.b(bool);
        j77Var.h(z57Var.f());
        j77Var.i(v06.c(this.d));
        j77Var.e(n66Var.g());
        j77Var.f(n66Var2.g());
        int iE = p92Var.e();
        int iC = j.c(p92Var);
        s57 s57Var = new s57();
        if (iE == -1) {
            t57Var = t57.BITMAP;
        } else if (iE == 35) {
            t57Var = t57.YUV_420_888;
        } else if (iE == 842094169) {
            t57Var = t57.YV12;
        } else if (iE != 16) {
            t57Var = iE != 17 ? t57.UNKNOWN_FORMAT : t57.NV21;
        } else {
            t57Var = t57.NV16;
        }
        s57Var.a(t57Var);
        s57Var.b(Integer.valueOf(iC));
        j77Var.g(s57Var.d());
        x67 x67Var = new x67();
        x67Var.e(this.i ? u67.TYPE_THICK : u67.TYPE_THIN);
        x67Var.g(j77Var.j());
        return ve7.d(x67Var);
    }

    public final /* synthetic */ he7 k(tf6 tf6Var, int i, o57 o57Var) {
        x67 x67Var = new x67();
        x67Var.e(this.i ? u67.TYPE_THICK : u67.TYPE_THIN);
        lf6 lf6Var = new lf6();
        lf6Var.a(Integer.valueOf(i));
        lf6Var.c(tf6Var);
        lf6Var.b(o57Var);
        x67Var.d(lf6Var.e());
        return ve7.d(x67Var);
    }

    public final synchronized List l(p92 p92Var) throws Throwable {
        nw6 nw6Var;
        p92 p92Var2;
        try {
            try {
                cr crVar = this.h;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                crVar.a(p92Var);
                try {
                    List listA = this.e.a(p92Var);
                    nw6Var = this;
                    p92Var2 = p92Var;
                    try {
                        nw6Var.m(v67.NO_ERROR, jElapsedRealtime, p92Var2, listA);
                        k = false;
                        return listA;
                    } catch (zz2 e) {
                        e = e;
                        zz2 zz2Var = e;
                        nw6Var.m(zz2Var.getErrorCode() == 14 ? v67.MODEL_NOT_DOWNLOADED : v67.UNKNOWN_ERROR, jElapsedRealtime, p92Var2, null);
                        throw zz2Var;
                    }
                } catch (zz2 e2) {
                    e = e2;
                    nw6Var = this;
                    p92Var2 = p92Var;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public final void m(v67 v67Var, long j2, p92 p92Var, List list) {
        n66 n66Var = new n66();
        n66 n66Var2 = new n66();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ym ymVar = (ym) it.next();
                n66Var.e(v06.a(ymVar.b()));
                n66Var2.e(v06.b(ymVar.d()));
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.f(new vq6(this, jElapsedRealtime, v67Var, n66Var, n66Var2, p92Var), w67.ON_DEVICE_BARCODE_DETECT);
        nf6 nf6Var = new nf6();
        nf6Var.e(v67Var);
        nf6Var.f(Boolean.valueOf(k));
        nf6Var.g(v06.c(this.d));
        nf6Var.c(n66Var.g());
        nf6Var.d(n66Var2.g());
        yp2.d().execute(new qe7(this.f, w67.AGGREGATED_ON_DEVICE_BARCODE_DETECTION, nf6Var.h(), jElapsedRealtime, new bu6(this)));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g.c(true != this.i ? 24301 : 24302, v67Var.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }
}
