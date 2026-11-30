package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$a0$a {
    public int a;
    public int b;
    public int c;
    public int d;
    public Interpolator e;
    public boolean f;
    public int g;

    public RecyclerView$a0$a(int i, int i2, int i3, Interpolator interpolator) {
        this.d = -1;
        this.f = false;
        this.g = 0;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.e = interpolator;
    }

    public boolean a() {
        return this.d >= 0;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(RecyclerView recyclerView) {
        int i = this.d;
        if (i >= 0) {
            this.d = -1;
            recyclerView.A0(i);
            this.f = false;
        } else {
            if (!this.f) {
                this.g = 0;
                return;
            }
            e();
            recyclerView.h0.e(this.a, this.b, this.c, this.e);
            int i2 = this.g + 1;
            this.g = i2;
            if (i2 > 10) {
                Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
            }
            this.f = false;
        }
    }

    public void d(int i, int i2, int i3, Interpolator interpolator) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.e = interpolator;
        this.f = true;
    }

    public final void e() {
        if (this.e != null && this.c < 1) {
            uk5.a("If you provide an interpolator, you must set a positive duration");
        } else {
            if (this.c >= 1) {
                return;
            }
            uk5.a("Scroll duration must be a positive number");
        }
    }

    public RecyclerView$a0$a(int i, int i2) {
        this(i, i2, Integer.MIN_VALUE, null);
    }
}
