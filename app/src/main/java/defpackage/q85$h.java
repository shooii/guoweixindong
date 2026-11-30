package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff$Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q85$h extends Drawable$ConstantState {
    public int a;
    public q85$g b;
    public ColorStateList c;
    public PorterDuff$Mode d;
    public boolean e;
    public Bitmap f;
    public ColorStateList g;
    public PorterDuff$Mode h;
    public int i;
    public boolean j;
    public boolean k;
    public Paint l;

    public q85$h(q85$h q85_h) {
        this.c = null;
        this.d = q85.k;
        if (q85_h != null) {
            this.a = q85_h.a;
            q85$g q85_g = new q85$g(q85_h.b);
            this.b = q85_g;
            if (q85_h.b.e != null) {
                q85_g.e = new Paint(q85_h.b.e);
            }
            if (q85_h.b.d != null) {
                this.b.d = new Paint(q85_h.b.d);
            }
            this.c = q85_h.c;
            this.d = q85_h.d;
            this.e = q85_h.e;
        }
    }

    public boolean a(int i, int i2) {
        return i == this.f.getWidth() && i2 == this.f.getHeight();
    }

    public boolean b() {
        return !this.k && this.g == this.c && this.h == this.d && this.j == this.e && this.i == this.b.getRootAlpha();
    }

    public void c(int i, int i2) {
        if (this.f == null || !a(i, i2)) {
            this.f = Bitmap.createBitmap(i, i2, Bitmap$Config.ARGB_8888);
            this.k = true;
        }
    }

    public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
        canvas.drawBitmap(this.f, (Rect) null, rect, e(colorFilter));
    }

    public Paint e(ColorFilter colorFilter) {
        if (!f() && colorFilter == null) {
            return null;
        }
        if (this.l == null) {
            Paint paint = new Paint();
            this.l = paint;
            paint.setFilterBitmap(true);
        }
        this.l.setAlpha(this.b.getRootAlpha());
        this.l.setColorFilter(colorFilter);
        return this.l;
    }

    public boolean f() {
        return this.b.getRootAlpha() < 255;
    }

    public boolean g() {
        return this.b.f();
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return this.a;
    }

    public boolean h(int[] iArr) {
        boolean zG = this.b.g(iArr);
        this.k |= zG;
        return zG;
    }

    public void i() {
        this.g = this.c;
        this.h = this.d;
        this.i = this.b.getRootAlpha();
        this.j = this.e;
        this.k = false;
    }

    public void j(int i, int i2) {
        this.f.eraseColor(0);
        this.b.b(new Canvas(this.f), i, i2, null);
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        return new q85(this);
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources) {
        return new q85(this);
    }

    public q85$h() {
        this.c = null;
        this.d = q85.k;
        this.b = new q85$g();
    }
}
