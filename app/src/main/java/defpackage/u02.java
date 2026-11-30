package defpackage;

import android.media.MediaCodec;
import android.util.Range;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u02 {
    public static final u02$a a = new u02$a(null);

    public final boolean a(o70$a o70_a) {
        Set<zw0> setL = o70_a.l();
        setL.getClass();
        if (setL != null && setL.isEmpty()) {
            return false;
        }
        for (zw0 zw0Var : setL) {
            zw0Var.getClass();
            if (d(zw0Var)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return false;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            zw0 zw0VarF = ((mf4$f) it.next()).f();
            zw0VarF.getClass();
            if (d(zw0VarF)) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(Range range) {
        return ((Number) range.getUpper()).intValue() >= 120 && nc2.a(range.getLower(), range.getUpper());
    }

    public final boolean d(zw0 zw0Var) {
        return nc2.a(zw0Var.g(), MediaCodec.class);
    }

    public final void e(Collection collection, o70$a o70_a) {
        Range rangeK;
        collection.getClass();
        o70_a.getClass();
        if (collection.size() != 2 || !b(collection) || a(o70_a) || (rangeK = o70_a.k()) == null) {
            return;
        }
        if (!c(rangeK)) {
            rangeK = null;
        }
        if (rangeK != null) {
            o70_a.o(f(rangeK));
        }
    }

    public final Range f(Range range) {
        Range range2 = new Range(30, range.getUpper());
        wn2.a("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
        return range2;
    }
}
