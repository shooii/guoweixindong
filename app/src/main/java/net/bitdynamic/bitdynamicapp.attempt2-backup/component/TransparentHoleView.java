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
public class TransparentHoleView extends View {
    public Paint a;
    public RectF b;
    public boolean c;

    public TransparentHoleView(Context context) {
        super(context);
        this.c = false;
        a();
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(Color.parseColor("#C1000000"));
        this.a.setStyle(Paint.Style.FILL);
        this.b = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), this.a);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        boolean z = this.c;
        RectF rectF = this.b;
        if (z) {
            canvas.drawCircle(rectF.centerX(), this.b.centerY(), Math.min(this.b.width(), this.b.height()) / 2.0f, this.a);
        } else {
            canvas.drawRoundRect(rectF, 30.0f, 30.0f, this.a);
        }
        this.a.setXfermode(null);
    }

    public void setCircleHoleRect(RectF rectF) {
        this.b = rectF;
        this.c = true;
        invalidate();
    }

    public void setHoleRect(RectF rectF) {
        this.b = rectF;
        this.c = false;
        invalidate();
    }

    public TransparentHoleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        a();
    }
}
