package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d {
    public static final long a = 1000;
    public static final String b = "_LAST_FIELD";
    public static final String c = "3749699455";
    public static final String d = "2130669566";
    public static final String e = "262139";
    public static final String f = "1983";
    public static final int g = 64;
    private static Map<String, String[]> l = new HashMap();
    public static String[] h = new String[d$a.values().length];
    public static String[] i = new String[d$b.values().length];
    public static String[] j = new String[d$c.values().length];
    public static String[] k = new String[d$d.values().length];

    static {
        String[] strArr = h;
        if (strArr != null && strArr.length > 0) {
            for (int i2 = 0; i2 < d$a.values().length; i2++) {
                h[i2] = d$a.values()[i2].toString();
            }
            Map<String, String[]> map = l;
            if (map != null) {
                map.put(d$a.class.getName(), h);
            }
        }
        String[] strArr2 = i;
        if (strArr2 != null && strArr2.length > 0) {
            for (int i3 = 0; i3 < d$b.values().length; i3++) {
                i[i3] = d$b.values()[i3].toString();
            }
            Map<String, String[]> map2 = l;
            if (map2 != null) {
                map2.put(d$b.class.getName(), i);
            }
        }
        String[] strArr3 = j;
        if (strArr3 != null && strArr3.length > 0) {
            for (int i4 = 0; i4 < d$c.values().length; i4++) {
                j[i4] = d$c.values()[i4].toString();
            }
            Map<String, String[]> map3 = l;
            if (map3 != null) {
                map3.put(d$c.class.getName(), j);
            }
        }
        String[] strArr4 = k;
        if (strArr4 == null || strArr4.length <= 0) {
            return;
        }
        for (int i5 = 0; i5 < d$d.values().length; i5++) {
            k[i5] = d$d.values()[i5].toString();
        }
        Map<String, String[]> map4 = l;
        if (map4 != null) {
            map4.put(d$d.class.getName(), k);
        }
    }

    public static boolean a(String str) {
        return (str == null || str.length() <= 0 || b.equalsIgnoreCase(str)) ? false : true;
    }

    public static String[] b(String str) {
        if (str == null || str.length() <= 0 || !l.containsKey(str)) {
            return null;
        }
        return l.get(str);
    }
}
