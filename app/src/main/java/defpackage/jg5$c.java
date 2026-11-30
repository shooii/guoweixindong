package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jg5$c {
    public final String a;
    public final int b;
    public final String c;
    public final Set d;

    public jg5$c(String str, int i, String str2, Set set) {
        this.b = i;
        this.a = str;
        this.c = str2;
        this.d = set;
    }

    public static jg5$c a(String str, int i) {
        String str2;
        String strTrim = str.trim();
        fw3.d(!strTrim.isEmpty());
        int iIndexOf = strTrim.indexOf(" ");
        if (iIndexOf == -1) {
            str2 = "";
        } else {
            String strTrim2 = strTrim.substring(iIndexOf).trim();
            strTrim = strTrim.substring(0, iIndexOf);
            str2 = strTrim2;
        }
        String[] strArrH1 = f85.h1(strTrim, "\\.");
        String str3 = strArrH1[0];
        HashSet hashSet = new HashSet();
        for (int i2 = 1; i2 < strArrH1.length; i2++) {
            hashSet.add(strArrH1[i2]);
        }
        return new jg5$c(str3, i, str2, hashSet);
    }

    public static jg5$c b() {
        return new jg5$c("", 0, "", Collections.EMPTY_SET);
    }
}
