package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kc extends ec {
    public final SeekBar d;
    public Drawable e;
    public ColorStateList f;
    public PorterDuff$Mode g;
    public boolean h;
    public boolean i;

    public kc(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.d = seekBar;
    }

    @Override // defpackage.ec
    public void c(AttributeSet attributeSet, int i) {
        super.c(attributeSet, i);
        tz4 tz4VarU = tz4.u(this.d.getContext(), attributeSet, a34.Q, i, 0);
        SeekBar seekBar = this.d;
        va5.b0(seekBar, seekBar.getContext(), a34.Q, attributeSet, tz4VarU.q(), i, 0);
        Drawable drawableG = tz4VarU.g(a34.R);
        if (drawableG != null) {
            this.d.setThumb(drawableG);
        }
        j(tz4VarU.f(a34.S));
        if (tz4VarU.r(a34.U)) {
            this.g = u31.d(tz4VarU.j(a34.U, -1), this.g);
            this.i = true;
        }
        if (tz4VarU.r(a34.T)) {
            this.f = tz4VarU.c(a34.T);
            this.h = true;
        }
        tz4VarU.v();
        f();
    }

    public final void f() {
        Drawable drawable = this.e;
        if (drawable != null) {
            if (this.h || this.i) {
                Drawable drawableP = n31.p(drawable.mutate());
                this.e = drawableP;
                if (this.h) {
                    n31.n(drawableP, this.f);
                }
                if (this.i) {
                    n31.o(this.e, this.g);
                }
                if (this.e.isStateful()) {
                    this.e.setState(this.d.getDrawableState());
                }
            }
        }
    }

    public void g(Canvas canvas) {
        if (this.e != null) {
            int max = this.d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.e.getIntrinsicWidth();
                int intrinsicHeight = this.e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.e.setBounds(-i, -i2, i, i2);
                float width = ((this.d.getWidth() - this.d.getPaddingLeft()) - this.d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.d.getPaddingLeft(), this.d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.e.draw(canvas);
                    canvas.translate(width, BitmapDescriptorFactory.HUE_RED);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    public void h() {
        Drawable drawable = this.e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.d.getDrawableState())) {
            this.d.invalidateDrawable(drawable);
        }
    }

    public void i() {
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void j(Drawable drawable) {
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.d);
            n31.l(drawable, va5.x(this.d));
            if (drawable.isStateful()) {
                drawable.setState(this.d.getDrawableState());
            }
            f();
        }
        this.d.invalidate();
    }
}
