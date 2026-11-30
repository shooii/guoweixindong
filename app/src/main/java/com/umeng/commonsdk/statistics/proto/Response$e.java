package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.dl;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum Response$e implements dl {
    RESP_CODE(1, "resp_code"),
    MSG(2, "msg"),
    IMPRINT(3, bv.X);

    private static final Map<String, Response$e> d = new HashMap();
    private final short e;
    private final String f;

    static {
        for (Response$e response$e : EnumSet.allOf(Response$e.class)) {
            d.put(response$e.b(), response$e);
        }
    }

    Response$e(short s, String str) {
        this.e = s;
        this.f = str;
    }

    public static Response$e a(int i) {
        if (i == 1) {
            return RESP_CODE;
        }
        if (i == 2) {
            return MSG;
        }
        if (i != 3) {
            return null;
        }
        return IMPRINT;
    }

    public static Response$e b(int i) {
        Response$e response$eA = a(i);
        if (response$eA != null) {
            return response$eA;
        }
        ym5.a("Field ", i, " doesn't exist!");
        return null;
    }

    @Override // com.umeng.analytics.pro.dl
    public String b() {
        return this.f;
    }

    public static Response$e a(String str) {
        return d.get(str);
    }

    @Override // com.umeng.analytics.pro.dl
    public short a() {
        return this.e;
    }
}
