package com.amap.api.col.s;

import android.os.SystemClock;
import android.text.TextUtils;
import java.net.URL;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dj$f {
    long a = 0;
    long b = 0;
    dj$c c = new dj$c();
    dj$a d;
    dj$c e;
    String f;
    URL g;
    final /* synthetic */ dj h;

    public dj$f(dj djVar) {
        this.h = djVar;
    }

    public final void a(int i) {
        "----errorcode-----".concat(String.valueOf(i));
        dj.a();
        try {
            this.c.f = SystemClock.elapsedRealtime() - this.a;
            dj$c dj_c = this.c;
            dj_c.m = i;
            if (dj_c.b.e()) {
                bs.a(false, this.c.e);
            }
            boolean zA = dj.a(this.h, this.c.e);
            if (zA) {
                if (dj.b(this.h) && !TextUtils.isEmpty(dj.a(this.h)) && this.c.b.b()) {
                    bs.c();
                }
                if (this.c.b.c()) {
                    bs.a(this.c.b.c(), this.c.e);
                }
                bs.c(this.e);
                bs.a(false, this.d);
                bs.b(this.c);
            }
            bs.a(this.g.toString(), this.c.b.c(), true, zA);
            this.c.toString();
            dj.a();
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        this.c.i = SystemClock.elapsedRealtime() - this.b;
    }

    public final void c() {
        this.c.j = SystemClock.elapsedRealtime() - this.b;
    }

    public final void d() {
        dj$c dj_cA = this.c.a();
        if (this.c.f > bs.e) {
            dj_cA.m = 1;
        }
        bs.a(dj_cA);
    }

    public final void b(int i) {
        this.c.n = i;
    }

    public final void a() {
        this.c.h = SystemClock.elapsedRealtime() - this.b;
    }

    public final void a(dn dnVar) {
        dj$c dj_cA;
        try {
            this.c.f = SystemClock.elapsedRealtime() - this.a;
            if (dnVar != null) {
                dnVar.f = this.c.b.c();
            }
            if (this.c.b.b()) {
                dj$c dj_c = this.c;
                if (dj_c.f > 10000) {
                    bs.a(false, dj_c.e);
                }
            }
            if (this.c.b.d()) {
                bs.a(false, this.f);
            }
            boolean zA = dj.a(this.h, this.c.e);
            if (zA) {
                bs.c(this.c);
                bs.a(true, this.d);
                dj$c dj_c2 = this.c;
                if (dj_c2.f > bs.e && (dj_cA = dj_c2.a()) != null) {
                    dj_cA.m = 1;
                    bs.b(dj_cA);
                    dj_cA.toString();
                    dj.a();
                }
            }
            bs.a(this.g.toString(), this.c.b.c(), false, zA);
            this.c.toString();
            dj.a();
        } catch (Throwable unused) {
        }
    }

    public final void a(dm dmVar, URL url) {
        this.g = url;
        this.c.d = url.getPath();
        this.c.e = url.getHost();
        if (!TextUtils.isEmpty(dj.a(this.h)) && dmVar.t().b()) {
            dj$c dj_c = this.c;
            dj_c.c = dj_c.e.replace("[", "").replace("]", "");
            this.c.e = dj.a(this.h);
        }
        if (dmVar.t().b()) {
            dmVar.d(this.c.e);
        }
        if (dmVar.t().d()) {
            this.f = dmVar.w();
        }
    }

    public final void a(long j) {
        this.c.l = new DecimalFormat("0.00").format(j / 1024.0f);
    }
}
