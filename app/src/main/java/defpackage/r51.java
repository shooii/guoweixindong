package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build$VERSION;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r51 {
    public final r51$a a;

    public r51(r51$a r51_a) {
        this.a = r51_a;
    }

    public static r51 a(r30 r30Var) {
        r51 r51VarE = Build$VERSION.SDK_INT >= 33 ? e(yh1.a(r30Var.a(q51.a()))) : null;
        return r51VarE == null ? t51.a : r51VarE;
    }

    public static r51 e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        hw3.j(Build$VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new r51(new s51(dynamicRangeProfiles));
    }

    public Set b(l51 l51Var) {
        return this.a.b(l51Var);
    }

    public Set c() {
        return this.a.d();
    }

    public DynamicRangeProfiles d() {
        hw3.j(Build$VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.a.a();
    }
}
