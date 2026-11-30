package androidx.lifecycle;

import android.app.Application;
import defpackage.hb5;
import defpackage.kl0;
import defpackage.kl0$a;
import defpackage.kl0$c;
import defpackage.x9;
import defpackage.z34;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class w$a extends w$d {
    public static final w$a$a f = new w$a$a(null);
    public static w$a g;
    public static final kl0$c h;
    public final Application e;

    static {
        kl0$a kl0_a = kl0.b;
        h = new w$a$b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w$a(Application application) {
        this(application, 0);
        application.getClass();
    }

    public static final /* synthetic */ w$a f() {
        return g;
    }

    public static final /* synthetic */ void g(w$a w_a) {
        g = w_a;
    }

    @Override // androidx.lifecycle.w$d, androidx.lifecycle.w$c
    public hb5 b(Class cls) {
        cls.getClass();
        Application application = this.e;
        if (application != null) {
            return h(cls, application);
        }
        zu.a("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // androidx.lifecycle.w$d, androidx.lifecycle.w$c
    public hb5 c(Class cls, kl0 kl0Var) {
        cls.getClass();
        kl0Var.getClass();
        if (this.e != null) {
            return b(cls);
        }
        Application application = (Application) kl0Var.a(h);
        if (application != null) {
            return h(cls, application);
        }
        if (!x9.class.isAssignableFrom(cls)) {
            return super.b(cls);
        }
        xm5.a("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final hb5 h(Class cls, Application application) {
        if (!x9.class.isAssignableFrom(cls)) {
            return super.b(cls);
        }
        try {
            hb5 hb5Var = (hb5) cls.getConstructor(Application.class).newInstance(application);
            hb5Var.getClass();
            return hb5Var;
        } catch (IllegalAccessException e) {
            z34.a("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            z34.a("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            z34.a("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            z34.a("Cannot create an instance of ", cls, e4);
            return null;
        }
    }

    public w$a() {
        this(null, 0);
    }

    public w$a(Application application, int i) {
        this.e = application;
    }
}
