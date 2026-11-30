package defpackage;

import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$k {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i = configuration.colorMode & 3;
        int i2 = configuration2.colorMode;
        if (i != (i2 & 3)) {
            configuration3.colorMode |= i2 & 3;
        }
        int i3 = configuration.colorMode & 12;
        int i4 = configuration2.colorMode;
        if (i3 != (i4 & 12)) {
            configuration3.colorMode |= i4 & 12;
        }
    }
}
