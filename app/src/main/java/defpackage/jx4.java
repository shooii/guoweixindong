package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jx4 {
    public float c;
    public gx4 f;
    public final TextPaint a = new TextPaint(1);
    public final ix4 b = new jx4$a(this);
    public boolean d = true;
    public WeakReference e = new WeakReference(null);

    public jx4(jx4$b jx4_b) {
        g(jx4_b);
    }

    public static /* synthetic */ boolean a(jx4 jx4Var, boolean z) {
        jx4Var.d = z;
        return z;
    }

    public static /* synthetic */ WeakReference b(jx4 jx4Var) {
        return jx4Var.e;
    }

    public final float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.a.measureText(charSequence, 0, charSequence.length());
    }

    public gx4 d() {
        return this.f;
    }

    public TextPaint e() {
        return this.a;
    }

    public float f(String str) {
        if (!this.d) {
            return this.c;
        }
        float fC = c(str);
        this.c = fC;
        this.d = false;
        return fC;
    }

    public void g(jx4$b jx4_b) {
        this.e = new WeakReference(jx4_b);
    }

    public void h(gx4 gx4Var, Context context) {
        if (this.f != gx4Var) {
            this.f = gx4Var;
            if (gx4Var != null) {
                gx4Var.n(context, this.a, this.b);
                jx4$b jx4_b = (jx4$b) this.e.get();
                if (jx4_b != null) {
                    this.a.drawableState = jx4_b.getState();
                }
                gx4Var.m(context, this.a, this.b);
                this.d = true;
            }
            jx4$b jx4_b2 = (jx4$b) this.e.get();
            if (jx4_b2 != null) {
                jx4_b2.a();
                jx4_b2.onStateChange(jx4_b2.getState());
            }
        }
    }

    public void i(boolean z) {
        this.d = z;
    }
}
