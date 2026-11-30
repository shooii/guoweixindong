package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xm2 {
    public static final xm2 b = a(new Locale[0]);
    public final ym2 a;

    public xm2(ym2 ym2Var) {
        this.a = ym2Var;
    }

    public static xm2 a(Locale... localeArr) {
        return i(xm2$b.a(localeArr));
    }

    public static xm2 b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = xm2$a.a(strArrSplit[i]);
        }
        return a(localeArr);
    }

    public static xm2 d() {
        return b;
    }

    public static xm2 i(LocaleList localeList) {
        return new xm2(new zm2(localeList));
    }

    public Locale c(int i) {
        return this.a.get(i);
    }

    public boolean e() {
        return this.a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof xm2) && this.a.equals(((xm2) obj).a);
    }

    public int f() {
        return this.a.size();
    }

    public String g() {
        return this.a.a();
    }

    public Object h() {
        return this.a.b();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
