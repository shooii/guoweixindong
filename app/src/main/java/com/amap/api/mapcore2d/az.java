package com.amap.api.mapcore2d;

import android.content.Context;
import android.util.DisplayMetrics;
import com.amap.api.maps2d.MapsInitializer;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class az {
    static double a = 0.6499999761581421d;
    public az$d b;
    public az$c c;
    public az$b d;
    public az$a e;
    public v f;
    public b g;
    public av h;
    private an i;

    public az(Context context, b bVar, int i) {
        this.h = null;
        this.g = bVar;
        az$c az_c = new az$c(this, bVar, null);
        this.c = az_c;
        av avVar = new av(az_c);
        this.h = avVar;
        avVar.a = i;
        avVar.b = i;
        avVar.a();
        a(context);
        this.e = new az$a(this, context, null);
        this.b = new az$d(this);
        this.d = new az$b(this);
        this.f = new v(bVar);
        this.c.a(false, false);
    }

    private void b() {
        if (MapsInitializer.getUpdateDataActiveEnable()) {
            bg.a();
            String strA = bg.a("updateDataPeriodDate");
            if (strA == null || strA.equals("")) {
                bg.a().b("updateDataPeriodDate", t.a());
            } else if (t.a(strA, t.a()) > bg.a().a("period_day", q.q)) {
                c();
            }
        }
    }

    private void c() {
        bg.a();
        String strA = bg.a("cache_path", (String) null);
        if (strA != null) {
            u.a(strA);
        }
        bg.a().b("updateDataPeriodDate", t.a());
    }

    public void a(Context context) {
        Field field;
        int i;
        new DisplayMetrics();
        DisplayMetrics displayMetrics = context.getApplicationContext().getResources().getDisplayMetrics();
        try {
            field = displayMetrics.getClass().getField("densityDpi");
        } catch (NoSuchFieldException e) {
            cm.a(e, "Mediator", "initialize");
            field = null;
        } catch (SecurityException e2) {
            cm.a(e2, "Mediator", "initialize");
            field = null;
        }
        char c = 3;
        if (field != null) {
            long j = displayMetrics.widthPixels * displayMetrics.heightPixels;
            try {
                i = field.getInt(displayMetrics);
            } catch (IllegalAccessException e3) {
                cm.a(e3, "Mediator", "initialize");
                i = 160;
            } catch (IllegalArgumentException e4) {
                cm.a(e4, "Mediator", "initialize");
                i = 160;
            }
            if (i <= 120) {
                q.m = 1;
            } else if (i <= 160) {
                q.m = 3;
            } else if (i <= 240 || j > 153600) {
                q.m = 2;
                c = 2;
            } else if (j < 153600) {
                q.m = 1;
            } else {
                q.m = 3;
            }
            c = 1;
        } else {
            long j2 = displayMetrics.widthPixels * displayMetrics.heightPixels;
            if (j2 > 153600) {
                q.m = 2;
                c = 2;
            } else if (j2 < 153600) {
                q.m = 1;
                c = 1;
            } else {
                q.m = 3;
            }
        }
        if (c != 2) {
            q.c = 18;
        }
        bg.a(context);
        if (MapsInitializer.getUpdateDataActiveEnable()) {
            bg.a();
            bg.b("UpdateDataActiveEnable", true);
        }
        bg.a();
        MapsInitializer.setUpdateDataActiveEnable(bg.a("UpdateDataActiveEnable", false));
        b();
    }

    public static /* synthetic */ an a(az azVar, an anVar) {
        azVar.i = anVar;
        return anVar;
    }

    public static /* synthetic */ an a(az azVar) {
        return azVar.i;
    }

    public void a() {
        this.e.a();
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        if (MapsInitializer.getUpdateDataActiveEnable() && q.b()) {
            c();
        }
    }

    public void a(boolean z) {
        this.e.b(z);
    }
}
