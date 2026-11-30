package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.dl;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum c$e implements dl {
    SNAPSHOTS(1, "snapshots"),
    JOURNALS(2, "journals"),
    CHECKSUM(3, "checksum");

    private static final Map<String, c$e> d = new HashMap();
    private final short e;
    private final String f;

    static {
        for (c$e c_e : EnumSet.allOf(c$e.class)) {
            d.put(c_e.b(), c_e);
        }
    }

    c$e(short s, String str) {
        this.e = s;
        this.f = str;
    }

    public static c$e a(int i) {
        if (i == 1) {
            return SNAPSHOTS;
        }
        if (i == 2) {
            return JOURNALS;
        }
        if (i != 3) {
            return null;
        }
        return CHECKSUM;
    }

    public static c$e b(int i) {
        c$e c_eA = a(i);
        if (c_eA != null) {
            return c_eA;
        }
        ym5.a("Field ", i, " doesn't exist!");
        return null;
    }

    @Override // com.umeng.analytics.pro.dl
    public String b() {
        return this.f;
    }

    public static c$e a(String str) {
        return d.get(str);
    }

    @Override // com.umeng.analytics.pro.dl
    public short a() {
        return this.e;
    }
}
