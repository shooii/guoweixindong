package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class wq1 {
    public static long a(String str) {
        if (str.length() <= 8) {
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    int length = str.length() - 1;
                    long j = 0;
                    while (length >= 0) {
                        char cCharAt = str.charAt(length);
                        j = length == str.length() + (-1) ? (byte) cCharAt : (j << 8) + ((long) cCharAt);
                        length--;
                    }
                    if (j == 0) {
                        break;
                    }
                    return j;
                }
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 > 255 || (i == 0 && cCharAt2 == 0)) {
                    break;
                }
                i++;
            }
        }
        long jCharAt = -3750763034362895579L;
        for (int i2 = 0; i2 < str.length(); i2++) {
            jCharAt = (jCharAt ^ ((long) str.charAt(i2))) * 1099511628211L;
        }
        return jCharAt;
    }

    public static long b(String str) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= str.length()) {
                if (str.length() - i2 > 8) {
                    break;
                }
                int i3 = 0;
                long j = 0;
                for (int length = str.length() - 1; length >= 0; length--) {
                    char cCharAt = str.charAt(length);
                    if (cCharAt != '-' && cCharAt != '_' && cCharAt != ' ') {
                        if (cCharAt >= 'A' && cCharAt <= 'Z') {
                            cCharAt = (char) (cCharAt + ' ');
                        }
                        j = i3 == 0 ? (byte) cCharAt : (j << 8) + ((long) cCharAt);
                        i3++;
                    }
                }
                if (j == 0) {
                    break;
                }
                return j;
            }
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 > 255 || (i == 0 && cCharAt2 == 0)) {
                break;
            }
            if (cCharAt2 == '-' || cCharAt2 == '_' || cCharAt2 == ' ') {
                i2++;
            }
            i++;
        }
        long j2 = -3750763034362895579L;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt3 = str.charAt(i4);
            if (cCharAt3 != '-' && cCharAt3 != '_' && cCharAt3 != ' ') {
                if (cCharAt3 >= 'A' && cCharAt3 <= 'Z') {
                    cCharAt3 = (char) (cCharAt3 + ' ');
                }
                j2 = (j2 ^ ((long) cCharAt3)) * 1099511628211L;
            }
        }
        return j2;
    }
}
