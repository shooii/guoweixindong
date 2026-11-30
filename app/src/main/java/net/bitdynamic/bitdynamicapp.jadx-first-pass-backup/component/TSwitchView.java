package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import defpackage.jv4;
import defpackage.kv4;
import net.bitdynamic.bitdynamicapp.R.color;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TSwitchView extends View {
    public Paint a;
    public RectF b;
    public float c;
    public boolean d;
    public float e;
    public int f;
    public int g;
    public ValueAnimator h;
    public TSwitchView$a i;

    public TSwitchView(Context context) {
        super(context);
        this.d = false;
        d();
    }

    public static /* synthetic */ void a(TSwitchView tSwitchView, View view) {
        tSwitchView.g(view);
    }

    public static /* synthetic */ void b(TSwitchView tSwitchView, ValueAnimator valueAnimator) {
        tSwitchView.f(valueAnimator);
    }

    public final void c(float f, float f2) {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.h.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.h.addUpdateListener(new kv4(this));
        this.h.start();
    }

    public final void d() {
        this.a = new Paint(1);
        this.b = new RectF();
        this.c = 0.0f;
        this.e = 0.0f;
        setOnClickListener(new jv4(this));
    }

    public boolean e() {
        return this.d;
    }

    public final /* synthetic */ void f(ValueAnimator valueAnimator) {
        this.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    public final /* synthetic */ void g(View view) {
        h();
    }

    public final void h() {
        setOn(!this.d);
        TSwitchView$a tSwitchView.a = this.i;
        if (tSwitchView.a != null) {
            tSwitchView.a.a(this.d);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setColor(this.d ? getContext().getColor(R.color.o) : getContext().getColor(R.color.q));
        this.b.set(0.0f, 0.0f, this.f, this.g);
        RectF rectF = this.b;
        float f = this.c;
        canvas.drawRoundRect(rectF, f, f, this.a);
        this.a.setColor(-1);
        float f2 = this.e;
        float f3 = this.c;
        canvas.drawCircle(f2 + f3, f3, f3 - 4.0f, this.a);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f = i;
        this.g = i2;
        setMeasuredDimension(i, i2);
        int i5 = this.g;
        this.c = i5 / 2.0f;
        this.e = this.d ? this.f - i5 : 0.0f;
    }

    public void setOn(boolean z) {
        if (this.d != z) {
            this.d = z;
            c(this.e, z ? this.f - this.g : 0.0f);
        }
    }

    public void setOnSwitchChangedListener(TSwitchView$a tSwitchView.a) {
        this.i = tSwitchView.a;
    }

    public TSwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        d();
    }
}
