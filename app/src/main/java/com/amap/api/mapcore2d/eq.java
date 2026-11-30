package com.amap.api.mapcore2d;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eq extends ew {
    private byte[] a;
    private Map<String, String> b;

    public eq(byte[] bArr, Map<String, String> map) {
        this.a = bArr;
        this.b = map;
    }

    @Override // com.amap.api.mapcore2d.ew
    public byte[] a_() {
        return this.a;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        return null;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        return this.b;
    }

    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        return "https://adiu.amap.com/ws/device/adius";
    }
}
