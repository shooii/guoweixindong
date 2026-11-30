package com.amap.api.mapcore2d;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class az$a$1 implements cb {
    final /* synthetic */ az$a a;

    public az$a$1(az$a az_a) {
        this.a = az_a;
    }

    @Override // com.amap.api.mapcore2d.cb
    public String a(int i, int i2, int i3) {
        String str = q.h;
        if (str != null && !str.equals("")) {
            return String.format(Locale.US, q.h, Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
        }
        return String.format(Locale.US, ax.a().b(), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2), this.a.d);
    }
}
