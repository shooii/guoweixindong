package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.dl;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum d$e implements dl {
    PROPERTY(1, "property"),
    VERSION(2, "version"),
    CHECKSUM(3, "checksum");

    private static final Map<String, d$e> d = new HashMap();
    private final short e;
    private final String f;

    static {
        for (d$e d_e : EnumSet.allOf(d$e.class)) {
            d.put(d_e.b(), d_e);
        }
    }

    d$e(short s, String str) {
        this.e = s;
        this.f = str;
    }

    public static d$e a(int i) {
        if (i == 1) {
            return PROPERTY;
        }
        if (i == 2) {
            return VERSION;
        }
        if (i != 3) {
            return null;
        }
        return CHECKSUM;
    }

    public static d$e b(int i) {
        d$e d_eA = a(i);
        if (d_eA != null) {
            return d_eA;
        }
        ym5.a("Field ", i, " doesn't exist!");
        return null;
    }

    @Override // com.umeng.analytics.pro.dl
    public String b() {
        return this.f;
    }

    public static d$e a(String str) {
        return d.get(str);
    }

    @Override // com.umeng.analytics.pro.dl
    public short a() {
        return this.e;
    }
}
