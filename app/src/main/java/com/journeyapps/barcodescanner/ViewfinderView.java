package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.umeng.analytics.pro.bc;
import defpackage.o04;
import defpackage.p24;
import defpackage.xi4;
import defpackage.z74;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ViewfinderView extends View {
    public static final int[] n = {0, 64, bc.d, 192, 255, 192, bc.d, 64};
    public final Paint a;
    public Bitmap b;
    public int c;
    public final int d;
    public final int e;
    public final int f;
    public boolean g;
    public int h;
    public List i;
    public List j;
    public a k;
    public Rect l;
    public xi4 m;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p24.f);
        this.c = typedArrayObtainStyledAttributes.getColor(p24.k, resources.getColor(o04.d));
        this.d = typedArrayObtainStyledAttributes.getColor(p24.h, resources.getColor(o04.b));
        this.e = typedArrayObtainStyledAttributes.getColor(p24.i, resources.getColor(o04.c));
        this.f = typedArrayObtainStyledAttributes.getColor(p24.g, resources.getColor(o04.a));
        this.g = typedArrayObtainStyledAttributes.getBoolean(p24.j, true);
        typedArrayObtainStyledAttributes.recycle();
        this.h = 0;
        this.i = new ArrayList(20);
        this.j = new ArrayList(20);
    }

    public void a(z74 z74Var) {
        if (this.i.size() < 20) {
            this.i.add(z74Var);
        }
    }

    public void b() {
        a aVar = this.k;
        if (aVar == null) {
            return;
        }
        Rect framingRect = aVar.getFramingRect();
        xi4 previewSize = this.k.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.l = framingRect;
        this.m = previewSize;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        xi4 xi4Var;
        b();
        Rect rect = this.l;
        if (rect == null || (xi4Var = this.m) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.a.setColor(this.b != null ? this.d : this.c);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, this.a);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.a);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.a);
        canvas.drawRect(0.0f, rect.bottom + 1, f, height, this.a);
        if (this.b != null) {
            this.a.setAlpha(160);
            canvas.drawBitmap(this.b, (Rect) null, rect, this.a);
            return;
        }
        if (this.g) {
            this.a.setColor(this.e);
            Paint paint = this.a;
            int[] iArr = n;
            paint.setAlpha(iArr[this.h]);
            this.h = (this.h + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.a);
        }
        float width2 = getWidth() / xi4Var.a;
        float height2 = getHeight() / xi4Var.b;
        if (!this.j.isEmpty()) {
            this.a.setAlpha(80);
            this.a.setColor(this.f);
            for (z74 z74Var : this.j) {
                canvas.drawCircle((int) (z74Var.c() * width2), (int) (z74Var.d() * height2), 3.0f, this.a);
            }
            this.j.clear();
        }
        if (!this.i.isEmpty()) {
            this.a.setAlpha(160);
            this.a.setColor(this.f);
            for (z74 z74Var2 : this.i) {
                canvas.drawCircle((int) (z74Var2.c() * width2), (int) (z74Var2.d() * height2), 6.0f, this.a);
            }
            List list = this.i;
            List list2 = this.j;
            this.i = list2;
            this.j = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(a aVar) {
        this.k = aVar;
        aVar.i(new ViewfinderView$a(this));
    }

    public void setLaserVisibility(boolean z) {
        this.g = z;
    }

    public void setMaskColor(int i) {
        this.c = i;
    }
}
