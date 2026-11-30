package defpackage;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p90$k {
    public int a;
    public int b;
    public int c;
    public int d;
    public View e;
    public int f;
    public int g;

    public p90$k(View view) {
        this.e = view;
    }

    public void a(PointF pointF) {
        this.c = Math.round(pointF.x);
        this.d = Math.round(pointF.y);
        int i = this.g + 1;
        this.g = i;
        if (this.f == i) {
            b();
        }
    }

    public final void b() {
        kc5.f(this.e, this.a, this.b, this.c, this.d);
        this.f = 0;
        this.g = 0;
    }

    public void c(PointF pointF) {
        this.a = Math.round(pointF.x);
        this.b = Math.round(pointF.y);
        int i = this.f + 1;
        this.f = i;
        if (i == this.g) {
            b();
        }
    }
}
