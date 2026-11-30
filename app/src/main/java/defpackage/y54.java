package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y54 extends Fragment {
    public final t2 a;
    public final a64 b;
    public final Set c;
    public x54 d;
    public y54 e;
    public Fragment f;

    public y54(t2 t2Var) {
        this.b = new y54$a(this);
        this.c = new HashSet();
        this.a = t2Var;
    }

    public final void a(y54 y54Var) {
        this.c.add(y54Var);
    }

    public Set b() {
        if (equals(this.e)) {
            return Collections.unmodifiableSet(this.c);
        }
        if (this.e == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (y54 y54Var : this.e.b()) {
            if (g(y54Var.getParentFragment())) {
                hashSet.add(y54Var);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public t2 c() {
        return this.a;
    }

    public final Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    public x54 e() {
        return this.d;
    }

    public a64 f() {
        return this.b;
    }

    public final boolean g(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    public final void h(Activity activity) {
        l();
        y54 y54VarJ = a.c(activity).k().j(activity);
        this.e = y54VarJ;
        if (equals(y54VarJ)) {
            return;
        }
        this.e.a(this);
    }

    public final void i(y54 y54Var) {
        this.c.remove(y54Var);
    }

    public void j(Fragment fragment) {
        this.f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        h(fragment.getActivity());
    }

    public void k(x54 x54Var) {
        this.d = x54Var;
    }

    public final void l() {
        y54 y54Var = this.e;
        if (y54Var != null) {
            y54Var.i(this);
            this.e = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    public y54() {
        this(new t2());
    }
}
