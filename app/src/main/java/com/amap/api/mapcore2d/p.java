package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.ImageView;
import android.widget.ImageView$ScaleType;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class p extends LinearLayout {
    private Bitmap a;
    private Bitmap b;
    private ImageView c;
    private as d;
    private y e;

    public p(Context context, as asVar, y yVar) {
        super(context);
        this.d = asVar;
        this.e = yVar;
        try {
            Bitmap bitmapA = cm.a("maps_dav_compass_needle_large2d.png");
            Bitmap bitmapA2 = cm.a(bitmapA, q.a * 0.8f);
            this.b = bitmapA2;
            if (bitmapA2 != null) {
                Bitmap bitmapA3 = cm.a(bitmapA, q.a * 0.7f);
                this.a = Bitmap.createBitmap(this.b.getWidth(), this.b.getHeight(), Bitmap$Config.ARGB_8888);
                Canvas canvas = new Canvas(this.a);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                canvas.drawBitmap(bitmapA3, (this.b.getWidth() - bitmapA3.getWidth()) / 2, (this.b.getHeight() - bitmapA3.getHeight()) / 2, paint);
            }
        } catch (Throwable th) {
            cm.a(th, "CompassView", "CompassView");
        }
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView$ScaleType.MATRIX);
        this.c.setImageBitmap(this.a);
        this.c.setOnClickListener(new p$1(this));
        this.c.setOnTouchListener(new p$2(this));
        addView(this.c);
    }

    public static /* synthetic */ ImageView b(p pVar) {
        return pVar.c;
    }

    public static /* synthetic */ Bitmap c(p pVar) {
        return pVar.a;
    }

    public static /* synthetic */ y d(p pVar) {
        return pVar.e;
    }

    public void a() {
        try {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.a = null;
            this.b = null;
        } catch (Exception e) {
            cm.a(e, "CompassView", "destory");
        }
    }

    public static /* synthetic */ Bitmap a(p pVar) {
        return pVar.b;
    }
}
