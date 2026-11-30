package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;
import java.util.LinkedList;
import net.bitdynamic.bitdynamicapp.R.color;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SoundWaveView extends View {
    public Paint a;
    public final LinkedList b;
    public int c;
    public int d;
    public int e;
    public float f;
    public Context g;

    public SoundWaveView(Context context) {
        super(context);
        this.b = new LinkedList();
        this.c = 0;
        this.g = context;
        b();
    }

    public void a(float f) {
        if (f < 0.02f) {
            f = 0.02f;
        }
        this.b.add(Float.valueOf(f));
        if (this.b.size() > this.c) {
            this.b.removeFirst();
        }
        invalidate();
    }

    public final void b() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(this.g.getColor(R.color.o));
        this.a.setStrokeWidth(1.0f);
        this.a.setStyle(Paint.Style.FILL);
        this.f = getResources().getDisplayMetrics().density * 20.0f;
        this.c = this.d / 12;
    }

    public void c() {
        this.b.clear();
        for (int i = 0; i < this.c; i++) {
            this.b.add(Float.valueOf(0.01f));
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (int i = 0; i < this.b.size(); i++) {
            float fFloatValue = ((Float) this.b.get(i)).floatValue();
            float f = i * 12.0f;
            int i2 = this.e;
            canvas.drawRoundRect(f, (1.0f - fFloatValue) * 0.5f * i2, 6.0f + f, (fFloatValue + 1.0f) * 0.5f * i2, 3.0f, 3.0f, this.a);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d = i;
        this.e = i2;
        this.c = i / 12;
    }

    public SoundWaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new LinkedList();
        this.c = 0;
        this.g = context;
        b();
    }
}
