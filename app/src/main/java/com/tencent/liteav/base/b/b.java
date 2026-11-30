package com.tencent.liteav.base.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b {
    private static final long a = 1000;
    private final Map<String, a> b = new HashMap();

    public final synchronized a a(String str) {
        a aVar;
        aVar = this.b.get(str);
        if (aVar == null) {
            aVar = new a(a);
            this.b.put(str, aVar);
        }
        return aVar;
    }
}
