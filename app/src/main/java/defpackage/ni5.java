package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ni5 {
    public static final ni5$a k = new ni5$a(null);
    public final Context a;
    public final int b;
    public final int c;
    public final ni5$b d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public int i;
    public GestureDetector j;

    public ni5(Context context, int i, int i2, ni5$b ni5_b) {
        context.getClass();
        ni5_b.getClass();
        this.a = context;
        this.b = i;
        this.c = i2;
        this.d = ni5_b;
        this.e = true;
        this.f = true;
        this.j = new GestureDetector(context, new ni5$c(this));
    }

    public static final /* synthetic */ void a(ni5 ni5Var, int i) {
        ni5Var.i = i;
    }

    public static final /* synthetic */ void b(ni5 ni5Var, float f) {
        ni5Var.g = f;
    }

    public static final /* synthetic */ void c(ni5 ni5Var, float f) {
        ni5Var.h = f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ni5(Context context, ni5$b ni5_b) {
        this(context, 0, 0, ni5_b, 6, null);
        context.getClass();
        ni5_b.getClass();
    }

    public /* synthetic */ ni5(Context context, int i, int i2, ni5$b ni5_b, int i3, ts0 ts0Var) {
        this(context, (i3 & 2) != 0 ? ViewConfiguration.get(context).getScaledTouchSlop() * 2 : i, (i3 & 4) != 0 ? 0 : i2, ni5_b);
    }
}
