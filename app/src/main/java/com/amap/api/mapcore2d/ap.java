package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class ap extends LinearLayout {
    private Bitmap a;
    private Bitmap b;
    private Bitmap c;
    private ImageView d;
    private y e;
    private boolean f;

    public ap(Context context, as asVar, y yVar) {
        super(context);
        this.f = false;
        this.e = yVar;
        try {
            this.a = cm.a("location_selected2d.png");
            this.b = cm.a("location_pressed2d.png");
            this.a = cm.a(this.a, q.a);
            this.b = cm.a(this.b, q.a);
            Bitmap bitmapA = cm.a("location_unselected2d.png");
            this.c = bitmapA;
            this.c = cm.a(bitmapA, q.a);
        } catch (Throwable th) {
            cm.a(th, "LocationView", "LocationView");
        }
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageBitmap(this.a);
        this.d.setPadding(0, 20, 20, 0);
        this.d.setOnClickListener(new ap$1(this));
        this.d.setOnTouchListener(new ap$2(this));
        addView(this.d);
    }

    public static /* synthetic */ Bitmap b(ap apVar) {
        return apVar.b;
    }

    public static /* synthetic */ ImageView c(ap apVar) {
        return apVar.d;
    }

    public static /* synthetic */ Bitmap d(ap apVar) {
        return apVar.a;
    }

    public static /* synthetic */ y e(ap apVar) {
        return apVar.e;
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
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.a = null;
            this.b = null;
            this.c = null;
        } catch (Exception e) {
            cm.a(e, "LocationView", "destory");
        }
    }

    public static /* synthetic */ boolean a(ap apVar) {
        return apVar.f;
    }

    public void a(boolean z) {
        this.f = z;
        ImageView imageView = this.d;
        if (z) {
            imageView.setImageBitmap(this.a);
        } else {
            imageView.setImageBitmap(this.c);
        }
        this.d.postInvalidate();
    }
}
