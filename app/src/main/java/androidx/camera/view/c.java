package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.wt4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c {
    public Size a;
    public FrameLayout b;
    public final b c;
    public boolean d = false;

    public c(FrameLayout frameLayout, b bVar) {
        this.b = frameLayout;
        this.c = bVar;
    }

    public Bitmap a() {
        Bitmap bitmapC = c();
        if (bitmapC == null) {
            return null;
        }
        return this.c.a(bitmapC, new Size(this.b.getWidth(), this.b.getHeight()), this.b.getLayoutDirection());
    }

    public abstract View b();

    public abstract Bitmap c();

    public abstract void d();

    public abstract void e();

    public void f() {
        this.d = true;
        h();
    }

    public abstract void g(wt4 wt4Var, c$a c_a);

    public void h() {
        View viewB = b();
        if (viewB == null || !this.d) {
            return;
        }
        this.c.s(new Size(this.b.getWidth(), this.b.getHeight()), this.b.getLayoutDirection(), viewB);
    }

    public abstract yl2 i();
}
