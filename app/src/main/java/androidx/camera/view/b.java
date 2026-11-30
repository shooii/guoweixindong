package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Matrix$ScaleToFit;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.hw3;
import defpackage.l50;
import defpackage.t25;
import defpackage.wn2;
import defpackage.wt4$h;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b {
    public static final PreviewView$d i = PreviewView$d.FILL_CENTER;
    public Size a;
    public Rect b;
    public int c;
    public Matrix d;
    public int e;
    public boolean f;
    public boolean g;
    public PreviewView$d h = i;

    public static RectF b(RectF rectF, float f) {
        float f2 = f + f;
        return new RectF(f2 - rectF.right, rectF.top, f2 - rectF.left, rectF.bottom);
    }

    public static void p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView$d previewView$d) {
        Matrix$ScaleToFit matrix$ScaleToFit;
        switch (b$a.a[previewView$d.ordinal()]) {
            case 1:
            case 2:
                matrix$ScaleToFit = Matrix$ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                matrix$ScaleToFit = Matrix$ScaleToFit.END;
                break;
            case 5:
            case 6:
                matrix$ScaleToFit = Matrix$ScaleToFit.START;
                break;
            default:
                wn2.c("PreviewTransform", "Unexpected crop rect: " + previewView$d);
                matrix$ScaleToFit = Matrix$ScaleToFit.FILL;
                break;
        }
        if (previewView$d == PreviewView$d.FIT_CENTER || previewView$d == PreviewView$d.FIT_START || previewView$d == PreviewView$d.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, matrix$ScaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, matrix$ScaleToFit);
            matrix.invert(matrix);
        }
    }

    public Bitmap a(Bitmap bitmap, Size size, int i2) {
        if (!m()) {
            return bitmap;
        }
        Matrix matrixK = k();
        RectF rectFL = l(size, i2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixK);
        matrix.postScale(rectFL.width() / this.a.getWidth(), rectFL.height() / this.a.getHeight());
        matrix.postTranslate(rectFL.left, rectFL.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public Matrix c(Size size, int i2, Rect rect) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i2).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, rect.width(), rect.height()), new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f), Matrix$ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    public RectF d(Size size, int i2) {
        RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, size.getWidth(), size.getHeight());
        Size sizeF = f();
        RectF rectF2 = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, sizeF.getWidth(), sizeF.getHeight());
        Matrix matrix = new Matrix();
        p(matrix, rectF2, rectF, this.h);
        matrix.mapRect(rectF2);
        return i2 == 1 ? b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    public final int e() {
        return !this.g ? this.c : -l50.b(this.e);
    }

    public final Size f() {
        return t25.i(this.c) ? new Size(this.b.height(), this.b.width()) : new Size(this.b.width(), this.b.height());
    }

    public PreviewView$d g() {
        return this.h;
    }

    public Matrix h(Size size, int i2) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.d);
        matrix.postConcat(j(size, i2));
        return matrix;
    }

    public Rect i() {
        return this.b;
    }

    public Matrix j(Size size, int i2) {
        hw3.i(m());
        Matrix matrixD = t25.d(new RectF(this.b), n(size) ? new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, size.getWidth(), size.getHeight()) : d(size, i2), this.c);
        if (this.f && this.g) {
            boolean zI = t25.i(this.c);
            Rect rect = this.b;
            if (zI) {
                matrixD.preScale(1.0f, -1.0f, rect.centerX(), this.b.centerY());
                return matrixD;
            }
            matrixD.preScale(-1.0f, 1.0f, rect.centerX(), this.b.centerY());
        }
        return matrixD;
    }

    public Matrix k() {
        hw3.i(m());
        RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, this.a.getWidth(), this.a.getHeight());
        return t25.d(rectF, rectF, e());
    }

    public final RectF l(Size size, int i2) {
        hw3.i(m());
        Matrix matrixJ = j(size, i2);
        RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, this.a.getWidth(), this.a.getHeight());
        matrixJ.mapRect(rectF);
        return rectF;
    }

    public final boolean m() {
        return (this.b == null || this.a == null || !(!this.g || this.e != -1)) ? false : true;
    }

    public boolean n(Size size) {
        return t25.k(size, true, f(), false);
    }

    public void o(int i2, int i3) {
        if (this.g) {
            this.c = i2;
            this.e = i3;
        }
    }

    public void q(PreviewView$d previewView$d) {
        this.h = previewView$d;
    }

    public void r(wt4$h wt4_h, Size size, boolean z) {
        wn2.a("PreviewTransform", "Transformation info set: " + wt4_h + " " + size + " " + z);
        this.b = wt4_h.a();
        this.c = wt4_h.b();
        this.e = wt4_h.d();
        this.a = size;
        this.f = z;
        this.g = wt4_h.e();
        this.d = wt4_h.c();
    }

    public void s(Size size, int i2, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            wn2.l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(k());
            } else {
                Display display = view.getDisplay();
                boolean z = false;
                boolean z2 = (!this.g || display == null || display.getRotation() == this.e) ? false : true;
                if (!this.g && e() != 0) {
                    z = true;
                }
                if (z2 || z) {
                    wn2.c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFL = l(size, i2);
            view.setPivotX(BitmapDescriptorFactory.HUE_RED);
            view.setPivotY(BitmapDescriptorFactory.HUE_RED);
            view.setScaleX(rectFL.width() / this.a.getWidth());
            view.setScaleY(rectFL.height() / this.a.getHeight());
            view.setTranslationX(rectFL.left - view.getLeft());
            view.setTranslationY(rectFL.top - view.getTop());
        }
    }
}
