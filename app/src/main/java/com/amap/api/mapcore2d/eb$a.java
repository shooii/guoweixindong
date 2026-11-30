package com.amap.api.mapcore2d;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eb$a {
    public static ee a(dt dtVar, String str) {
        List listB = dtVar.b(ee.b(str), ee.class);
        if (listB == null || listB.size() <= 0) {
            return null;
        }
        return (ee) listB.get(0);
    }

    public static void a(dt dtVar, ee eeVar, String str) {
        dtVar.a(eeVar, str);
    }

    public static List<ee> a(dt dtVar, String str, String str2) {
        return dtVar.b(ee.b(str, str2), ee.class);
    }
}
