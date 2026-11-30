package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b86 extends ws1 implements qk2 {
    public static final WeakHashMap i0 = new WeakHashMap();
    public final Map f0 = Collections.synchronizedMap(new nd());
    public int g0 = 0;
    public Bundle h0;

    public static /* bridge */ /* synthetic */ int O1(b86 b86Var) {
        return b86Var.g0;
    }

    public static /* bridge */ /* synthetic */ Bundle P1(b86 b86Var) {
        return b86Var.h0;
    }

    public static b86 Q1(bt1 bt1Var) {
        b86 b86Var;
        WeakHashMap weakHashMap = i0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(bt1Var);
        if (weakReference != null && (b86Var = (b86) weakReference.get()) != null) {
            return b86Var;
        }
        try {
            b86 b86Var2 = (b86) bt1Var.c0().f0("SupportLifecycleFragmentImpl");
            if (b86Var2 == null || b86Var2.j0()) {
                b86Var2 = new b86();
                bt1Var.c0().m().d(b86Var2, "SupportLifecycleFragmentImpl").h();
            }
            weakHashMap.put(bt1Var, new WeakReference(b86Var2));
            return b86Var2;
        } catch (ClassCastException e) {
            wk0.a("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
            return null;
        }
    }

    public final void O0() {
        super.O0();
        this.g0 = 3;
        Iterator it = this.f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    public final void P0(Bundle bundle) {
        super.P0(bundle);
        if (bundle == null) {
            return;
        }
        for (Map$Entry map$Entry : this.f0.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) map$Entry.getValue()).i(bundle2);
            bundle.putBundle((String) map$Entry.getKey(), bundle2);
        }
    }

    public final void Q0() {
        super.Q0();
        this.g0 = 2;
        Iterator it = this.f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    public final void R0() {
        super.R0();
        this.g0 = 4;
        Iterator it = this.f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }

    @Override // defpackage.qk2
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (this.f0.containsKey(str)) {
            tk5.a("LifecycleCallback with tag ", str, " already added to this fragment.");
            return;
        }
        this.f0.put(str, lifecycleCallback);
        if (this.g0 > 0) {
            new fn6(Looper.getMainLooper()).post(new i46(this, lifecycleCallback, str));
        }
    }

    @Override // defpackage.qk2
    public final LifecycleCallback b(String str, Class cls) {
        return (LifecycleCallback) cls.cast(this.f0.get(str));
    }

    @Override // defpackage.qk2
    public final /* synthetic */ Activity c() {
        return m();
    }

    public final void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.g(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final void o0(int i, int i2, Intent intent) {
        super.o0(i, i2, intent);
        Iterator it = this.f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i, i2, intent);
        }
    }

    public final void t0(Bundle bundle) {
        super.t0(bundle);
        this.g0 = 1;
        this.h0 = bundle;
        for (Map$Entry map$Entry : this.f0.entrySet()) {
            ((LifecycleCallback) map$Entry.getValue()).f(bundle != null ? bundle.getBundle((String) map$Entry.getKey()) : null);
        }
    }

    public final void y0() {
        super.y0();
        this.g0 = 5;
        Iterator it = this.f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }
}
