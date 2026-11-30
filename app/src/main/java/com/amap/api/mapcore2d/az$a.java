package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.amap.api.maps2d.AMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class az$a {
    public bn<an> a;
    public boolean b;
    public boolean c;
    String d;
    int e;
    int f;
    String g;
    String h;
    String i;
    String j;
    final /* synthetic */ az k;
    private boolean l;
    private boolean m;
    private Context n;
    private boolean o;

    private az$a(az azVar, Context context) {
        this.k = azVar;
        this.l = false;
        this.m = true;
        this.a = null;
        this.b = false;
        this.c = false;
        this.d = AMap.CHINESE;
        this.e = 0;
        this.f = 0;
        this.h = "SatelliteMap3";
        this.i = "GridTmc3";
        this.j = "SateliteTmc3";
        this.o = false;
        if (context == null) {
            return;
        }
        this.n = context;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int iC = (displayMetrics.widthPixels / azVar.h.a) + c();
        int iC2 = (displayMetrics.heightPixels / azVar.h.a) + c();
        int i = (iC * iC2) + iC + iC2;
        this.e = i;
        int i2 = (i / 8) + 1;
        this.f = i2;
        if (i2 == 0) {
            this.f = 1;
        } else if (i2 > 5) {
            this.f = 5;
        }
        a(context, AMap.CHINESE);
    }

    private void c(String str) {
        if (str.equals("")) {
            return;
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            an anVar = this.a.get(i);
            if (anVar != null && !anVar.b.equals(str) && anVar.e && anVar.a()) {
                anVar.a(false);
            }
        }
    }

    private boolean d(String str) {
        bn<an> bnVar = this.a;
        if (bnVar == null) {
            return false;
        }
        int size = bnVar.size();
        for (int i = 0; i < size; i++) {
            an anVar = this.a.get(i);
            if (anVar != null && anVar.b.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void a(String str) {
        if (str == null || str.equals("") || this.d.equals(str)) {
            return;
        }
        if (str.equals(AMap.CHINESE) || str.equals("en")) {
            String str2 = q.g;
            if (str2 != null && !str2.equals("")) {
                this.g = q.g;
            } else if (str.equals(AMap.CHINESE)) {
                this.g = "GridMapV3";
            } else if (str.equals("en")) {
                this.g = "GridMapEnV3";
            }
            az.a(this.k, b(this.g));
            if (az.a(this.k) == null) {
                az azVar = this.k;
                az.a(azVar, new an(azVar.h));
                an anVarA = az.a(this.k);
                az azVar2 = this.k;
                anVarA.q = new bv(azVar2, az.a(azVar2));
                az.a(this.k).j = new az$a$1(this);
                String str3 = q.h;
                if (str3 == null || str3.equals("")) {
                    az.a(this.k).h = true;
                } else {
                    az.a(this.k).h = false;
                }
                az.a(this.k).b = this.g;
                az.a(this.k).e = true;
                az.a(this.k).a(true);
                az.a(this.k).f = true;
                az.a(this.k).c = q.c;
                az.a(this.k).d = q.d;
                a(az.a(this.k), this.n);
            }
            a(this.g, true);
            this.d = str;
        }
    }

    public an b(String str) {
        bn<an> bnVar;
        if (!str.equals("") && (bnVar = this.a) != null && bnVar.size() != 0) {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                an anVar = this.a.get(i);
                if (anVar != null && anVar.b.equals(str)) {
                    return anVar;
                }
            }
        }
        return null;
    }

    private void d() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            an anVar = this.a.get(i);
            if (anVar != null) {
                anVar.l = i;
            }
        }
    }

    public boolean b(MotionEvent motionEvent) {
        return false;
    }

    public boolean b(int i, KeyEvent keyEvent) {
        return false;
    }

    private int c() {
        return 3;
    }

    public void b() {
        az$c az_c = this.k.c;
        if (az_c == null || az$c.a(az_c) == null) {
            return;
        }
        az$c.a(this.k.c).postInvalidate();
    }

    private void c(Canvas canvas) {
        this.k.g.j.a(canvas);
    }

    public void b(boolean z) {
        this.m = z;
    }

    private void b(Canvas canvas) {
        if (this.m) {
            this.k.f.a(canvas);
        }
    }

    public /* synthetic */ az$a(az azVar, Context context, az$1 az_1) {
        this(azVar, context);
    }

    public boolean a(MotionEvent motionEvent) {
        return false;
    }

    public static /* synthetic */ boolean a(az$a az_a) {
        return az_a.o;
    }

    public boolean a(int i, KeyEvent keyEvent) {
        return false;
    }

    private void a(Context context, String str) {
        if (this.a == null) {
            this.a = new bn<>();
        }
        String str2 = q.g;
        if (str2 != null && !str2.equals("")) {
            this.g = q.g;
        } else if (str.equals(AMap.CHINESE)) {
            this.g = "GridMapV3";
        } else if (str.equals("en")) {
            this.g = "GridMapEnV3";
        }
        an anVar = new an(this.k.h);
        anVar.j = new az$a$2(this);
        String str3 = q.h;
        if (str3 != null && !str3.equals("")) {
            anVar.h = false;
        } else {
            anVar.h = true;
        }
        anVar.b = this.g;
        anVar.e = true;
        anVar.f = true;
        anVar.c = q.c;
        anVar.d = q.d;
        anVar.q = new bv(this.k, anVar);
        anVar.a(true);
        a(anVar, context);
    }

    public boolean a(String str, boolean z) {
        if (str.equals("")) {
            return false;
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            an anVar = this.a.get(i);
            if (anVar != null && anVar.b.equals(str)) {
                anVar.a(z);
                if (!anVar.e) {
                    return true;
                }
                if (z) {
                    int i2 = anVar.c;
                    if (i2 > anVar.d) {
                        this.k.c.a(i2);
                        this.k.c.b(anVar.d);
                    }
                    c(str);
                    this.k.c.a(false, false);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean a(an anVar, Context context) {
        boolean zAdd = false;
        if (anVar == null || anVar.b.equals("") || d(anVar.b)) {
            return false;
        }
        anVar.p = new bn<>();
        anVar.n = new ba(this.e, this.f, anVar.g, anVar.i, anVar);
        u uVar = new u(context, az$c.a(this.k.c).d, anVar);
        anVar.o = uVar;
        uVar.a(anVar.n);
        int size = this.a.size();
        if (!anVar.e || size == 0) {
            zAdd = this.a.add(anVar);
        } else {
            for (int i = size - 1; i >= 0; i--) {
                an anVar2 = this.a.get(i);
                if (anVar2 != null && anVar2.e) {
                    this.a.add(i, anVar);
                    break;
                }
            }
        }
        d();
        if (anVar.a()) {
            a(anVar.b, true);
        }
        return zAdd;
    }

    public void a() {
        bn<an> bnVar = this.k.e.a;
        if (bnVar == null) {
            return;
        }
        for (an anVar : bnVar) {
            if (anVar != null) {
                anVar.b();
            }
        }
        this.k.e.a.clear();
        this.k.e.a = null;
    }

    public void a(boolean z) {
        this.l = z;
    }

    public void a(Canvas canvas, Matrix matrix, float f, float f2) {
        try {
            if (this.l) {
                canvas.save();
                canvas.translate(f, f2);
                canvas.concat(matrix);
                a(canvas);
                if (this.k.g.i.a()) {
                    b(canvas);
                }
                this.k.g.i.a(canvas);
                canvas.restore();
                if (!this.k.g.i.a()) {
                    b(canvas);
                }
                if (!this.b && !this.c) {
                    a(false);
                    az$c.a(this.k.c).b(new Matrix());
                    az$c.a(this.k.c).c(1.0f);
                    az$c.a(this.k.c).p();
                }
            } else {
                a(canvas);
                this.k.g.i.a(canvas);
                b(canvas);
            }
            c(canvas);
        } catch (Throwable th) {
            cm.a(th, "Mediator", "draw");
        }
    }

    private void a(Canvas canvas) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            an anVar = this.a.get(i);
            if (anVar != null && anVar.a()) {
                anVar.a(canvas);
            }
        }
    }
}
