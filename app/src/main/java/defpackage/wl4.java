package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wl4 {
    public final v90 a;
    public final boolean b;
    public final wl4$d c;
    public final int d;

    public wl4(wl4$d wl4_d) {
        this(wl4_d, false, v90.q(), Integer.MAX_VALUE);
    }

    public static /* synthetic */ v90 a(wl4 wl4Var) {
        return wl4Var.a;
    }

    public static /* synthetic */ boolean b(wl4 wl4Var) {
        return wl4Var.b;
    }

    public static /* synthetic */ int c(wl4 wl4Var) {
        return wl4Var.d;
    }

    public static wl4 d(char c) {
        return e(v90.i(c));
    }

    public static wl4 e(v90 v90Var) {
        fw3.n(v90Var);
        return new wl4(new wl4$a(v90Var));
    }

    public static wl4 f(String str) {
        fw3.e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? d(str.charAt(0)) : new wl4(new wl4$b(str));
    }

    public List g(CharSequence charSequence) {
        fw3.n(charSequence);
        Iterator itH = h(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itH.hasNext()) {
            arrayList.add((String) itH.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final Iterator h(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public wl4(wl4$d wl4_d, boolean z, v90 v90Var, int i) {
        this.c = wl4_d;
        this.b = z;
        this.a = v90Var;
        this.d = i;
    }
}
