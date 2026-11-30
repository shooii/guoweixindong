package defpackage;

import android.app.Activity;
import android.app.Fragment;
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
public final class z06 extends Fragment implements qk2 {
    public static final WeakHashMap d = new WeakHashMap();
    public final Map a = Collections.synchronizedMap(new nd());
    public int b = 0;
    public Bundle c;

    public static /* bridge */ /* synthetic */ int d(z06 z06Var) {
        return z06Var.b;
    }

    public static /* bridge */ /* synthetic */ Bundle e(z06 z06Var) {
        return z06Var.c;
    }

    public static z06 f(Activity activity) {
        z06 z06Var;
        WeakHashMap weakHashMap = d;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (z06Var = (z06) weakReference.get()) != null) {
            return z06Var;
        }
        try {
            z06 z06Var2 = (z06) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (z06Var2 == null || z06Var2.isRemoving()) {
                z06Var2 = new z06();
                activity.getFragmentManager().beginTransaction().add(z06Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(z06Var2));
            return z06Var2;
        } catch (ClassCastException e) {
            wk0.a("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            return null;
        }
    }

    @Override // defpackage.qk2
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (this.a.containsKey(str)) {
            tk5.a("LifecycleCallback with tag ", str, " already added to this fragment.");
            return;
        }
        this.a.put(str, lifecycleCallback);
        if (this.b > 0) {
            new fn6(Looper.getMainLooper()).post(new sv5(this, lifecycleCallback, str));
        }
    }

    @Override // defpackage.qk2
    public final LifecycleCallback b(String str, Class cls) {
        return (LifecycleCallback) cls.cast(this.a.get(str));
    }

    @Override // defpackage.qk2
    public final Activity c() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b = 1;
        this.c = bundle;
        for (Map$Entry map$Entry : this.a.entrySet()) {
            ((LifecycleCallback) map$Entry.getValue()).f(bundle != null ? bundle.getBundle((String) map$Entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.b = 5;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.b = 3;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map$Entry map$Entry : this.a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) map$Entry.getValue()).i(bundle2);
            bundle.putBundle((String) map$Entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.b = 2;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.b = 4;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }
}
