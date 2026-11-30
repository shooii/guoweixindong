package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector$OnDoubleTapListener;
import android.view.View$OnClickListener;
import android.view.View$OnLongClickListener;
import android.widget.ImageView$ScaleType;
import defpackage.bc;
import defpackage.bm3;
import defpackage.dm3;
import defpackage.gt3;
import defpackage.hm3;
import defpackage.im3;
import defpackage.om3;
import defpackage.pm3;
import defpackage.zl3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PhotoView extends bc {
    public gt3 d;
    public ImageView$ScaleType e;

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }

    public final void c() {
        this.d = new gt3(this);
        super.setScaleType(ImageView$ScaleType.MATRIX);
        ImageView$ScaleType imageView$ScaleType = this.e;
        if (imageView$ScaleType != null) {
            setScaleType(imageView$ScaleType);
            this.e = null;
        }
    }

    public gt3 getAttacher() {
        return this.d;
    }

    public RectF getDisplayRect() {
        return this.d.B();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.d.E();
    }

    public float getMaximumScale() {
        return this.d.H();
    }

    public float getMediumScale() {
        return this.d.I();
    }

    public float getMinimumScale() {
        return this.d.J();
    }

    public float getScale() {
        return this.d.K();
    }

    @Override // android.widget.ImageView
    public ImageView$ScaleType getScaleType() {
        return this.d.L();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.d.O(z);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.d.l0();
        }
        return frame;
    }

    @Override // defpackage.bc, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        gt3 gt3Var = this.d;
        if (gt3Var != null) {
            gt3Var.l0();
        }
    }

    @Override // defpackage.bc, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        gt3 gt3Var = this.d;
        if (gt3Var != null) {
            gt3Var.l0();
        }
    }

    @Override // defpackage.bc, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        gt3 gt3Var = this.d;
        if (gt3Var != null) {
            gt3Var.l0();
        }
    }

    public void setMaximumScale(float f) {
        this.d.Q(f);
    }

    public void setMediumScale(float f) {
        this.d.R(f);
    }

    public void setMinimumScale(float f) {
        this.d.S(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View$OnClickListener view$OnClickListener) {
        this.d.T(view$OnClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector$OnDoubleTapListener gestureDetector$OnDoubleTapListener) {
        this.d.U(gestureDetector$OnDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View$OnLongClickListener view$OnLongClickListener) {
        this.d.V(view$OnLongClickListener);
    }

    public void setOnMatrixChangeListener(zl3 zl3Var) {
        this.d.W(zl3Var);
    }

    public void setOnOutsidePhotoTapListener(bm3 bm3Var) {
        this.d.X(bm3Var);
    }

    public void setOnPhotoTapListener(dm3 dm3Var) {
        this.d.Y(dm3Var);
    }

    public void setOnScaleChangeListener(hm3 hm3Var) {
        this.d.Z(hm3Var);
    }

    public void setOnSingleFlingListener(im3 im3Var) {
        this.d.a0(im3Var);
    }

    public void setOnViewDragListener(om3 om3Var) {
        this.d.b0(om3Var);
    }

    public void setOnViewTapListener(pm3 pm3Var) {
        this.d.c0(pm3Var);
    }

    public void setRotationBy(float f) {
        this.d.d0(f);
    }

    public void setRotationTo(float f) {
        this.d.e0(f);
    }

    public void setScale(float f) {
        this.d.f0(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView$ScaleType imageView$ScaleType) {
        gt3 gt3Var = this.d;
        if (gt3Var == null) {
            this.e = imageView$ScaleType;
        } else {
            gt3Var.i0(imageView$ScaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.d.j0(i);
    }

    public void setZoomable(boolean z) {
        this.d.k0(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context) {
        this(context, null);
    }
}
