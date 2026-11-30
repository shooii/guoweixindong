package com.amap.api.mapcore2d;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
class dc extends ew {
    private String b;
    private Map<String, String> a = new HashMap();
    private Map<String, String> f = new HashMap();

    public void a(Map<String, String> map) {
        this.a.clear();
        this.a.putAll(map);
    }

    public void b(Map<String, String> map) {
        this.f.clear();
        this.f.putAll(map);
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        return this.a;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        return this.f;
    }

    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        return this.b;
    }

    public void a(String str) {
        this.b = str;
    }
}
