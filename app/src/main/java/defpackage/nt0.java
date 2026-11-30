package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nt0 implements ki1 {
    public static final nt0$a b = new nt0$a(null);
    public final w40 a;

    public nt0(w40 w40Var) {
        w40Var.getClass();
        this.a = w40Var;
    }

    public static /* synthetic */ ji1 c(nt0 nt0Var, lf4 lf4Var, List list, int i, List list2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            list2 = hf0.k();
        }
        return nt0Var.b(lf4Var, list, i, list2);
    }

    @Override // defpackage.ki1
    public ji1 a(lf4 lf4Var) {
        boolean z;
        lf4Var.getClass();
        List listJ = lf4Var.j();
        Set<wy1> setG = lf4Var.g();
        List listF = lf4Var.f();
        if (setG.isEmpty() && listF.isEmpty()) {
            xm5.a("Must have at least one required or preferred feature");
            return null;
        }
        List<c75> list = listJ;
        boolean z2 = list instanceof Collection;
        boolean z3 = false;
        if (!z2 || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((c75) it.next()) instanceof i62) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!z2 || !list.isEmpty()) {
            for (c75 c75Var : list) {
                if ((c75Var instanceof ww3) || q60.d0(c75Var)) {
                    z3 = true;
                    break;
                }
            }
        }
        for (c75 c75Var2 : list) {
            if (l75.Companion.b(c75Var2) == l75.UNDEFINED) {
                return new ji1$c(c75Var2);
            }
        }
        for (wy1 wy1Var : setG) {
            if (wy1Var instanceof t62) {
                if (!z) {
                    return new ji1$d(l75.IMAGE_CAPTURE.toString(), wy1Var);
                }
            } else if ((wy1Var instanceof n51) || (wy1Var instanceof ss1) || (wy1Var instanceof ia5)) {
                if (!z3) {
                    return new ji1$d(l75.PREVIEW + " or " + l75.VIDEO_CAPTURE, wy1Var);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((wy1) obj) instanceof t62 ? z : true) {
                arrayList.add(obj);
            }
        }
        return c(this, lf4Var, arrayList, 0, null, 12, null);
    }

    public final ji1 b(lf4 lf4Var, List list, int i, List list2) {
        if (i < list.size()) {
            int i2 = i + 1;
            ji1 ji1VarB = b(lf4Var, list, i2, pf0.f0(list2, list.get(i)));
            return ji1VarB instanceof ji1$a ? ji1VarB : b(lf4Var, list, i2, list2);
        }
        Set setH = vf4.h(lf4Var.g(), list2);
        wn2.a("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + setH + ", useCases = " + lf4Var.j());
        return this.a.n(new t64(setH), lf4Var) ? new ji1$a(new t64(setH)) : ji1$b.a;
    }
}
