package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ScanMaskView extends View {
    public Paint a;
    public RectF b;
    public int c;
    public int d;
    public int e;
    public int f;

    public ScanMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = a(context, 240.0f);
        this.d = a(context, 240.0f);
        this.e = a(context, 220.0f);
        this.f = a(context, 14.0f);
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(Color.parseColor("#99000000"));
        this.a.setStyle(Paint.Style.FILL);
        this.a.setAntiAlias(true);
    }

    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public RectF getScanRect() {
        return this.b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        int i = this.c;
        int i2 = (width - i) / 2;
        this.b = new RectF(i2, this.e, i + i2, this.e + this.d);
        float f = width;
        float f2 = height;
        int iSaveLayer = canvas.saveLayer(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, f2, null);
        canvas.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, f2, this.a);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        RectF rectF = this.b;
        int i3 = this.f;
        canvas.drawRoundRect(rectF, i3, i3, this.a);
        this.a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public ScanMaskView(Context context) {
        this(context, null);
    }
}
