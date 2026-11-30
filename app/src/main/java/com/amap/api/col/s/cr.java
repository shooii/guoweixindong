package com.amap.api.col.s;

import cn.jpush.android.service.WakedResultReceiver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cr extends by {
    private byte[] a;
    private String b;

    public cr(byte[] bArr, String str) {
        this.b = WakedResultReceiver.CONTEXT_KEY;
        this.a = (byte[]) bArr.clone();
        this.b = str;
        a(dm$a.SINGLE);
        a(dm$c.HTTP);
    }

    @Override // com.amap.api.col.s.dm
    public final boolean b_() {
        return false;
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.a.length));
        return map;
    }

    @Override // com.amap.api.col.s.dm
    public final byte[] g() {
        return this.a;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        String strC = cd.c(cm.b);
        String str = this.b;
        byte[] bArrA = cd.a(cm.a);
        byte[] bArr = new byte[bArrA.length + 50];
        System.arraycopy(this.a, 0, bArr, 0, 50);
        System.arraycopy(bArrA, 0, bArr, 50, bArrA.length);
        return String.format(strC, WakedResultReceiver.CONTEXT_KEY, str, WakedResultReceiver.CONTEXT_KEY, "open", bz.a(bArr));
    }
}
