package defpackage;

import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint$Style;
import android.graphics.PorterDuff$Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ts2$c extends Drawable$ConstantState {
    public og4 a;
    public y61 b;
    public ColorFilter c;
    public ColorStateList d;
    public ColorStateList e;
    public ColorStateList f;
    public ColorStateList g;
    public PorterDuff$Mode h;
    public Rect i;
    public float j;
    public float k;
    public float l;
    public int m;
    public float n;
    public float o;
    public float p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public Paint$Style v;

    public ts2$c(ts2$c ts2_c) {
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = PorterDuff$Mode.SRC_IN;
        this.i = null;
        this.j = 1.0f;
        this.k = 1.0f;
        this.m = 255;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.v = Paint$Style.FILL_AND_STROKE;
        this.a = ts2_c.a;
        this.b = ts2_c.b;
        this.l = ts2_c.l;
        this.c = ts2_c.c;
        this.d = ts2_c.d;
        this.e = ts2_c.e;
        this.h = ts2_c.h;
        this.g = ts2_c.g;
        this.m = ts2_c.m;
        this.j = ts2_c.j;
        this.s = ts2_c.s;
        this.q = ts2_c.q;
        this.u = ts2_c.u;
        this.k = ts2_c.k;
        this.n = ts2_c.n;
        this.o = ts2_c.o;
        this.p = ts2_c.p;
        this.r = ts2_c.r;
        this.t = ts2_c.t;
        this.f = ts2_c.f;
        this.v = ts2_c.v;
        if (ts2_c.i != null) {
            this.i = new Rect(ts2_c.i);
        }
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        ts2 ts2Var = new ts2(this, null);
        ts2.d(ts2Var, true);
        return ts2Var;
    }

    public ts2$c(og4 og4Var, y61 y61Var) {
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = PorterDuff$Mode.SRC_IN;
        this.i = null;
        this.j = 1.0f;
        this.k = 1.0f;
        this.m = 255;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.v = Paint$Style.FILL_AND_STROKE;
        this.a = og4Var;
        this.b = y61Var;
    }
}
