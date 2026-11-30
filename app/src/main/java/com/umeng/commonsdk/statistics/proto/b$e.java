package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.dl;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum b$e implements dl {
    IDENTITY(1, "identity"),
    TS(2, "ts"),
    VERSION(3, "version");

    private static final Map<String, b$e> d = new HashMap();
    private final short e;
    private final String f;

    static {
        for (b$e b_e : EnumSet.allOf(b$e.class)) {
            d.put(b_e.b(), b_e);
        }
    }

    b$e(short s, String str) {
        this.e = s;
        this.f = str;
    }

    public static b$e a(int i) {
        if (i == 1) {
            return IDENTITY;
        }
        if (i == 2) {
            return TS;
        }
        if (i != 3) {
            return null;
        }
        return VERSION;
    }

    public static b$e b(int i) {
        b$e b_eA = a(i);
        if (b_eA != null) {
            return b_eA;
        }
        ym5.a("Field ", i, " doesn't exist!");
        return null;
    }

    @Override // com.umeng.analytics.pro.dl
    public String b() {
        return this.f;
    }

    public static b$e a(String str) {
        return d.get(str);
    }

    @Override // com.umeng.analytics.pro.dl
    public short a() {
        return this.e;
    }
}
