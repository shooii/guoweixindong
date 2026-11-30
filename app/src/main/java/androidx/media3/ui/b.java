package androidx.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.f85;
import defpackage.w24;
import defpackage.wv0;
import defpackage.xv0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b extends View implements e {
    public int A;
    public long B;
    public int C;
    public Rect D;
    public ValueAnimator E;
    public float F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public long K;
    public long L;
    public int M;
    public long[] N;
    public boolean[] O;
    public final Rect a;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Drawable k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final StringBuilder u;
    public final Formatter v;
    public final Runnable w;
    public final CopyOnWriteArraySet x;
    public final Point y;
    public final float z;

    public b(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2, int i2) {
        super(context, attributeSet, i);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        Paint paint3 = new Paint();
        this.g = paint3;
        Paint paint4 = new Paint();
        this.h = paint4;
        Paint paint5 = new Paint();
        this.i = paint5;
        Paint paint6 = new Paint();
        this.j = paint6;
        paint6.setAntiAlias(true);
        this.x = new CopyOnWriteArraySet();
        this.y = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.z = f;
        this.t = e(f, -50);
        int iE = e(f, 4);
        int iE2 = e(f, 26);
        int iE3 = e(f, 4);
        int iE4 = e(f, 12);
        int iE5 = e(f, 0);
        int iE6 = e(f, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, w24.c, i, i2);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(w24.n);
                this.k = drawable;
                if (drawable != null) {
                    drawable.setLayoutDirection(getLayoutDirection());
                    iE2 = Math.max(drawable.getMinimumHeight(), iE2);
                }
                this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(w24.g, iE);
                this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(w24.p, iE2);
                this.n = typedArrayObtainStyledAttributes.getInt(w24.f, 0);
                this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(w24.e, iE3);
                iE4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(w24.o, iE4);
                this.p = iE4;
                iE5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(w24.l, iE5);
                this.q = iE5;
                iE6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(w24.m, iE6);
                this.r = iE6;
                int i3 = typedArrayObtainStyledAttributes.getInt(w24.j, -1);
                int i4 = typedArrayObtainStyledAttributes.getInt(w24.k, -1);
                int i5 = typedArrayObtainStyledAttributes.getInt(w24.h, -855638017);
                int i6 = typedArrayObtainStyledAttributes.getInt(w24.q, 872415231);
                int i7 = typedArrayObtainStyledAttributes.getInt(w24.d, -1291845888);
                int i8 = typedArrayObtainStyledAttributes.getInt(w24.i, 872414976);
                paint.setColor(i3);
                paint6.setColor(i4);
                paint2.setColor(i5);
                paint3.setColor(i6);
                paint4.setColor(i7);
                paint5.setColor(i8);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.l = iE;
            this.m = iE2;
            this.n = 0;
            this.o = iE3;
            this.p = iE4;
            this.q = iE5;
            this.r = iE6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.u = sb;
        this.v = new Formatter(sb, Locale.getDefault());
        this.w = new wv0(this);
        Drawable drawable2 = this.k;
        if (drawable2 != null) {
            this.s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.s = (Math.max(iE5, Math.max(iE4, iE6)) + 1) / 2;
        }
        this.F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.E = valueAnimator;
        valueAnimator.addUpdateListener(new xv0(this));
        this.J = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static /* synthetic */ void c(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.invalidate(bVar.a);
    }

    public static /* synthetic */ void d(b bVar) {
        bVar.s(false);
    }

    public static int e(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    private long getPositionIncrement() {
        long j = this.B;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.J;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / ((long) this.A);
    }

    private String getProgressText() {
        return f85.m0(this.u, this.v, this.K);
    }

    private long getScrubberPosition() {
        if (this.b.width() <= 0 || this.J == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.d.width()) * this.J) / ((long) this.b.width());
    }

    public static int l(float f, int i) {
        return (int) (i / f);
    }

    @Override // androidx.media3.ui.e
    public void a(e$a e_a) {
        fw3.n(e_a);
        this.x.add(e_a);
    }

    @Override // androidx.media3.ui.e
    public void b(long[] jArr, boolean[] zArr, int i) {
        fw3.d(i == 0 || !(jArr == null || zArr == null));
        this.M = i;
        this.N = jArr;
        this.O = zArr;
        t();
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        u();
    }

    public final void f(Canvas canvas) {
        int i;
        if (this.J <= 0) {
            return;
        }
        Rect rect = this.d;
        int iN = f85.n(rect.right, rect.left, this.b.right);
        int iCenterY = this.d.centerY();
        Drawable drawable = this.k;
        if (drawable == null) {
            if (this.H || isFocused()) {
                i = this.r;
            } else {
                i = isEnabled() ? this.p : this.q;
            }
            canvas.drawCircle(iN, iCenterY, (int) ((i * this.F) / 2.0f), this.j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.F)) / 2;
        int intrinsicHeight = ((int) (this.k.getIntrinsicHeight() * this.F)) / 2;
        this.k.setBounds(iN - intrinsicWidth, iCenterY - intrinsicHeight, iN + intrinsicWidth, iCenterY + intrinsicHeight);
        this.k.draw(canvas);
    }

    public final void g(Canvas canvas) {
        int iHeight = this.b.height();
        int iCenterY = this.b.centerY() - (iHeight / 2);
        int i = iHeight + iCenterY;
        if (this.J <= 0) {
            Rect rect = this.b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i, this.g);
            return;
        }
        Rect rect2 = this.c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int iMax = Math.max(Math.max(this.b.left, i3), this.d.right);
        int i4 = this.b.right;
        if (iMax < i4) {
            canvas.drawRect(iMax, iCenterY, i4, i, this.g);
        }
        int iMax2 = Math.max(i2, this.d.right);
        if (i3 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i3, i, this.f);
        }
        if (this.d.width() > 0) {
            Rect rect3 = this.d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i, this.e);
        }
        if (this.M == 0) {
            return;
        }
        long[] jArr = (long[]) fw3.n(this.N);
        boolean[] zArr = (boolean[]) fw3.n(this.O);
        int i5 = this.o / 2;
        for (int i6 = 0; i6 < this.M; i6++) {
            int iWidth = ((int) ((((long) this.b.width()) * f85.o(jArr[i6], 0L, this.J)) / this.J)) - i5;
            Rect rect4 = this.b;
            int iMin = rect4.left + Math.min(rect4.width() - this.o, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.o, i, zArr[i6] ? this.i : this.h);
        }
    }

    @Override // androidx.media3.ui.e
    public long getPreferredUpdateDelay() {
        int iL = l(this.z, this.b.width());
        if (iL == 0) {
            return Long.MAX_VALUE;
        }
        long j = this.J;
        if (j == 0 || j == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j / ((long) iL);
    }

    public void h(long j) {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.E.setFloatValues(this.F, BitmapDescriptorFactory.HUE_RED);
        this.E.setDuration(j);
        this.E.start();
    }

    public void i(boolean z) {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.G = z;
        this.F = BitmapDescriptorFactory.HUE_RED;
        invalidate(this.a);
    }

    public final boolean j(float f, float f2) {
        return this.a.contains((int) f, (int) f2);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final void k(float f) {
        Rect rect = this.d;
        Rect rect2 = this.b;
        rect.right = f85.n((int) f, rect2.left, rect2.right);
    }

    public final Point m(MotionEvent motionEvent) {
        this.y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.y;
    }

    public final boolean n(long j) {
        long j2 = this.J;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.H ? this.I : this.K;
        long jO = f85.o(j3 + j, 0L, j2);
        if (jO == j3) {
            return false;
        }
        if (this.H) {
            v(jO);
        } else {
            r(jO);
        }
        t();
        return true;
    }

    public final void o(int i, int i2) {
        Rect rect = this.D;
        if (rect != null && rect.width() == i && this.D.height() == i2) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i, i2);
        this.D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        g(canvas);
        f(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.H || z) {
            return;
        }
        s(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.J <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent$Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i != 66) {
                switch (i) {
                    case JSONToken.SET /* 21 */:
                        positionIncrement = -positionIncrement;
                        if (n(positionIncrement)) {
                            removeCallbacks(this.w);
                            postDelayed(this.w, 1000L);
                            return true;
                        }
                        break;
                    case JSONToken.TREE_SET /* 22 */:
                        if (n(positionIncrement)) {
                            removeCallbacks(this.w);
                            postDelayed(this.w, 1000L);
                            return true;
                        }
                        break;
                    case JSONToken.UNDEFINED /* 23 */:
                        if (this.H) {
                            s(false);
                            return true;
                        }
                        break;
                }
            } else if (this.H) {
                s(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingBottom;
        int iMax;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i5 - getPaddingRight();
        int i7 = this.G ? 0 : this.s;
        if (this.n == 1) {
            paddingBottom = (i6 - getPaddingBottom()) - this.m;
            int paddingBottom2 = i6 - getPaddingBottom();
            int i8 = this.l;
            iMax = (paddingBottom2 - i8) - Math.max(i7 - (i8 / 2), 0);
        } else {
            paddingBottom = (i6 - this.m) / 2;
            iMax = (i6 - this.l) / 2;
        }
        this.a.set(paddingLeft, paddingBottom, paddingRight, this.m + paddingBottom);
        Rect rect = this.b;
        Rect rect2 = this.a;
        rect.set(rect2.left + i7, iMax, rect2.right - i7, this.l + iMax);
        o(i5, i6);
        t();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View$MeasureSpec.getMode(i2);
        int size = View$MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.m;
        } else if (mode != 1073741824) {
            size = Math.min(this.m, size);
        }
        setMeasuredDimension(View$MeasureSpec.getSize(i), size);
        u();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.k;
        if (drawable == null || !drawable.setLayoutDirection(i)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.J > 0) {
            Point pointM = m(motionEvent);
            int i = pointM.x;
            int i2 = pointM.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f = i;
                if (j(f, i2)) {
                    k(f);
                    r(getScrubberPosition());
                    t();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.H) {
                    s(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.H) {
                        s(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.H) {
                if (i2 < this.t) {
                    int i3 = this.C;
                    k(i3 + ((i - i3) / 3));
                } else {
                    this.C = i;
                    k(i);
                }
                v(getScrubberPosition());
                t();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public void p() {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.G = false;
        this.F = 1.0f;
        invalidate(this.a);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.J <= 0) {
            return false;
        }
        if (i == 8192) {
            if (n(-getPositionIncrement())) {
                s(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (n(getPositionIncrement())) {
                s(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void q(long j) {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.G = false;
        this.E.setFloatValues(this.F, 1.0f);
        this.E.setDuration(j);
        this.E.start();
    }

    public final void r(long j) {
        this.I = j;
        this.H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((e$a) it.next()).D(this, j);
        }
    }

    public final void s(boolean z) {
        removeCallbacks(this.w);
        this.H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((e$a) it.next()).G(this, this.I, z);
        }
    }

    public void setAdMarkerColor(int i) {
        this.h.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedColor(int i) {
        this.f.setColor(i);
        invalidate(this.a);
    }

    @Override // androidx.media3.ui.e
    public void setBufferedPosition(long j) {
        if (this.L == j) {
            return;
        }
        this.L = j;
        t();
    }

    @Override // androidx.media3.ui.e
    public void setDuration(long j) {
        if (this.J == j) {
            return;
        }
        this.J = j;
        if (this.H && j == -9223372036854775807L) {
            s(true);
        }
        t();
    }

    @Override // android.view.View, androidx.media3.ui.e
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.H || z) {
            return;
        }
        s(true);
    }

    public void setKeyCountIncrement(int i) {
        fw3.d(i > 0);
        this.A = i;
        this.B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        fw3.d(j > 0);
        this.A = -1;
        this.B = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.i.setColor(i);
        invalidate(this.a);
    }

    public void setPlayedColor(int i) {
        this.e.setColor(i);
        invalidate(this.a);
    }

    @Override // androidx.media3.ui.e
    public void setPosition(long j) {
        if (this.K == j) {
            return;
        }
        this.K = j;
        setContentDescription(getProgressText());
        t();
    }

    public void setScrubberColor(int i) {
        this.j.setColor(i);
        invalidate(this.a);
    }

    public void setUnplayedColor(int i) {
        this.g.setColor(i);
        invalidate(this.a);
    }

    public final void t() {
        this.c.set(this.b);
        this.d.set(this.b);
        long j = this.H ? this.I : this.K;
        if (this.J > 0) {
            int iWidth = (int) ((((long) this.b.width()) * this.L) / this.J);
            Rect rect = this.c;
            Rect rect2 = this.b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.b.width()) * j) / this.J);
            Rect rect3 = this.d;
            Rect rect4 = this.b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.c;
            int i = this.b.left;
            rect5.right = i;
            this.d.right = i;
        }
        invalidate(this.a);
    }

    public final void u() {
        Drawable drawable = this.k;
        if (drawable != null && drawable.isStateful() && this.k.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void v(long j) {
        if (this.I == j) {
            return;
        }
        this.I = j;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((e$a) it.next()).E(this, j);
        }
    }
}
