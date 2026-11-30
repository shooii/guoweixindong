package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import io.netty.handler.codec.dns.DnsRecord;
import net.bitdynamic.bitdynamicapp.R.color;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VoiceWaveView extends View {
    public final Paint a;
    public final float b;
    public final float c;
    public float[] d;
    public volatile float e;
    public volatile float f;
    public float g;
    public float h;
    public long i;
    public boolean j;

    public VoiceWaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = new float[0];
        this.f = Float.NaN;
        float f = getResources().getDisplayMetrics().density;
        this.b = 6.0f * f;
        this.c = f * 3.0f;
        paint.setColor(context.getColor(R.color.o));
        paint.setStyle(Paint.Style.FILL);
    }

    public static float c(double d, float f) {
        return (float) Math.max(0.0d, Math.min(1.0d, ((d - ((double) f)) - 3.0d) / 45.0d));
    }

    private void setRunning(boolean z) {
        this.j = z;
        this.i = 0L;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public final void a(Canvas canvas) {
        int length = this.d.length;
        if (length == 0) {
            return;
        }
        float height = getHeight() / 2.0f;
        float f = 0.95f * height;
        float f2 = this.c / 2.0f;
        int iMax = Math.max(1, length / 6);
        int i = 0;
        while (i < length) {
            float fMax = Math.max(f2, this.d[i] * f);
            float f3 = this.b;
            float f4 = (i * f3) + ((f3 - this.c) / 2.0f);
            this.a.setAlpha(i < iMax ? ((i * 215) / iMax) + 40 : DnsRecord.CLASS_ANY);
            canvas.drawRoundRect(f4, height - fMax, this.c + f4, height + fMax, f2, f2, this.a);
            i++;
        }
    }

    public void b(short[] sArr, int i) {
        float f;
        float f2;
        if (sArr == null || i <= 0) {
            return;
        }
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            short s = sArr[i2];
            d += ((double) s) * ((double) s);
        }
        if (d <= 0.0d) {
            return;
        }
        float fMax = (float) Math.max(-55.0d, Math.log10(Math.sqrt(d / ((double) i)) / 32767.0d) * 20.0d);
        float fMin = this.f;
        if (Float.isNaN(fMin)) {
            fMin = Math.min(fMax, -25.0f);
        } else {
            if (fMax < fMin) {
                f = fMax - fMin;
            } else {
                f = fMax - fMin;
                f2 = f < 12.0f ? 0.1f : 0.5f;
            }
            fMin += f * f2;
        }
        this.f = fMin;
        this.e = c(fMax, fMin);
    }

    public final void d(float f) {
        float[] fArr = this.d;
        if (fArr.length == 0) {
            return;
        }
        System.arraycopy(fArr, 1, fArr, 0, fArr.length - 1);
        float[] fArr2 = this.d;
        fArr2[fArr2.length - 1] = f;
    }

    public void e() {
        this.e = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0L;
        this.f = Float.NaN;
        int i = 0;
        while (true) {
            float[] fArr = this.d;
            if (i >= fArr.length) {
                invalidate();
                return;
            } else {
                fArr[i] = 0.0f;
                i++;
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setRunning(getVisibility() == 0);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        setRunning(false);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.i;
        if (j != 0) {
            float fMin = Math.min(0.1f, (jUptimeMillis - j) / 1000.0f);
            float f = this.e;
            float f2 = this.g;
            this.g = f2 + ((this.e - this.g) * (1.0f - ((float) Math.exp((-fMin) / (f > f2 ? 0.03f : 0.12f)))));
            this.h += fMin * 1000.0f;
            while (this.h >= 40.0f) {
                d(this.g);
                this.h -= 40.0f;
            }
        }
        this.i = jUptimeMillis;
        a(canvas);
        if (this.j) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d = new float[Math.max(1, (int) (i / this.b))];
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        setRunning(i == 0 && isAttachedToWindow());
    }
}
