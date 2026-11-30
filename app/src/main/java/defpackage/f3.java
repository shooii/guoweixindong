package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.g;
import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f3 {
    public static final f3$b h = new f3$b(null);
    public final Map a = new LinkedHashMap();
    public final Map b = new LinkedHashMap();
    public final Map c = new LinkedHashMap();
    public final List d = new ArrayList();
    public final transient Map e = new LinkedHashMap();
    public final Map f = new LinkedHashMap();
    public final Bundle g = new Bundle();

    public static void a(f3 f3Var, String str, w2 w2Var, x2 x2Var, uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g$a.ON_START != g_a) {
            if (g$a.ON_STOP == g_a) {
                f3Var.e.remove(str);
                return;
            } else {
                if (g$a.ON_DESTROY == g_a) {
                    f3Var.o(str);
                    return;
                }
                return;
            }
        }
        f3Var.e.put(str, new f3$a(w2Var, x2Var));
        if (f3Var.f.containsKey(str)) {
            Object obj = f3Var.f.get(str);
            f3Var.f.remove(str);
            w2Var.a(obj);
        }
        v2 v2Var = (v2) gu.a(f3Var.g, str, v2.class);
        if (v2Var != null) {
            f3Var.g.remove(str);
            w2Var.a(x2Var.c(v2Var.b(), v2Var.a()));
        }
    }

    public static final /* synthetic */ Map b(f3 f3Var) {
        return f3Var.b;
    }

    public static final /* synthetic */ List c(f3 f3Var) {
        return f3Var.d;
    }

    public final void d(int i, String str) {
        this.a.put(Integer.valueOf(i), str);
        this.b.put(str, Integer.valueOf(i));
    }

    public final boolean e(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        g(str, i2, intent, (f3$a) this.e.get(str));
        return true;
    }

    public final boolean f(int i, Object obj) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        f3$a f3_a = (f3$a) this.e.get(str);
        if ((f3_a != null ? f3_a.a() : null) == null) {
            this.g.remove(str);
            this.f.put(str, obj);
            return true;
        }
        w2 w2VarA = f3_a.a();
        w2VarA.getClass();
        if (!this.d.remove(str)) {
            return true;
        }
        w2VarA.a(obj);
        return true;
    }

    public final void g(String str, int i, Intent intent, f3$a f3_a) {
        if ((f3_a != null ? f3_a.a() : null) == null || !this.d.contains(str)) {
            this.f.remove(str);
            this.g.putParcelable(str, new v2(i, intent));
        } else {
            f3_a.a().a(f3_a.b().c(i, intent));
            this.d.remove(str);
        }
    }

    public final int h() {
        for (Number number : oe4.e(f3$d.INSTANCE)) {
            if (!this.a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public abstract void i(int i, x2 x2Var, Object obj, u2 u2Var);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i = 0; i < size; i++) {
            String str = stringArrayList.get(i);
            if (this.b.containsKey(str)) {
                Integer num = (Integer) this.b.remove(str);
                if (!this.g.containsKey(str)) {
                    y45.b(this.a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i);
            num2.getClass();
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i);
            str2.getClass();
            d(iIntValue, str2);
        }
    }

    public final void k(Bundle bundle) {
        bundle.getClass();
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.g));
    }

    public final d3 l(String str, x2 x2Var, w2 w2Var) {
        str.getClass();
        x2Var.getClass();
        w2Var.getClass();
        n(str);
        this.e.put(str, new f3$a(w2Var, x2Var));
        if (this.f.containsKey(str)) {
            Object obj = this.f.get(str);
            this.f.remove(str);
            w2Var.a(obj);
        }
        v2 v2Var = (v2) gu.a(this.g, str, v2.class);
        if (v2Var != null) {
            this.g.remove(str);
            w2Var.a(x2Var.c(v2Var.b(), v2Var.a()));
        }
        return new f3$f(this, str, x2Var);
    }

    public final d3 m(String str, uk2 uk2Var, x2 x2Var, w2 w2Var) {
        str.getClass();
        uk2Var.getClass();
        x2Var.getClass();
        w2Var.getClass();
        g lifecycle = uk2Var.getLifecycle();
        if (lifecycle.b().isAtLeast(g$b.STARTED)) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(uk2Var);
            g$b g_bB = lifecycle.b();
            sb.append(" is attempting to register while current state is ");
            sb.append(g_bB);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        n(str);
        f3$c f3_c = (f3$c) this.c.get(str);
        if (f3_c == null) {
            f3_c = new f3$c(lifecycle);
        }
        f3_c.a(new e3(this, str, w2Var, x2Var));
        this.c.put(str, f3_c);
        return new f3$e(this, str, x2Var);
    }

    public final void n(String str) {
        if (((Integer) this.b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final void o(String str) {
        Integer num;
        str.getClass();
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        if (this.f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f.get(str));
            this.f.remove(str);
        }
        if (this.g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((v2) gu.a(this.g, str, v2.class)));
            this.g.remove(str);
        }
        f3$c f3_c = (f3$c) this.c.get(str);
        if (f3_c != null) {
            f3_c.b();
            this.c.remove(str);
        }
    }
}
