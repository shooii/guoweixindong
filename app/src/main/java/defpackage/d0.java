package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.a;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class d0 extends ViewGroup {
    public final d0$a a;
    public final Context b;
    public ActionMenuView c;
    public a d;
    public int e;
    public yb5 f;
    public boolean g;
    public boolean h;

    public d0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new d0$a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(k04.a, typedValue, true) || typedValue.resourceId == 0) {
            this.b = context;
        } else {
            this.b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static /* synthetic */ void a(d0 d0Var, int i) {
        super.setVisibility(i);
    }

    public static /* synthetic */ void b(d0 d0Var, int i) {
        super.setVisibility(i);
    }

    public static int d(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    public int c(View view, int i, int i2, int i3) {
        view.measure(View$MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int e(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public yb5 f(int i, long j) {
        yb5 yb5Var = this.f;
        if (yb5Var != null) {
            yb5Var.c();
        }
        if (i != 0) {
            yb5 yb5VarB = va5.e(this).b(BitmapDescriptorFactory.HUE_RED);
            yb5VarB.e(j);
            yb5VarB.g(this.a.d(yb5VarB, i));
            return yb5VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(BitmapDescriptorFactory.HUE_RED);
        }
        yb5 yb5VarB2 = va5.e(this).b(1.0f);
        yb5VarB2.e(j);
        yb5VarB2.g(this.a.d(yb5VarB2, i));
        return yb5VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f != null ? this.a.b : getVisibility();
    }

    public int getContentHeight() {
        return this.e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, a34.a, k04.c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(a34.j, 0));
        typedArrayObtainStyledAttributes.recycle();
        a aVar = this.d;
        if (aVar != null) {
            aVar.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.g = false;
        }
        if (!this.g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            yb5 yb5Var = this.f;
            if (yb5Var != null) {
                yb5Var.c();
            }
            super.setVisibility(i);
        }
    }
}
