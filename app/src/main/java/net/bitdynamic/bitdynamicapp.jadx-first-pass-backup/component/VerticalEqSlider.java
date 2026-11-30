package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.mipmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VerticalEqSlider extends View {
    public static float h = -12.0f;
    public static float i = 12.0f;
    public static final int j = Color.parseColor("#4CAF50");
    public Paint a;
    public Paint b;
    public float c;
    public VerticalEqSlider$a d;
    public String e;
    public Drawable f;
    public boolean g;

    public VerticalEqSlider(Context context) {
        super(context);
        this.c = 0.0f;
        this.g = false;
        c();
    }

    public void a() {
        VerticalEqSlider$a verticalEqSlider.a = this.d;
        if (verticalEqSlider.a != null) {
            verticalEqSlider.a.a(this.c);
        }
    }

    public final int b(float f) {
        return (int) (f * getResources().getDisplayMetrics().density);
    }

    public final void c() {
        this.f = mk0.d(getContext(), R.mipmap.B);
        int color = getContext().getColor(R.color.o);
        int color2 = getContext().getColor(R.color.n);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(color);
        Paint paint2 = this.a;
        Paint.Style paint.Style = Paint.Style.FILL;
        paint2.setStyle(paint.Style);
        Paint paint3 = new Paint(1);
        this.b = paint3;
        paint3.setColor(color2);
        this.b.setStyle(paint.Style);
    }

    public final boolean d(MotionEvent motionEvent) {
        return motionEvent.getX() >= ((float) getLeft()) && motionEvent.getX() <= ((float) getRight()) && motionEvent.getY() >= ((float) getTop()) && motionEvent.getY() <= ((float) getBottom());
    }

    public void e(float f, float f2) {
        h = f;
        i = f2;
        invalidate();
    }

    public final void f(float f) {
        int height = getHeight();
        int iB = b(8.0f);
        float f2 = height - iB;
        float fMax = (f2 - Math.max(iB, Math.min(f2, f))) / (height - (iB * 2));
        float f3 = h;
        this.c = f3 + (fMax * (i - f3));
        a();
        invalidate();
    }

    public float getDb() {
        return this.c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int iB = b(8.0f);
        int iB2 = b(4.0f);
        b(8.0f);
        float f = this.c;
        float f2 = h;
        float f3 = (f - f2) / (i - f2);
        float f4 = height - iB;
        float f5 = f4 - ((height - (iB * 2)) * f3);
        int i2 = width / 2;
        int i3 = iB2 / 2;
        float f6 = i2 - i3;
        float f7 = i2 + i3;
        RectF rectF = new RectF(f6, iB, f7, f5);
        float f8 = i3;
        canvas.drawRoundRect(rectF, f8, f8, this.b);
        canvas.drawRoundRect(new RectF(f6, f5, f7, f4), f8, f8, this.a);
        int iB3 = b(20.0f) / 2;
        int i4 = (int) f5;
        int iB4 = b(15.0f) / 2;
        this.f.setBounds(i2 - iB3, i4 - iB4, i2 + iB3, i4 + iB4);
        this.f.draw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.g) {
                getParent().requestDisallowInterceptTouchEvent(true);
                f(motionEvent.getY());
            }
            return this.g;
        }
        if (action != 1) {
            if (action == 2) {
                if (this.g) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(getLeft(), getTop());
                    if (!d(motionEventObtain)) {
                        motionEventObtain.setLocation(motionEventObtain.getX(), Math.max(getTop(), Math.min(getBottom(), motionEventObtain.getY())));
                    }
                    f(motionEventObtain.getY());
                    motionEventObtain.recycle();
                }
                return this.g;
            }
            if (action != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        VerticalEqSlider$a verticalEqSlider.a = this.d;
        if (verticalEqSlider.a != null) {
            verticalEqSlider.a.b(this.c);
        }
        return true;
    }

    public void setBandLabel(String str) {
        this.e = str;
        invalidate();
    }

    public void setDb(float f) {
        this.c = Math.max(h, Math.min(i, f));
        invalidate();
    }

    public void setEnable(boolean z) {
        this.g = z;
        invalidate();
    }

    public void setOnDbChangeListener(VerticalEqSlider$a verticalEqSlider.a) {
        this.d = verticalEqSlider.a;
    }

    public VerticalEqSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0.0f;
        this.g = false;
        c();
    }
}
