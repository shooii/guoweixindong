package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s51 implements r51$a {
    public final DynamicRangeProfiles a;

    public s51(Object obj) {
        this.a = (DynamicRangeProfiles) obj;
    }

    public static Set e(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(f(((Long) it.next()).longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public static l51 f(long j) {
        return (l51) hw3.h(m51.b(j), "Dynamic range profile cannot be converted to a DynamicRange object: " + j);
    }

    @Override // defpackage.r51$a
    public DynamicRangeProfiles a() {
        return this.a;
    }

    @Override // defpackage.r51$a
    public Set b(l51 l51Var) {
        Long lC = c(l51Var);
        hw3.b(lC != null, "DynamicRange is not supported: " + l51Var);
        return e(this.a.getProfileCaptureRequestConstraints(lC.longValue()));
    }

    public final Long c(l51 l51Var) {
        return m51.a(l51Var, this.a);
    }

    @Override // defpackage.r51$a
    public Set d() {
        return e(this.a.getSupportedProfiles());
    }
}
