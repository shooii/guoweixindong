package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import defpackage.hb5;
import defpackage.kl0;
import defpackage.tb4;
import defpackage.x9;
import defpackage.yb4;
import defpackage.zb4;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u extends w$e implements w$c {
    public Application b;
    public final w$c c;
    public Bundle d;
    public g e;
    public tb4 f;

    public u(Application application, yb4 yb4Var, Bundle bundle) {
        yb4Var.getClass();
        this.f = yb4Var.j();
        this.e = yb4Var.getLifecycle();
        this.d = bundle;
        this.b = application;
        this.c = application != null ? w$a.f.a(application) : new w$a();
    }

    @Override // androidx.lifecycle.w$c
    public hb5 a(uh2 uh2Var, kl0 kl0Var) {
        uh2Var.getClass();
        kl0Var.getClass();
        return c(ph2.a(uh2Var), kl0Var);
    }

    @Override // androidx.lifecycle.w$c
    public hb5 b(Class cls) {
        cls.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        xm5.a("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // androidx.lifecycle.w$c
    public hb5 c(Class cls, kl0 kl0Var) {
        cls.getClass();
        kl0Var.getClass();
        String str = (String) kl0Var.a(w.c);
        if (str == null) {
            uk5.a("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (kl0Var.a(t.a) == null || kl0Var.a(t.b) == null) {
            if (this.e != null) {
                return e(str, cls);
            }
            uk5.a("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) kl0Var.a(w$a.h);
        boolean zIsAssignableFrom = x9.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? zb4.c(cls, zb4.b()) : zb4.c(cls, zb4.a());
        if (constructorC == null) {
            return this.c.c(cls, kl0Var);
        }
        return (!zIsAssignableFrom || application == null) ? zb4.d(cls, constructorC, t.a(kl0Var)) : zb4.d(cls, constructorC, application, t.a(kl0Var));
    }

    @Override // androidx.lifecycle.w$e
    public void d(hb5 hb5Var) {
        hb5Var.getClass();
        if (this.e != null) {
            tb4 tb4Var = this.f;
            tb4Var.getClass();
            g gVar = this.e;
            gVar.getClass();
            f.a(hb5Var, tb4Var, gVar);
        }
    }

    public final hb5 e(String str, Class cls) {
        hb5 hb5VarD;
        Application application;
        str.getClass();
        cls.getClass();
        g gVar = this.e;
        if (gVar == null) {
            zu.a("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = x9.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || this.b == null) ? zb4.c(cls, zb4.b()) : zb4.c(cls, zb4.a());
        if (constructorC == null) {
            return this.b != null ? this.c.b(cls) : w$d.b.a().b(cls);
        }
        tb4 tb4Var = this.f;
        tb4Var.getClass();
        s sVarB = f.b(tb4Var, gVar, str, this.d);
        if (!zIsAssignableFrom || (application = this.b) == null) {
            hb5VarD = zb4.d(cls, constructorC, sVarB.b());
        } else {
            application.getClass();
            hb5VarD = zb4.d(cls, constructorC, application, sVarB.b());
        }
        hb5VarD.addCloseable("androidx.lifecycle.savedstate.vm.tag", sVarB);
        return hb5VarD;
    }
}
