package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AudioWaveProgressBar extends View {
    public Paint a;
    public Paint b;
    public int c;
    public float[] d;
    public float e;
    public float f;

    public AudioWaveProgressBar(Context context) {
        super(context);
        this.c = Color.parseColor("#C1C1C1");
        this.e = 0.5f;
        this.f = 0.2f;
        a();
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(this.c);
        Paint paint2 = this.a;
        Paint.Style paint$Style = Paint.Style.FILL;
        paint2.setStyle(paint$Style);
        Paint paint3 = new Paint(1);
        this.b = paint3;
        paint3.setColor(-1);
        this.b.setStyle(paint$Style);
        this.d = new float[]{0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.6f, 0.7f, 0.6f, 0.5f, 0.4f, 0.3f, 0.2f, 0.1f, 0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.6f, 0.7f, 0.8f, 0.7f, 0.6f, 0.5f, 0.4f, 0.3f, 0.2f, 0.1f, 0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.6f, 0.5f, 0.4f, 0.3f, 0.2f, 0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.4f, 0.3f, 0.2f, 0.1f};
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int length = this.d.length;
        float width = getWidth() / length;
        int iRound = Math.round(length * this.f);
        int i = 0;
        while (i < length) {
            float f = this.e;
            float f2 = (i * width) + (width * f);
            float f3 = (f2 + width) - (f * width);
            float height = this.d[i] * getHeight() * 0.8f;
            float height2 = (getHeight() - height) / 2.0f;
            float f4 = width * 0.35f;
            canvas.drawRoundRect(f2, height2, f3, height2 + height, f4, f4, i < iRound ? this.b : this.a);
            i++;
        }
    }

    public void setProgress(float f) {
        this.f = Math.max(0.0f, Math.min(1.0f, f));
        invalidate();
    }

    public AudioWaveProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = Color.parseColor("#C1C1C1");
        this.e = 0.5f;
        this.f = 0.2f;
        a();
    }
}
