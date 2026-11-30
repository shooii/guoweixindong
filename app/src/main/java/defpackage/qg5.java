package defpackage;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class qg5 {
    public static long a(Map map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    public static Pair b(x31 x31Var) {
        Map mapG = x31Var.g();
        if (mapG == null) {
            return null;
        }
        return new Pair(Long.valueOf(a(mapG, "LicenseDurationRemaining")), Long.valueOf(a(mapG, "PlaybackDurationRemaining")));
    }
}
