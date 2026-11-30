package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.cq4;
import defpackage.i70;
import defpackage.ir4;
import defpackage.vl0;
import defpackage.vl0$b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a extends View implements SubtitleView$a {
    public final List a;
    public List b;
    public int c;
    public float d;
    public i70 e;
    public float f;

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.b = Collections.EMPTY_LIST;
        this.c = 0;
        this.d = 0.0533f;
        this.e = i70.g;
        this.f = 0.08f;
    }

    public static vl0 b(vl0 vl0Var) {
        vl0$b vl0_bP = vl0Var.a().k(-3.4028235E38f).l(Integer.MIN_VALUE).p(null);
        int i = vl0Var.f;
        float f = vl0Var.e;
        if (i == 0) {
            vl0_bP.h(1.0f - f, 0);
        } else {
            vl0_bP.h((-f) - 1.0f, 1);
        }
        int i2 = vl0Var.g;
        if (i2 == 0) {
            vl0_bP.i(2);
        } else if (i2 == 2) {
            vl0_bP.i(0);
        }
        return vl0_bP.a();
    }

    @Override // androidx.media3.ui.SubtitleView$a
    public void a(List list, i70 i70Var, float f, int i, float f2) {
        this.b = list;
        this.e = i70Var;
        this.d = f;
        this.c = i;
        this.f = f2;
        while (this.a.size() < list.size()) {
            this.a.add(new cq4(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i = paddingBottom - paddingTop;
        float f = ir4.f(this.c, this.d, height, i);
        if (f <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            vl0 vl0VarB = (vl0) list.get(i2);
            if (vl0VarB.p != Integer.MIN_VALUE) {
                vl0VarB = b(vl0VarB);
            }
            ((cq4) this.a.get(i2)).b(vl0VarB, this.e, f, ir4.f(vl0VarB.n, vl0VarB.o, height, i), this.f, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public a(Context context) {
        this(context, null);
    }
}
