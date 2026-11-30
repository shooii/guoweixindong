package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import defpackage.b85;
import defpackage.bt1;
import defpackage.cw3;
import defpackage.dr;
import defpackage.dw4;
import defpackage.l81;
import defpackage.mi0;
import defpackage.od;
import defpackage.rw2;
import defpackage.sw2;
import defpackage.uc;
import defpackage.ws1;
import defpackage.x54;
import defpackage.x72;
import defpackage.xq2;
import defpackage.z44;
import defpackage.z54;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a implements ComponentCallbacks2 {
    public static volatile a k;
    public static volatile boolean l;
    public final l81 a;
    public final dr b;
    public final rw2 c;
    public final c d;
    public final od e;
    public final z54 f;
    public final mi0 g;
    public final a$a i;
    public final List h = new ArrayList();
    public sw2 j = sw2.NORMAL;

    public a(Context context, l81 l81Var, rw2 rw2Var, dr drVar, od odVar, z54 z54Var, mi0 mi0Var, int i, a$a a_a, Map map, List list, List list2, uc ucVar, d dVar) {
        this.a = l81Var;
        this.b = drVar;
        this.e = odVar;
        this.c = rw2Var;
        this.f = z54Var;
        this.g = mi0Var;
        this.i = a_a;
        this.d = new c(context, odVar, e.d(this, list2, ucVar), new x72(), a_a, map, list, l81Var, dVar, i);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (l) {
            uk5.a("Glide has been called recursively, this is probably an internal library error!");
            return;
        }
        l = true;
        try {
            m(context, generatedAppGlideModule);
        } finally {
            l = false;
        }
    }

    public static a c(Context context) {
        if (k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (a.class) {
                try {
                    if (k == null) {
                        a(context, generatedAppGlideModuleD);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return k;
    }

    public static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e) {
            q(e);
            return null;
        } catch (InstantiationException e2) {
            q(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            q(e3);
            return null;
        } catch (InvocationTargetException e4) {
            q(e4);
            return null;
        }
    }

    public static z54 l(Context context) {
        cw3.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    public static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new b(), generatedAppGlideModule);
    }

    public static void n(Context context, b bVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new xq2(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            generatedAppGlideModule.d();
            Iterator it = listB.iterator();
            if (it.hasNext()) {
                ch5.a(it.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listB.iterator();
            if (it2.hasNext()) {
                ch5.a(it2.next());
                throw null;
            }
        }
        bVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator it3 = listB.iterator();
        if (it3.hasNext()) {
            ch5.a(it3.next());
            throw null;
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, bVar);
        }
        a aVarA = bVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(aVarA);
        k = aVarA;
    }

    public static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static x54 t(ws1 ws1Var) {
        return l(ws1Var.v()).e(ws1Var);
    }

    public static x54 u(bt1 bt1Var) {
        return l(bt1Var).f(bt1Var);
    }

    public static x54 v(Context context) {
        return l(context).h(context);
    }

    public void b() {
        b85.a();
        this.c.b();
        this.b.b();
        this.e.b();
    }

    public od e() {
        return this.e;
    }

    public dr f() {
        return this.b;
    }

    public mi0 g() {
        return this.g;
    }

    public Context h() {
        return this.d.getBaseContext();
    }

    public c i() {
        return this.d;
    }

    public z44 j() {
        return this.d.i();
    }

    public z54 k() {
        return this.f;
    }

    public void o(x54 x54Var) {
        synchronized (this.h) {
            try {
                if (this.h.contains(x54Var)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.h.add(x54Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        r(i);
    }

    public boolean p(dw4 dw4Var) {
        synchronized (this.h) {
            try {
                Iterator it = this.h.iterator();
                while (it.hasNext()) {
                    if (((x54) it.next()).z(dw4Var)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i) {
        b85.a();
        synchronized (this.h) {
            try {
                Iterator it = this.h.iterator();
                while (it.hasNext()) {
                    ((x54) it.next()).onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.a(i);
        this.b.a(i);
        this.e.a(i);
    }

    public void s(x54 x54Var) {
        synchronized (this.h) {
            try {
                if (!this.h.contains(x54Var)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.h.remove(x54Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
