package androidx.camera.view;

import android.R$color;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnLayoutChangeListener;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout$LayoutParams;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.lifecycle.l;
import defpackage.b11;
import defpackage.b40;
import defpackage.ex3;
import defpackage.f33;
import defpackage.fx3;
import defpackage.i62$i;
import defpackage.ik5;
import defpackage.kx3;
import defpackage.mk0;
import defpackage.my2;
import defpackage.ni5;
import defpackage.no3;
import defpackage.qd4;
import defpackage.r24;
import defpackage.t25;
import defpackage.va5;
import defpackage.vb5;
import defpackage.vb5$a;
import defpackage.w40;
import defpackage.wn2;
import defpackage.wt4;
import defpackage.ww3$c;
import defpackage.wy4;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PreviewView extends FrameLayout {
    public static final PreviewView$c o = PreviewView$c.PERFORMANCE;
    public PreviewView$c a;
    public c b;
    public final qd4 c;
    public final b d;
    public boolean e;
    public final f33 f;
    public final AtomicReference g;
    public kx3 h;
    public final ni5 i;
    public w40 j;
    public MotionEvent k;
    public final PreviewView$b l;
    public final View$OnLayoutChangeListener m;
    public final ww3$c n;

    public PreviewView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        PreviewView$c previewView$c = o;
        this.a = previewView$c;
        b bVar = new b();
        this.d = bVar;
        this.e = true;
        this.f = new f33(PreviewView$e.IDLE);
        this.g = new AtomicReference();
        this.h = new kx3(bVar);
        this.l = new PreviewView$b(this);
        this.m = new ex3(this);
        this.n = new PreviewView$a(this);
        wy4.b();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r24.a, i, i2);
        va5.b0(this, context, r24.a, attributeSet, typedArrayObtainStyledAttributes, i, i2);
        try {
            setScaleType(PreviewView$d.fromId(typedArrayObtainStyledAttributes.getInteger(r24.c, bVar.g().getId())));
            setImplementationMode(PreviewView$c.fromId(typedArrayObtainStyledAttributes.getInteger(r24.b, previewView$c.getId())));
            typedArrayObtainStyledAttributes.recycle();
            this.i = new ni5(context, new fx3(this));
            if (getBackground() == null) {
                setBackgroundColor(mk0.b(getContext(), R$color.black));
            }
            qd4 qd4Var = new qd4(context);
            this.c = qd4Var;
            qd4Var.setLayoutParams(new LinearLayout$LayoutParams(-1, -1));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static /* synthetic */ void a(PreviewView previewView, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        previewView.getClass();
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        previewView.d();
        previewView.b(true);
    }

    public static boolean e(c cVar, wt4 wt4Var, PreviewView$c previewView$c) {
        return (cVar instanceof d) && !f(wt4Var, previewView$c);
    }

    public static boolean f(wt4 wt4Var, PreviewView$c previewView$c) {
        boolean zEquals = wt4Var.m().l().t().equals("androidx.camera.camera2.legacy");
        boolean z = (b11.b(SurfaceViewStretchedQuirk.class) == null && b11.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (zEquals || z) {
            return true;
        }
        int iOrdinal = previewView$c.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        b.a("Invalid implementation mode: ", previewView$c);
        return false;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private i62$i getScreenFlashInternal() {
        return this.c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    ik5.a("Unexpected scale type: ", getScaleType());
                    return 0;
                }
            }
        }
        return i;
    }

    private void setScreenFlashUiInfo(i62$i i62_i) {
        wn2.a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public final void b(boolean z) {
        wy4.b();
        getViewPort();
    }

    public vb5 c(int i) {
        wy4.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new vb5$a(new Rational(getWidth(), getHeight()), i).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    public void d() {
        wy4.b();
        if (this.b != null) {
            i();
            this.b.h();
        }
        this.h.f(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public void g() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.l, new Handler(Looper.getMainLooper()));
    }

    public Bitmap getBitmap() {
        wy4.b();
        c cVar = this.b;
        if (cVar == null) {
            return null;
        }
        return cVar.a();
    }

    public b40 getController() {
        wy4.b();
        return null;
    }

    public Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        return display != null ? display : getDisplay();
    }

    public PreviewView$c getImplementationMode() {
        wy4.b();
        return this.a;
    }

    public my2 getMeteringPointFactory() {
        wy4.b();
        return this.h;
    }

    public no3 getOutputTransform() {
        Matrix matrixJ;
        wy4.b();
        try {
            matrixJ = this.d.j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixJ = null;
        }
        Rect rectI = this.d.i();
        if (matrixJ == null || rectI == null) {
            wn2.a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixJ.preConcat(t25.b(rectI));
        if (this.b instanceof e) {
            matrixJ.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            wn2.l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new no3(matrixJ, new Size(rectI.width(), rectI.height()));
    }

    public l getPreviewStreamState() {
        return this.f;
    }

    public PreviewView$d getScaleType() {
        wy4.b();
        return this.d.g();
    }

    public i62$i getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        wy4.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.d.h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public ww3$c getSurfaceProvider() {
        wy4.b();
        return this.n;
    }

    public vb5 getViewPort() {
        wy4.b();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        return c(defaultDisplay.getRotation());
    }

    public void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.l);
    }

    public void i() {
        Display defaultDisplay;
        w40 w40Var;
        if (!this.e || (defaultDisplay = getDefaultDisplay()) == null || (w40Var = this.j) == null) {
            return;
        }
        this.d.o(w40Var.u(defaultDisplay.getRotation()), defaultDisplay.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            g();
        }
        addOnLayoutChangeListener(this.m);
        c cVar = this.b;
        if (cVar != null) {
            cVar.d();
        }
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.m);
        c cVar = this.b;
        if (cVar != null) {
            cVar.e();
        }
        if (isInEditMode()) {
            return;
        }
        h();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        this.k = null;
        return super.performClick();
    }

    public void setController(b40 b40Var) {
        wy4.b();
        b(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(PreviewView$c previewView$c) {
        wy4.b();
        this.a = previewView$c;
        PreviewView$c previewView$c2 = PreviewView$c.PERFORMANCE;
    }

    public void setScaleType(PreviewView$d previewView$d) {
        wy4.b();
        this.d.q(previewView$d);
        d();
        b(false);
    }

    public void setScreenFlashOverlayColor(int i) {
        this.c.setBackgroundColor(i);
    }

    public void setScreenFlashWindow(Window window) {
        wy4.b();
        this.c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreviewView(Context context) {
        this(context, null);
    }
}
