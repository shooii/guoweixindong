package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t51 implements r51$a {
    public static final r51 a = new r51(new t51());
    public static final Set b = Collections.singleton(l51.d);

    @Override // defpackage.r51$a
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // defpackage.r51$a
    public Set b(l51 l51Var) {
        hw3.b(l51.d.equals(l51Var), "DynamicRange is not supported: " + l51Var);
        return b;
    }

    @Override // defpackage.r51$a
    public Set d() {
        return b;
    }
}
