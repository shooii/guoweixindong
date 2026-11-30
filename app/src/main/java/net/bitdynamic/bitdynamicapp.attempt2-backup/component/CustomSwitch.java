package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import defpackage.rm0;
import net.bitdynamic.bitdynamicapp.R.styleable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CustomSwitch extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public int e;
    public float f;
    public boolean g;
    public ValueAnimator h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public float n;

    public CustomSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = true;
        this.i = 200;
        this.j = Color.parseColor("#3A3F57");
        this.k = -1;
        this.l = Color.parseColor("#5E637D");
        this.m = -1;
        this.n = 0.0f;
        c(attributeSet);
    }

    public static /* synthetic */ void a(CustomSwitch customSwitch, ValueAnimator valueAnimator) {
        customSwitch.e(valueAnimator);
    }

    public final void b(boolean z) {
        float f = this.f;
        float f2 = z ? (this.c - this.e) - this.n : this.e + this.n;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.h.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.i);
        this.h.addUpdateListener(new rm0(this));
        this.h.start();
    }

    public final void c(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.a);
        this.j = typedArrayObtainStyledAttributes.getColor(R.styleable.d, Color.parseColor("#3A3F57"));
        this.l = typedArrayObtainStyledAttributes.getColor(R.styleable.g, Color.parseColor("#5E637D"));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.f, -1);
        this.m = color;
        this.k = color;
        this.n = typedArrayObtainStyledAttributes.getDimension(R.styleable.c, 0.0f);
        this.i = typedArrayObtainStyledAttributes.getInt(R.styleable.b, 200);
        this.g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.e, true);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.a = paint;
        Paint.Style paint$Style = Paint.Style.FILL;
        paint.setStyle(paint$Style);
        this.a.setColor(this.j);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setStyle(paint$Style);
        this.b.setColor(this.k);
    }

    public boolean d() {
        return this.g;
    }

    public final /* synthetic */ void e(ValueAnimator valueAnimator) {
        this.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    public void f() {
        boolean z = !this.g;
        this.g = z;
        b(z);
    }

    public final void g() {
        int i = this.g ? this.m : this.l;
        this.k = i;
        this.b.setColor(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.d;
        float f = i / 2.0f;
        float f2 = this.n;
        canvas.drawRoundRect(f2, f - ((i / 4) - f2), this.c - f2, f + ((i / 4) - f2), (i / 2) - f2, (i / 2) - f2, this.a);
        canvas.drawCircle(this.f, f, this.e, this.b);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.resolveSize((int) (getResources().getDisplayMetrics().density * 80.0f), i), View.resolveSize((int) (getResources().getDisplayMetrics().density * 48.0f), i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c = i;
        this.d = i2;
        float f = this.n;
        int i5 = (int) ((i2 / 2) - (2.0f * f));
        this.e = i5;
        this.f = this.g ? (i - i5) - f : i5 + f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getAction();
        return false;
    }

    @Override // android.view.View
    public boolean performClick() {
        f();
        return super.performClick();
    }

    public void setChecked(boolean z) {
        if (this.g != z) {
            this.g = z;
            g();
            b(z);
        }
    }

    public void setOnCheckedChangeListener(CustomSwitch$a customSwitch$a) {
    }
}
