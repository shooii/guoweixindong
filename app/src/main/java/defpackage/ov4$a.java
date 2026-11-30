package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ov4$a {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final int e;
    public final String f;
    public final int g;

    public ov4$a(String str, String str2, boolean z, int i, String str3, int i2) {
        this.a = str;
        this.b = str2;
        this.d = z;
        this.e = i;
        this.c = c(str2);
        this.f = str3;
        this.g = i2;
    }

    public static boolean a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (i2 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')' && (i = i - 1) == 0 && i2 != str.length() - 1) {
                return false;
            }
        }
        return i == 0;
    }

    public static boolean b(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        if (a(str)) {
            return str.substring(1, str.length() - 1).trim().equals(str2);
        }
        return false;
    }

    public static int c(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.US);
        if (upperCase.contains("INT")) {
            return 3;
        }
        if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
            return 2;
        }
        if (upperCase.contains("BLOB")) {
            return 5;
        }
        return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov4$a)) {
            return false;
        }
        ov4$a ov4_a = (ov4$a) obj;
        if (this.e != ov4_a.e || !this.a.equals(ov4_a.a) || this.d != ov4_a.d) {
            return false;
        }
        if (this.g == 1 && ov4_a.g == 2 && (str2 = this.f) != null && !b(str2, ov4_a.f)) {
            return false;
        }
        if (this.g == 2 && ov4_a.g == 1 && (str = ov4_a.f) != null && !b(str, this.f)) {
            return false;
        }
        int i = this.g;
        if (i != 0 && i == ov4_a.g) {
            String str3 = this.f;
            String str4 = ov4_a.f;
            if (str3 == null ? str4 != null : !b(str3, str4)) {
                return false;
            }
        }
        return this.c == ov4_a.c;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.c) * 31) + (this.d ? 1231 : 1237)) * 31) + this.e;
    }

    public String toString() {
        return "Column{name='" + this.a + "', type='" + this.b + "', affinity='" + this.c + "', notNull=" + this.d + ", primaryKeyPosition=" + this.e + ", defaultValue='" + this.f + "'}";
    }
}
