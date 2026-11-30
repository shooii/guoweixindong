package com.umeng.analytics.pro;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum bw$e implements dl {
    VERSION(1, "version"),
    ADDRESS(2, "address"),
    SIGNATURE(3, com.umeng.ccg.a.A),
    SERIAL_NUM(4, "serial_num"),
    TS_SECS(5, "ts_secs"),
    LENGTH(6, "length"),
    ENTITY(7, "entity"),
    GUID(8, "guid"),
    CHECKSUM(9, "checksum"),
    CODEX(10, "codex");

    private static final Map<String, bw$e> k = new HashMap();
    private final short l;
    private final String m;

    static {
        for (bw$e bw_e : EnumSet.allOf(bw$e.class)) {
            k.put(bw_e.b(), bw_e);
        }
    }

    bw$e(short s, String str) {
        this.l = s;
        this.m = str;
    }

    public static bw$e a(int i) {
        switch (i) {
            case 1:
                return VERSION;
            case 2:
                return ADDRESS;
            case 3:
                return SIGNATURE;
            case 4:
                return SERIAL_NUM;
            case 5:
                return TS_SECS;
            case 6:
                return LENGTH;
            case 7:
                return ENTITY;
            case 8:
                return GUID;
            case 9:
                return CHECKSUM;
            case 10:
                return CODEX;
            default:
                return null;
        }
    }

    public static bw$e b(int i) {
        bw$e bw_eA = a(i);
        if (bw_eA != null) {
            return bw_eA;
        }
        ym5.a("Field ", i, " doesn't exist!");
        return null;
    }

    @Override // com.umeng.analytics.pro.dl
    public String b() {
        return this.m;
    }

    public static bw$e a(String str) {
        return k.get(str);
    }

    @Override // com.umeng.analytics.pro.dl
    public short a() {
        return this.l;
    }
}
