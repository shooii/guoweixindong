package defpackage;

import android.os.Build$VERSION;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class va5$f {
    public final int a;
    public final Class b;
    public final int c;
    public final int d;

    public va5$f(int i, Class cls, int i2, int i3) {
        this.a = i;
        this.b = cls;
        this.d = i2;
        this.c = i3;
    }

    public boolean a(Boolean bool, Boolean bool2) {
        return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
    }

    public final boolean b() {
        return Build$VERSION.SDK_INT >= this.c;
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public Object e(View view) {
        if (b()) {
            return c(view);
        }
        Object tag = view.getTag(this.a);
        if (this.b.isInstance(tag)) {
            return tag;
        }
        return null;
    }

    public void f(View view, Object obj) {
        if (b()) {
            d(view, obj);
        } else if (g(e(view), obj)) {
            va5.i(view);
            view.setTag(this.a, obj);
            va5.Q(view, this.d);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public va5$f(int i, Class cls, int i2) {
        this(i, cls, 0, i2);
    }
}
