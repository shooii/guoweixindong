package com.amap.api.mapcore2d;

import cn.jpush.android.service.WakedResultReceiver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dn extends ew {
    private byte[] a;
    private String b;

    public dn(byte[] bArr, String str) {
        this.b = WakedResultReceiver.CONTEXT_KEY;
        this.a = (byte[]) bArr.clone();
        this.b = str;
    }

    private String b() {
        byte[] bArrA = db.a(dj.b);
        byte[] bArr = new byte[bArrA.length + 50];
        System.arraycopy(this.a, 0, bArr, 0, 50);
        System.arraycopy(bArrA, 0, bArr, 50, bArrA.length);
        return cx.a(bArr);
    }

    @Override // com.amap.api.mapcore2d.ew
    public byte[] a_() {
        return this.a;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.a.length));
        return map;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        return null;
    }

    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        return String.format(db.c(dj.c), WakedResultReceiver.CONTEXT_KEY, this.b, WakedResultReceiver.CONTEXT_KEY, "open", b());
    }
}
