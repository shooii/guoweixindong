package com.amap.api.col.s;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ci$1 implements bv$a {
    private ci a = new ci();

    @Override // com.amap.api.col.s.bv$a
    public final String a(String str, String str2, String str3, String str4) {
        return this.a.a(str, str2, str3, str4);
    }

    @Override // com.amap.api.col.s.bv$a
    public final Map<String, String> b() {
        return this.a.b();
    }

    @Override // com.amap.api.col.s.bv$a
    public final String a() {
        return ci.c();
    }

    @Override // com.amap.api.col.s.bv$a
    public final String a(Context context, String str) {
        return ci.a(context, str);
    }

    @Override // com.amap.api.col.s.bv$a
    public final dm a(byte[] bArr, Map<String, String> map) {
        return new df(bArr, map);
    }
}
