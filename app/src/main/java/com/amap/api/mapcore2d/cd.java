package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.Point;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class cd extends View {
    private Bitmap a;
    private Bitmap b;
    private Bitmap c;
    private Bitmap d;
    private Paint e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private float q;
    private float r;
    private boolean s;

    public cd(Context context, y yVar) {
        InputStream inputStream;
        super(context);
        this.e = new Paint();
        this.f = false;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 10;
        this.k = 0;
        this.l = 0;
        this.m = 10;
        this.n = 8;
        this.o = 0;
        this.p = false;
        this.q = BitmapDescriptorFactory.HUE_RED;
        this.r = BitmapDescriptorFactory.HUE_RED;
        this.s = true;
        AssetManager assets = context.getResources().getAssets();
        InputStream inputStreamOpen = null;
        try {
            try {
                InputStream inputStreamOpen2 = assets.open("ap2d.data");
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen2);
                    this.c = bitmapDecodeStream;
                    this.a = cm.a(bitmapDecodeStream, q.a);
                    inputStreamOpen2.close();
                    inputStreamOpen = assets.open("ap12d.data");
                    Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpen);
                    this.d = bitmapDecodeStream2;
                    this.b = cm.a(bitmapDecodeStream2, q.a);
                    inputStreamOpen.close();
                    this.h = this.b.getWidth();
                    this.g = this.b.getHeight();
                    this.e.setAntiAlias(true);
                    this.e.setColor(-16777216);
                    this.e.setStyle(Paint$Style.STROKE);
                    try {
                        inputStreamOpen2.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    inputStreamOpen = inputStreamOpen2;
                    try {
                        Cdo.c(th, "WaterMarkerView", "create");
                        th.printStackTrace();
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        if (inputStream == null) {
                        }
                    } finally {
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th5) {
                                th5.printStackTrace();
                            }
                        }
                    }
                }
            } catch (Throwable th6) {
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
        }
    }

    private void f() {
        int i = this.l;
        if (i == 0) {
            h();
        } else if (i == 2) {
            g();
        }
        this.j = this.m;
        int height = (getHeight() - this.n) - this.g;
        this.k = height;
        if (this.j < 0) {
            this.j = 0;
        }
        if (height < 0) {
            this.k = 0;
        }
    }

    private void g() {
        if (this.s) {
            this.m = (int) (getWidth() * this.q);
        } else {
            this.m = (int) ((getWidth() * this.q) - this.h);
        }
        this.n = (int) (getHeight() * this.r);
    }

    private void h() {
        int i = this.i;
        if (i == 1) {
            this.m = (getWidth() - this.h) / 2;
        } else if (i == 2) {
            this.m = (getWidth() - this.h) - 10;
        } else {
            this.m = 10;
        }
        this.n = 8;
    }

    public void a(int i, int i2, int i3, int i4) {
        int i5 = this.h / 2;
        int i6 = this.g / 2;
        int i7 = i3 - i5;
        if (i > i7) {
            i = i7;
        }
        if (i < i5) {
            i = i5;
        }
        if (i2 < i6) {
            i2 = i6;
        }
        int i8 = i4 - i6;
        if (i2 > i8) {
            i2 = i8;
        }
        c(i - i5);
        b((i4 - i2) - i6);
    }

    public void b() {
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
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
                this.c = null;
            }
            Bitmap bitmap4 = this.d;
            if (bitmap4 != null) {
                bitmap4.recycle();
                this.d = null;
            }
            this.e = null;
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "destory");
            th.printStackTrace();
        }
    }

    public Bitmap c() {
        return this.f ? this.b : this.a;
    }

    public Point d() {
        return new Point(this.j, this.k - 2);
    }

    public void e() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        f();
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            if (getWidth() != 0 && getHeight() != 0 && this.b != null) {
                if (!this.p) {
                    f();
                    this.p = true;
                }
                canvas.drawBitmap(c(), this.j, this.k, this.e);
            }
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "onDraw");
            th.printStackTrace();
        }
    }

    public void c(int i) {
        this.l = 1;
        this.m = i;
        e();
    }

    public void a(boolean z) {
        try {
            this.f = z;
            Paint paint = this.e;
            if (z) {
                paint.setColor(-1);
            } else {
                paint.setColor(-16777216);
            }
            invalidate();
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "changeBitmap");
            th.printStackTrace();
        }
    }

    public void a(int i) {
        this.l = 0;
        this.i = i;
        e();
    }

    public int a() {
        return this.i;
    }

    public void b(int i) {
        this.l = 1;
        this.n = i;
        e();
    }
}
