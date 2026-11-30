package com.tencent.liteav.videoproducer.capture;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.liteav.base.util.Size;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c {
    private Size d = null;
    public int a = 0;
    public boolean b = false;
    private FaceRect e = null;
    private int f = 0;
    private long g = 0;
    private final LinkedList<FaceRect> c = new LinkedList<>();

    public final void a(List<Rect> list, Rect rect, Rect rect2) {
        Size size;
        int i;
        int i2;
        if (list.size() <= 0 || (size = this.d) == null || size.width <= 0 || size.height <= 0 || rect == null || rect.width() <= 0 || rect.height() <= 0 || rect2 == null || rect2.width() <= 0 || rect2.height() <= 0) {
            return;
        }
        Rect rectA = a(list);
        Size size2 = this.d;
        int i3 = size2.width;
        int i4 = size2.height;
        float f = i3 > i4 ? i3 / i4 : i4 / i3;
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f2 = iWidth;
        float f3 = iHeight;
        if (f > f2 / f3) {
            i2 = (int) (f2 / f);
            i = iWidth;
        } else {
            i = (int) (f3 * f);
            i2 = iHeight;
        }
        int iAbs = Math.abs(i - iWidth);
        int iAbs2 = Math.abs(i2 - iHeight);
        float fWidth = f2 / rect2.width();
        RectF rectF = new RectF((rectA.left - rect2.left) * fWidth, (rectA.top - rect2.top) * fWidth, rect.right - ((rect2.right - rectA.right) * fWidth), rect.bottom - ((rect2.bottom - rectA.bottom) * fWidth));
        Matrix matrix = new Matrix();
        matrix.postTranslate((-iAbs) / 2.0f, (-iAbs2) / 2.0f);
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        Size size3 = this.d;
        matrix.postScale(size3.height / i2, size3.width / i);
        matrix.postScale(1.0f, this.b ? -1.0f : 1.0f);
        matrix.postRotate(this.a);
        Size size4 = this.d;
        matrix.postTranslate(size4.height / 2.0f, size4.width / 2.0f);
        Size size5 = this.d;
        matrix.postScale(fWidth, fWidth, size5.height / 2.0f, size5.width / 2.0f);
        matrix.mapRect(rectF);
        synchronized (this) {
            this.c.clear();
            this.c.addLast(new FaceRect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.width()), Math.round(rectF.height())));
        }
    }

    public final synchronized void b() {
        this.c.clear();
        this.e = null;
        this.f = 0;
        this.g = 0L;
    }

    public final void a(List<Rect> list, float f) {
        Size size;
        if (list.size() <= 0 || (size = this.d) == null || size.width <= 0 || size.height <= 0) {
            return;
        }
        RectF rectF = new RectF(a(list));
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, this.b ? -1.0f : 1.0f);
        matrix.postRotate(this.a);
        Size size2 = this.d;
        matrix.postScale(size2.height / 2000.0f, size2.width / 2000.0f);
        matrix.postScale(f, f);
        Size size3 = this.d;
        matrix.postTranslate(size3.height / 2.0f, size3.width / 2.0f);
        matrix.mapRect(rectF);
        synchronized (this) {
            this.c.clear();
            this.c.addLast(new FaceRect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.width()), Math.round(rectF.height())));
        }
    }

    public final void a(int i, int i2) {
        this.d = new Size(i, i2);
    }

    private static Rect a(List<Rect> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        Rect rect = list.get(0);
        for (Rect rect2 : list) {
            if (rect2.width() * rect2.height() > rect.width() * rect.height()) {
                rect = rect2;
            }
        }
        return rect;
    }

    public final synchronized FaceRect a() {
        if (this.c.size() > 0) {
            FaceRect faceRectRemoveFirst = this.c.removeFirst();
            this.e = faceRectRemoveFirst;
            this.f = 0;
            this.g = 0L;
            return faceRectRemoveFirst;
        }
        if (this.e == null) {
            return null;
        }
        if (this.g == 0) {
            this.g = System.currentTimeMillis();
        }
        this.f++;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
        if (this.f <= 5 && jCurrentTimeMillis < 400) {
            return this.e;
        }
        this.e = null;
        return null;
    }
}
