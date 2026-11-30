package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.dl;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum e$e implements dl {
    VALUE(1, "value"),
    TS(2, "ts"),
    GUID(3, "guid");

    private static final Map<String, e$e> d = new HashMap();
    private final short e;
    private final String f;

    static {
        for (e$e e_e : EnumSet.allOf(e$e.class)) {
            d.put(e_e.b(), e_e);
        }
    }

    e$e(short s, String str) {
        this.e = s;
        this.f = str;
    }

    public static e$e a(int i) {
        if (i == 1) {
            return VALUE;
        }
        if (i == 2) {
            return TS;
        }
        if (i != 3) {
            return null;
        }
        return GUID;
    }

    public static e$e b(int i) {
        e$e e_eA = a(i);
        if (e_eA != null) {
            return e_eA;
        }
        ym5.a("Field ", i, " doesn't exist!");
        return null;
    }

    @Override // com.umeng.analytics.pro.dl
    public String b() {
        return this.f;
    }

    public static e$e a(String str) {
        return d.get(str);
    }

    @Override // com.umeng.analytics.pro.dl
    public short a() {
        return this.e;
    }
}
