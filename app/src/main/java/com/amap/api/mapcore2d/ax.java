package com.amap.api.mapcore2d;

import java.util.Locale;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class ax {
    private static ax b;
    private String a = "http://tm.amap.com";

    private ax() {
    }

    public static synchronized ax a() {
        ax axVar;
        axVar = b;
        if (axVar == null) {
            axVar = new ax();
            b = axVar;
        }
        return axVar;
    }

    public String b() {
        int iNextInt = new Random(System.currentTimeMillis()).nextInt(100000) % 4;
        return (q.m == 2 ? String.format(Locale.US, "http://wprd0%d.is.autonavi.com", Integer.valueOf(iNextInt + 1)) : String.format(Locale.US, "http://webrd0%d.is.autonavi.com", Integer.valueOf(iNextInt + 1))) + q.a();
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return "http://grid.amap.com/grid/%d/%d/%d?ds=" + q.i;
    }

    public String e() {
        return String.format(Locale.US, "http://mst0%d.is.autonavi.com", Integer.valueOf((new Random(System.currentTimeMillis()).nextInt(100000) % 4) + 1));
    }
}
