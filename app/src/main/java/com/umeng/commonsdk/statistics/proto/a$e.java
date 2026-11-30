package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.dl;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum a$e implements dl {
    DOMAIN(1, "domain"),
    OLD_ID(2, "old_id"),
    NEW_ID(3, "new_id"),
    TS(4, "ts");

    private static final Map<String, a$e> e = new HashMap();
    private final short f;
    private final String g;

    static {
        for (a$e a_e : EnumSet.allOf(a$e.class)) {
            e.put(a_e.b(), a_e);
        }
    }

    a$e(short s, String str) {
        this.f = s;
        this.g = str;
    }

    public static a$e a(int i) {
        if (i == 1) {
            return DOMAIN;
        }
        if (i == 2) {
            return OLD_ID;
        }
        if (i == 3) {
            return NEW_ID;
        }
        if (i != 4) {
            return null;
        }
        return TS;
    }

    public static a$e b(int i) {
        a$e a_eA = a(i);
        if (a_eA != null) {
            return a_eA;
        }
        ym5.a("Field ", i, " doesn't exist!");
        return null;
    }

    @Override // com.umeng.analytics.pro.dl
    public String b() {
        return this.g;
    }

    public static a$e a(String str) {
        return e.get(str);
    }

    @Override // com.umeng.analytics.pro.dl
    public short a() {
        return this.f;
    }
}
