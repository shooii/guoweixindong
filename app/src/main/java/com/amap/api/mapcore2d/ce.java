package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class ce extends LinearLayout {
    private Bitmap a;
    private Bitmap b;
    private Bitmap c;
    private Bitmap d;
    private Bitmap e;
    private Bitmap f;
    private ImageView g;
    private ImageView h;
    private aq i;
    private y j;
    private int k;

    public ce(Context context, aq aqVar, y yVar) {
        super(context);
        this.k = 0;
        setWillNotDraw(false);
        this.i = aqVar;
        this.j = yVar;
        try {
            Bitmap bitmapA = cm.a("zoomin_selected2d.png");
            this.a = bitmapA;
            this.a = cm.a(bitmapA, q.a);
            Bitmap bitmapA2 = cm.a("zoomin_unselected2d.png");
            this.b = bitmapA2;
            this.b = cm.a(bitmapA2, q.a);
            Bitmap bitmapA3 = cm.a("zoomout_selected2d.png");
            this.c = bitmapA3;
            this.c = cm.a(bitmapA3, q.a);
            Bitmap bitmapA4 = cm.a("zoomout_unselected2d.png");
            this.d = bitmapA4;
            this.d = cm.a(bitmapA4, q.a);
            this.e = cm.a("zoomin_pressed2d.png");
            this.f = cm.a("zoomout_pressed2d.png");
            this.e = cm.a(this.e, q.a);
            this.f = cm.a(this.f, q.a);
            ImageView imageView = new ImageView(context);
            this.g = imageView;
            imageView.setImageBitmap(this.a);
            this.g.setOnClickListener(new ce$1(this));
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setImageBitmap(this.c);
            this.h.setOnClickListener(new ce$2(this));
            this.g.setOnTouchListener(new ce$3(this));
            this.h.setOnTouchListener(new ce$4(this));
            this.g.setPadding(0, 0, 20, -2);
            this.h.setPadding(0, 0, 20, 20);
            setOrientation(1);
            addView(this.g);
            addView(this.h);
        } catch (Throwable th) {
            cm.a(th, "ZoomControllerView", "ZoomControllerView");
        }
    }

    public static /* synthetic */ ImageView b(ce ceVar) {
        return ceVar.h;
    }

    public static /* synthetic */ y c(ce ceVar) {
        return ceVar.j;
    }

    public static /* synthetic */ Bitmap d(ce ceVar) {
        return ceVar.b;
    }

    public static /* synthetic */ ImageView e(ce ceVar) {
        return ceVar.g;
    }

    public static /* synthetic */ Bitmap f(ce ceVar) {
        return ceVar.a;
    }

    public static /* synthetic */ aq g(ce ceVar) {
        return ceVar.i;
    }

    public static /* synthetic */ Bitmap h(ce ceVar) {
        return ceVar.d;
    }

    public static /* synthetic */ Bitmap i(ce ceVar) {
        return ceVar.e;
    }

    public static /* synthetic */ Bitmap j(ce ceVar) {
        return ceVar.f;
    }

    public void a(float f) {
        try {
            if (f < this.j.getMaxZoomLevel() && f > this.j.getMinZoomLevel()) {
                this.g.setImageBitmap(this.a);
                this.h.setImageBitmap(this.c);
            } else if (f <= this.j.getMinZoomLevel()) {
                this.h.setImageBitmap(this.d);
                this.g.setImageBitmap(this.a);
            } else if (f >= this.j.getMaxZoomLevel()) {
                this.g.setImageBitmap(this.b);
                this.h.setImageBitmap(this.c);
            }
        } catch (Throwable th) {
            cm.a(th, "ZoomControllerView", "setZoomBitmap");
        }
    }

    public int b() {
        return this.k;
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
            Bitmap bitmap4 = this.d;
            if (bitmap4 != null) {
                bitmap4.recycle();
            }
            Bitmap bitmap5 = this.e;
            if (bitmap5 != null) {
                bitmap5.recycle();
            }
            Bitmap bitmap6 = this.f;
            if (bitmap6 != null) {
                bitmap6.recycle();
            }
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        } catch (Exception e) {
            cm.a(e, "ZoomControllerView", "destory");
        }
    }

    public void a(int i) {
        this.k = i;
        removeView(this.g);
        removeView(this.h);
        addView(this.g);
        addView(this.h);
    }

    public static /* synthetic */ Bitmap a(ce ceVar) {
        return ceVar.c;
    }
}
