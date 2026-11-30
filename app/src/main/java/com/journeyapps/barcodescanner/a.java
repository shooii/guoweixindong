package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder$Callback;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.TextureView$SurfaceTextureListener;
import android.view.ViewGroup;
import android.view.WindowManager;
import defpackage.a50;
import defpackage.ax3;
import defpackage.b94;
import defpackage.c60;
import defpackage.c94;
import defpackage.d85;
import defpackage.g14;
import defpackage.i60;
import defpackage.j90;
import defpackage.m21;
import defpackage.p24;
import defpackage.uk5;
import defpackage.wp1;
import defpackage.xi4;
import defpackage.xm5;
import defpackage.yp1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class a extends ViewGroup {
    public static final String A = "a";
    public a50 a;
    public WindowManager b;
    public Handler c;
    public boolean d;
    public SurfaceView e;
    public TextureView f;
    public boolean g;
    public c94 h;
    public int i;
    public List j;
    public m21 k;
    public c60 l;
    public xi4 m;
    public xi4 n;
    public Rect o;
    public xi4 p;
    public Rect q;
    public Rect r;
    public xi4 s;
    public double t;
    public ax3 u;
    public boolean v;
    public final SurfaceHolder$Callback w;
    public final Handler$Callback x;
    public b94 y;
    public final a$f z;

    public a(Context context) {
        super(context);
        this.d = false;
        this.g = false;
        this.i = -1;
        this.j = new ArrayList();
        this.l = new c60();
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = 0.1d;
        this.u = null;
        this.v = false;
        this.w = new a$b(this);
        this.x = new a$c(this);
        this.y = new a$d(this);
        this.z = new a$e(this);
        p(context, null, 0, 0);
    }

    public static /* synthetic */ xi4 a(a aVar, xi4 xi4Var) {
        aVar.p = xi4Var;
        return xi4Var;
    }

    public static /* synthetic */ void b(a aVar) {
        aVar.C();
    }

    public static /* synthetic */ String c() {
        return A;
    }

    public static /* synthetic */ void d(a aVar, xi4 xi4Var) {
        aVar.w(xi4Var);
    }

    public static /* synthetic */ a$f e(a aVar) {
        return aVar.z;
    }

    public static /* synthetic */ Handler f(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ void g(a aVar) {
        aVar.z();
    }

    private int getDisplayRotation() {
        return this.b.getDefaultDisplay().getRotation();
    }

    public static /* synthetic */ List h(a aVar) {
        return aVar.j;
    }

    public final void A() {
        if (this.d) {
            TextureView textureView = new TextureView(getContext());
            this.f = textureView;
            textureView.setSurfaceTextureListener(D());
            addView(this.f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.e = surfaceView;
        surfaceView.getHolder().addCallback(this.w);
        addView(this.e);
    }

    public final void B(i60 i60Var) {
        a50 a50Var;
        if (this.g || (a50Var = this.a) == null) {
            return;
        }
        a50Var.w(i60Var);
        this.a.y();
        this.g = true;
        x();
        this.z.e();
    }

    public final void C() {
        Rect rect;
        xi4 xi4Var = this.p;
        if (xi4Var == null || this.n == null || (rect = this.o) == null) {
            return;
        }
        if (this.e != null && xi4Var.equals(new xi4(rect.width(), this.o.height()))) {
            B(new i60(this.e.getHolder()));
            return;
        }
        TextureView textureView = this.f;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.n != null) {
            this.f.setTransform(l(new xi4(this.f.getWidth(), this.f.getHeight()), this.n));
        }
        B(new i60(this.f.getSurfaceTexture()));
    }

    public final TextureView$SurfaceTextureListener D() {
        return new a$a(this);
    }

    public a50 getCameraInstance() {
        return this.a;
    }

    public c60 getCameraSettings() {
        return this.l;
    }

    public Rect getFramingRect() {
        return this.q;
    }

    public xi4 getFramingRectSize() {
        return this.s;
    }

    public double getMarginFraction() {
        return this.t;
    }

    public Rect getPreviewFramingRect() {
        return this.r;
    }

    public ax3 getPreviewScalingStrategy() {
        ax3 ax3Var = this.u;
        if (ax3Var != null) {
            return ax3Var;
        }
        return this.f != null ? new j90() : new wp1();
    }

    public xi4 getPreviewSize() {
        return this.n;
    }

    public void i(a$f a_f) {
        this.j.add(a_f);
    }

    public final void j() {
        xi4 xi4Var;
        m21 m21Var;
        xi4 xi4Var2 = this.m;
        if (xi4Var2 == null || (xi4Var = this.n) == null || (m21Var = this.k) == null) {
            this.r = null;
            this.q = null;
            this.o = null;
            uk5.a("containerSize or previewSize is not set yet");
            return;
        }
        int i = xi4Var.a;
        int i2 = xi4Var.b;
        int i3 = xi4Var2.a;
        int i4 = xi4Var2.b;
        Rect rectD = m21Var.d(xi4Var);
        if (rectD.width() <= 0 || rectD.height() <= 0) {
            return;
        }
        this.o = rectD;
        this.q = k(new Rect(0, 0, i3, i4), this.o);
        Rect rect = new Rect(this.q);
        Rect rect2 = this.o;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i) / this.o.width(), (rect.top * i2) / this.o.height(), (rect.right * i) / this.o.width(), (rect.bottom * i2) / this.o.height());
        this.r = rect3;
        if (rect3.width() > 0 && this.r.height() > 0) {
            this.z.a();
            return;
        }
        this.r = null;
        this.q = null;
        Log.w(A, "Preview frame is too small");
    }

    public Rect k(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.s != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.s.a) / 2), Math.max(0, (rect3.height() - this.s.b) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.t, ((double) rect3.height()) * this.t);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    public Matrix l(xi4 xi4Var, xi4 xi4Var2) {
        float f;
        float f2 = xi4Var.a / xi4Var.b;
        float f3 = xi4Var2.a / xi4Var2.b;
        float f4 = 1.0f;
        if (f2 < f3) {
            float f5 = f3 / f2;
            f = 1.0f;
            f4 = f5;
        } else {
            f = f2 / f3;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f4, f);
        int i = xi4Var.a;
        int i2 = xi4Var.b;
        matrix.postTranslate((i - (i * f4)) / 2.0f, (i2 - (i2 * f)) / 2.0f);
        return matrix;
    }

    public final void m(xi4 xi4Var) {
        this.m = xi4Var;
        a50 a50Var = this.a;
        if (a50Var == null || a50Var.n() != null) {
            return;
        }
        m21 m21Var = new m21(getDisplayRotation(), xi4Var);
        this.k = m21Var;
        m21Var.e(getPreviewScalingStrategy());
        this.a.u(this.k);
        this.a.m();
        boolean z = this.v;
        if (z) {
            this.a.x(z);
        }
    }

    public a50 n() {
        a50 a50Var = new a50(getContext());
        a50Var.t(this.l);
        return a50Var;
    }

    public final void o() {
        if (this.a != null) {
            Log.w(A, "initCamera called twice");
            return;
        }
        a50 a50VarN = n();
        this.a = a50VarN;
        a50VarN.v(this.c);
        this.a.r();
        this.i = getDisplayRotation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        A();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m(new xi4(i3 - i, i4 - i2));
        SurfaceView surfaceView = this.e;
        if (surfaceView == null) {
            TextureView textureView = this.f;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.o;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.v);
        return bundle;
    }

    public final void p(Context context, AttributeSet attributeSet, int i, int i2) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        q(attributeSet);
        this.b = (WindowManager) context.getSystemService("window");
        this.c = new Handler(this.x);
        this.h = new c94();
    }

    public void q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p24.a);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(p24.c, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(p24.b, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.s = new xi4(dimension, dimension2);
        }
        this.d = typedArrayObtainStyledAttributes.getBoolean(p24.e, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(p24.d, -1);
        if (integer == 1) {
            this.u = new j90();
        } else if (integer == 2) {
            this.u = new wp1();
        } else if (integer == 3) {
            this.u = new yp1();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean r() {
        return this.a != null;
    }

    public boolean s() {
        a50 a50Var = this.a;
        return a50Var == null || a50Var.p();
    }

    public void setCameraSettings(c60 c60Var) {
        this.l = c60Var;
    }

    public void setFramingRectSize(xi4 xi4Var) {
        this.s = xi4Var;
    }

    public void setMarginFraction(double d) {
        if (d < 0.5d) {
            this.t = d;
        } else {
            xm5.a("The margin fraction must be less than 0.5");
        }
    }

    public void setPreviewScalingStrategy(ax3 ax3Var) {
        this.u = ax3Var;
    }

    public void setTorch(boolean z) {
        this.v = z;
        a50 a50Var = this.a;
        if (a50Var != null) {
            a50Var.x(z);
        }
    }

    public void setUseTextureView(boolean z) {
        this.d = z;
    }

    public boolean t() {
        return this.g;
    }

    public void u() {
        TextureView textureView;
        SurfaceView surfaceView;
        d85.a();
        this.i = -1;
        a50 a50Var = this.a;
        if (a50Var != null) {
            a50Var.l();
            this.a = null;
            this.g = false;
        } else {
            this.c.sendEmptyMessage(g14.c);
        }
        if (this.p == null && (surfaceView = this.e) != null) {
            surfaceView.getHolder().removeCallback(this.w);
        }
        if (this.p == null && (textureView = this.f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.m = null;
        this.n = null;
        this.r = null;
        this.h.f();
        this.z.d();
    }

    public void v() {
        a50 cameraInstance = getCameraInstance();
        u();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.p() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public final void w(xi4 xi4Var) {
        this.n = xi4Var;
        if (this.m != null) {
            j();
            requestLayout();
            C();
        }
    }

    public void y() {
        d85.a();
        o();
        if (this.p != null) {
            C();
        } else {
            SurfaceView surfaceView = this.e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.w);
            } else {
                TextureView textureView = this.f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        D().onSurfaceTextureAvailable(this.f.getSurfaceTexture(), this.f.getWidth(), this.f.getHeight());
                    } else {
                        this.f.setSurfaceTextureListener(D());
                    }
                }
            }
        }
        requestLayout();
        this.h.e(getContext(), this.y);
    }

    public final void z() {
        if (!r() || getDisplayRotation() == this.i) {
            return;
        }
        u();
        y();
    }

    public void x() {
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        this.g = false;
        this.i = -1;
        this.j = new ArrayList();
        this.l = new c60();
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = 0.1d;
        this.u = null;
        this.v = false;
        this.w = new a$b(this);
        this.x = new a$c(this);
        this.y = new a$d(this);
        this.z = new a$e(this);
        p(context, attributeSet, 0, 0);
    }
}
