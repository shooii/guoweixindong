package com.huawei.hms.framework.network.grs.h;

import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d {
    private static final Map<String, d$a> a = new ConcurrentHashMap(16);

    public static d$a a(String str) {
        StringBuilder sb = new StringBuilder("map size of get is before: ");
        Map<String, d$a> map = a;
        sb.append(map.size());
        Logger.v("RequestUtil", sb.toString());
        d$a d_a = map.get(str);
        Logger.v("RequestUtil", "map size of get is after: " + map.size());
        return d_a;
    }

    public static void a(String str, d$a d_a) {
        StringBuilder sb = new StringBuilder("map size of put is before: ");
        Map<String, d$a> map = a;
        sb.append(map.size());
        Logger.v("RequestUtil", sb.toString());
        map.put(str, d_a);
        Logger.v("RequestUtil", "map size of put is after: " + map.size());
    }
}
