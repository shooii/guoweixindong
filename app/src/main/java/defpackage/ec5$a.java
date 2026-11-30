package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ec5$a {
    public static Integer e;
    public final View a;
    public final List b = new ArrayList();
    public boolean c;
    public ec5$a$a d;

    public ec5$a(View view) {
        this.a = view;
    }

    public static int c(Context context) {
        Integer numValueOf = e;
        if (numValueOf == null) {
            Display defaultDisplay = ((WindowManager) cw3.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            numValueOf = Integer.valueOf(Math.max(point.x, point.y));
            e = numValueOf;
        }
        return numValueOf.intValue();
    }

    public void a() {
        if (this.b.isEmpty()) {
            return;
        }
        int iG = g();
        int iF = f();
        if (i(iG, iF)) {
            j(iG, iF);
            b();
        }
    }

    public void b() {
        ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.d);
        }
        this.d = null;
        this.b.clear();
    }

    public void d(aj4 aj4Var) {
        int iG = g();
        int iF = f();
        if (i(iG, iF)) {
            aj4Var.d(iG, iF);
            return;
        }
        if (!this.b.contains(aj4Var)) {
            this.b.add(aj4Var);
        }
        if (this.d == null) {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            ec5$a$a ec5_a_a = new ec5$a$a(this);
            this.d = ec5_a_a;
            viewTreeObserver.addOnPreDrawListener(ec5_a_a);
        }
    }

    public final int e(int i, int i2, int i3) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        if (this.c && this.a.isLayoutRequested()) {
            return 0;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        if (this.a.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        Log.isLoggable("ViewTarget", 4);
        return c(this.a.getContext());
    }

    public final int f() {
        int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
        ViewGroup$LayoutParams layoutParams = this.a.getLayoutParams();
        return e(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
    }

    public final int g() {
        int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
        ViewGroup$LayoutParams layoutParams = this.a.getLayoutParams();
        return e(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
    }

    public final boolean h(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    public final boolean i(int i, int i2) {
        return h(i) && h(i2);
    }

    public final void j(int i, int i2) {
        ArrayList arrayList = new ArrayList(this.b);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((aj4) obj).d(i, i2);
        }
    }

    public void k(aj4 aj4Var) {
        this.b.remove(aj4Var);
    }
}
