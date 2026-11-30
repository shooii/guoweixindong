package com.tencent.liteav.videobase.videobase;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c {
    private static final Map<c$a, Integer> a = new c$1();
    private static final Map<c$c, Integer> b = new c$2();
    private static final Map<c$b, Integer> c = new c$3();
    private static final Map<c$b, Integer> d = new c$4();

    public static int a(c$a c_a) {
        Map<c$a, Integer> map = a;
        if (map.containsKey(c_a)) {
            return map.get(c_a).intValue();
        }
        return 0;
    }
}
