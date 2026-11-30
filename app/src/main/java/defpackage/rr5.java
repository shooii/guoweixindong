package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rr5 {
    public final Map a = Collections.synchronizedMap(new WeakHashMap());
    public final Map b = Collections.synchronizedMap(new WeakHashMap());

    public static /* bridge */ /* synthetic */ Map a(rr5 rr5Var) {
        return rr5Var.b;
    }

    public final void b(mw4 mw4Var, boolean z) {
        this.b.put(mw4Var, Boolean.valueOf(z));
        mw4Var.a().b(new pr5(this, mw4Var));
    }

    public final void c(int i, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        f(true, new Status(20, sb.toString()));
    }

    public final void d() {
        f(false, ny1.p);
    }

    public final boolean e() {
        return (this.a.isEmpty() && this.b.isEmpty()) ? false : true;
    }

    public final void f(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.a) {
            map = new HashMap(this.a);
        }
        synchronized (this.b) {
            map2 = new HashMap(this.b);
        }
        for (Map$Entry map$Entry : map.entrySet()) {
            if (z || ((Boolean) map$Entry.getValue()).booleanValue()) {
                ch5.a(map$Entry.getKey());
                throw null;
            }
        }
        for (Map$Entry map$Entry2 : map2.entrySet()) {
            if (z || ((Boolean) map$Entry2.getValue()).booleanValue()) {
                ((mw4) map$Entry2.getKey()).d(new va(status));
            }
        }
    }
}
