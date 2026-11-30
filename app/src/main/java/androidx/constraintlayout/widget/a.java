package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.kn;
import defpackage.t24;
import defpackage.vi0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends c {
    public int j;
    public int k;
    public kn l;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.c
    public void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.l = new kn();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t24.U0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == t24.b1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == t24.a1) {
                    this.l.v1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == t24.c1) {
                    this.l.x1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.d = this.l;
        m();
    }

    public boolean getAllowsGoneWidget() {
        return this.l.q1();
    }

    public int getMargin() {
        return this.l.s1();
    }

    public int getType() {
        return this.j;
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(vi0 vi0Var, boolean z) {
        n(vi0Var, this.j, z);
    }

    public final void n(vi0 vi0Var, int i, boolean z) {
        this.k = i;
        int i2 = this.j;
        if (z) {
            if (i2 == 5) {
                this.k = 1;
                i = 1;
            } else if (i2 == 6) {
                this.k = 0;
                i = 0;
            }
        } else if (i2 == 5) {
            this.k = 0;
            i = 0;
        } else if (i2 == 6) {
            this.k = 1;
            i = 1;
        }
        if (vi0Var instanceof kn) {
            ((kn) vi0Var).w1(i);
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.l.v1(z);
    }

    public void setDpMargin(int i) {
        this.l.x1((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.l.x1(i);
    }

    public void setType(int i) {
        this.j = i;
    }
}
