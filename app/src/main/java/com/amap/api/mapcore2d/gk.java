package com.amap.api.mapcore2d;

import com.amap.api.maps2d.MapsInitializer;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gk {
    private static final String[] b = {"com.amap.api.maps", "com.amap.api.mapcore", "com.autonavi.amap.mapcore", "com.amap.api.3dmap.admic", "com.amap.api.trace", "com.amap.api.trace.core"};
    private static final String[] c = {"com.amap.api.mapcore2d", "com.amap.api.maps2d"};
    private static final String[] d = {"com.amap.trace"};
    static da a = null;

    public static da a() throws cp {
        Class<?> cls;
        Class<?> cls2;
        da daVar = a;
        if (daVar != null) {
            return daVar;
        }
        try {
            cls = Class.forName("com.amap.api.maps.MapsInitializer");
        } catch (Throwable unused) {
            cls = null;
        }
        try {
            if (cls != null) {
                String str = (String) gw.a(cls, "getVersion", (Object[]) null, (Class<?>[]) null);
                a = new da$a("3dmap", str, "AMAP_SDK_Android_Map_" + str).a(b).a();
            } else {
                String str2 = MapsInitializer.sdcardDir;
                try {
                    String str3 = (String) gw.a((Class<?>) MapsInitializer.class, "getVersion", (Object[]) null, (Class<?>[]) null);
                    a = new da$a("2dmap", str3, "AMAP_SDK_Android_2DMap_" + str3).a(c).a();
                } catch (Throwable unused2) {
                }
                cls = MapsInitializer.class;
            }
        } catch (Throwable unused3) {
        }
        if (cls == null) {
            try {
                cls2 = Class.forName("com.amap.trace.AMapTraceClient");
            } catch (Throwable unused4) {
                cls2 = null;
            }
            if (cls2 != null) {
                try {
                    String str4 = (String) gw.a(cls2, "getVersion", (Object[]) null, (Class<?>[]) null);
                    a = new da$a("trace", str4, "AMAP_TRACE_Android_" + str4).a(d).a();
                } catch (Throwable unused5) {
                }
            }
        }
        return a;
    }

    public static boolean a(gg ggVar) {
        if (ggVar == null || ggVar.d().equals("8") || ggVar.d().equals("5") || ggVar.d().equals("6")) {
            return false;
        }
        return a((Inner_3dMap_location) ggVar);
    }

    public static boolean a(Inner_3dMap_location inner_3dMap_location) {
        double longitude = inner_3dMap_location.getLongitude();
        double latitude = inner_3dMap_location.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }
}
