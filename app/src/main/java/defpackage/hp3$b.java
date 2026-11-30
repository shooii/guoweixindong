package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.AsyncTask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hp3$b {
    public final List a;
    public final Bitmap b;
    public final List c;
    public int d;
    public int e;
    public int f;
    public final List g;
    public Rect h;

    public hp3$b(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = 16;
        this.e = 12544;
        this.f = -1;
        ArrayList arrayList2 = new ArrayList();
        this.g = arrayList2;
        if (bitmap == null || bitmap.isRecycled()) {
            xm5.a("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(hp3.f);
        this.b = bitmap;
        this.a = null;
        arrayList.add(ew4.e);
        arrayList.add(ew4.f);
        arrayList.add(ew4.g);
        arrayList.add(ew4.h);
        arrayList.add(ew4.i);
        arrayList.add(ew4.j);
    }

    public hp3 a() {
        List listD;
        Bitmap bitmap = this.b;
        hp3$c[] hp3_cArr = null;
        if (bitmap != null) {
            Bitmap bitmapD = d(bitmap);
            Rect rect = this.h;
            if (bitmapD != this.b && rect != null) {
                double width = ((double) bitmapD.getWidth()) / ((double) this.b.getWidth());
                rect.left = (int) Math.floor(((double) rect.left) * width);
                rect.top = (int) Math.floor(((double) rect.top) * width);
                rect.right = Math.min((int) Math.ceil(((double) rect.right) * width), bitmapD.getWidth());
                rect.bottom = Math.min((int) Math.ceil(((double) rect.bottom) * width), bitmapD.getHeight());
            }
            int[] iArrC = c(bitmapD);
            int i = this.d;
            if (!this.g.isEmpty()) {
                List list = this.g;
                hp3_cArr = (hp3$c[]) list.toArray(new hp3$c[list.size()]);
            }
            qf0 qf0Var = new qf0(iArrC, i, hp3_cArr);
            if (bitmapD != this.b) {
                bitmapD.recycle();
            }
            listD = qf0Var.d();
        } else {
            listD = this.a;
            if (listD == null) {
                mj5.a();
                return null;
            }
        }
        hp3 hp3Var = new hp3(listD, this.c);
        hp3Var.c();
        return hp3Var;
    }

    public AsyncTask b(hp3$d hp3_d) {
        if (hp3_d != null) {
            return new hp3$b$a(this, hp3_d).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.b);
        }
        xm5.a("listener can not be null");
        return null;
    }

    public final int[] c(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Rect rect = this.h;
        if (rect == null) {
            return iArr;
        }
        int iWidth = rect.width();
        int iHeight = this.h.height();
        int[] iArr2 = new int[iWidth * iHeight];
        for (int i = 0; i < iHeight; i++) {
            Rect rect2 = this.h;
            System.arraycopy(iArr, ((rect2.top + i) * width) + rect2.left, iArr2, i * iWidth, iWidth);
        }
        return iArr2;
    }

    public final Bitmap d(Bitmap bitmap) {
        int iMax;
        int i;
        double dSqrt = -1.0d;
        if (this.e > 0) {
            int width = bitmap.getWidth() * bitmap.getHeight();
            int i2 = this.e;
            if (width > i2) {
                dSqrt = Math.sqrt(((double) i2) / ((double) width));
            }
        } else if (this.f > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i = this.f)) {
            dSqrt = ((double) i) / ((double) iMax);
        }
        return dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
    }
}
