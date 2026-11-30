package com.amap.api.col.s;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class df extends dm {
    private byte[] a;
    private Map<String, String> b;

    public df(byte[] bArr, Map<String, String> map) {
        this.a = bArr;
        this.b = map;
        a(dm$a.SINGLE);
        a(dm$c.HTTPS);
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> e() {
        return this.b;
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> f() {
        return null;
    }

    @Override // com.amap.api.col.s.dm
    public final byte[] g() {
        return this.a;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return "https://adiu.amap.com/ws/device/adius";
    }
}
