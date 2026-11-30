package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bk extends View {
    private String a;
    private int b;
    private b c;
    private Paint d;
    private Paint e;
    private Rect f;

    public bk(Context context, b bVar) {
        super(context);
        this.a = "";
        this.b = 0;
        this.c = bVar;
        this.d = new Paint();
        this.f = new Rect();
        this.d.setAntiAlias(true);
        this.d.setColor(-16777216);
        this.d.setStrokeWidth(q.a * 2.0f);
        this.d.setStyle(Paint$Style.STROKE);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.e.setColor(-16777216);
        this.e.setTextSize(q.a * 20.0f);
    }

    public void a() {
        this.d = null;
        this.e = null;
        this.f = null;
        this.a = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r1 = r11.b;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        int width;
        try {
            if (!this.c.c().isScaleControlsEnabled()) {
                return;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        if (this.a.equals("") || width == 0) {
            return;
        }
        try {
            if (width > this.c.getWidth() / 5) {
                width = this.c.getWidth() / 5;
            }
        } catch (Exception e2) {
            cm.a(e2, "ScaleView", "onDraw");
        }
        Point pointF = this.c.f();
        Paint paint = this.e;
        String str = this.a;
        paint.getTextBounds(str, 0, str.length(), this.f);
        int width2 = pointF.x + width > this.c.getWidth() + (-10) ? (this.c.getWidth() - 10) - ((this.f.width() + width) / 2) : pointF.x + ((width - this.f.width()) / 2);
        int iHeight = (pointF.y - this.f.height()) + 5;
        canvas.drawText(this.a, width2, iHeight, this.e);
        int iWidth = width2 - ((width - this.f.width()) / 2);
        int iHeight2 = iHeight + (this.f.height() - 5);
        float f = iWidth;
        float f2 = iHeight2 - 2;
        float f3 = iHeight2 + 2;
        canvas.drawLine(f, f2, f, f3, this.d);
        float f4 = iHeight2;
        float f5 = iWidth + width;
        canvas.drawLine(f, f4, f5, f4, this.d);
        canvas.drawLine(f5, f2, f5, f3, this.d);
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(int i) {
        this.b = i;
    }
}
