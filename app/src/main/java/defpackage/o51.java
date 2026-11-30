package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build$VERSION;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o51 {
    public final r30 a;
    public final r51 b;
    public final boolean c;

    public o51(r30 r30Var) {
        this.a = r30Var;
        this.b = r51.a(r30Var);
        int[] iArr = (int[]) r30Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z = false;
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 18) {
                    z = true;
                    break;
                }
            }
        }
        this.c = z;
    }

    public static boolean a(l51 l51Var, l51 l51Var2) {
        hw3.j(l51Var2.e(), "Fully specified range is not actually fully specified.");
        if (l51Var.b() == 2 && l51Var2.b() == 1) {
            return false;
        }
        if (l51Var.b() == 2 || l51Var.b() == 0 || l51Var.b() == l51Var2.b()) {
            return l51Var.a() == 0 || l51Var.a() == l51Var2.a();
        }
        return false;
    }

    public static boolean b(l51 l51Var, l51 l51Var2, Set set) {
        if (set.contains(l51Var2)) {
            return a(l51Var, l51Var2);
        }
        wn2.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", l51Var, l51Var2));
        return false;
    }

    public static l51 c(l51 l51Var, Collection collection, Set set) {
        if (l51Var.b() == 1) {
            return null;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            l51 l51Var2 = (l51) it.next();
            hw3.h(l51Var2, "Fully specified DynamicRange cannot be null.");
            int iB = l51Var2.b();
            hw3.j(l51Var2.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iB != 1 && b(l51Var, l51Var2, set)) {
                return l51Var2;
            }
        }
        return null;
    }

    public static boolean e(l51 l51Var) {
        return Objects.equals(l51Var, l51.c);
    }

    public static boolean f(l51 l51Var) {
        if (l51Var.b() == 2) {
            return true;
        }
        if (l51Var.b() == 0 || l51Var.a() != 0) {
            return l51Var.b() == 0 && l51Var.a() != 0;
        }
        return true;
    }

    public static void j(Set set, l51 l51Var, r51 r51Var) {
        hw3.j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set setB = r51Var.b(l51Var);
        if (setB.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setB);
        if (set.isEmpty()) {
            kj5.a("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", new Object[]{l51Var, TextUtils.join("\n  ", setB), TextUtils.join("\n  ", hashSet)});
        }
    }

    public boolean d() {
        return this.c;
    }

    public Map g(List list, List list2, List list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((ff) it.next()).c());
        }
        Set setC = this.b.c();
        HashSet hashSet = new HashSet(setC);
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j(hashSet, (l51) it2.next(), this.b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            j75 j75Var = (j75) list2.get(((Integer) it3.next()).intValue());
            l51 l51VarH = j75Var.H();
            if (e(l51VarH)) {
                arrayList3.add(j75Var);
            } else if (f(l51VarH)) {
                arrayList2.add(j75Var);
            } else {
                arrayList.add(j75Var);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            j75 j75Var2 = (j75) obj;
            o51 o51Var = this;
            l51 l51VarI = o51Var.i(setC, linkedHashSet, linkedHashSet2, j75Var2, hashSet);
            map.put(j75Var2, l51VarI);
            if (!linkedHashSet.contains(l51VarI)) {
                linkedHashSet2.add(l51VarI);
            }
            this = o51Var;
        }
        return map;
    }

    public final l51 h(l51 l51Var, Set set, Set set2, Set set3, String str) {
        l51 l51VarA;
        if (l51Var.e()) {
            if (set.contains(l51Var)) {
                return l51Var;
            }
            return null;
        }
        int iB = l51Var.b();
        int iA = l51Var.a();
        if (iB == 1 && iA == 0) {
            l51 l51Var2 = l51.d;
            if (set.contains(l51Var2)) {
                return l51Var2;
            }
            return null;
        }
        l51 l51VarC = c(l51Var, set2, set);
        if (l51VarC != null) {
            wn2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, l51Var, l51VarC));
            return l51VarC;
        }
        l51 l51VarC2 = c(l51Var, set3, set);
        if (l51VarC2 != null) {
            wn2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, l51Var, l51VarC2));
            return l51VarC2;
        }
        l51 l51Var3 = l51.d;
        if (b(l51Var, l51Var3, set)) {
            wn2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, l51Var, l51Var3));
            return l51Var3;
        }
        if (iB == 2 && (iA == 10 || iA == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build$VERSION.SDK_INT >= 33) {
                l51VarA = o51$a.a(this.a);
                if (l51VarA != null) {
                    linkedHashSet.add(l51VarA);
                }
            } else {
                l51VarA = null;
            }
            linkedHashSet.add(l51.f);
            l51 l51VarC3 = c(l51Var, linkedHashSet, set);
            if (l51VarC3 != null) {
                wn2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, l51VarC3.equals(l51VarA) ? "recommended" : "required", l51Var, l51VarC3));
                return l51VarC3;
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            l51 l51Var4 = (l51) it.next();
            hw3.j(l51Var4.e(), "Candidate dynamic range must be fully specified.");
            if (!l51Var4.equals(l51.d) && a(l51Var, l51Var4)) {
                wn2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, l51Var, l51Var4));
                return l51Var4;
            }
        }
        return null;
    }

    public final l51 i(Set set, Set set2, Set set3, j75 j75Var, Set set4) {
        l51 l51VarH = j75Var.H();
        l51 l51VarH2 = h(l51VarH, set4, set2, set3, j75Var.V());
        if (l51VarH2 != null) {
            j(set4, l51VarH2, this.b);
            return l51VarH2;
        }
        kj5.a("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", new Object[]{j75Var.V(), l51VarH, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)});
        return null;
    }
}
