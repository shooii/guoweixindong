package okhttp3;

import defpackage.nc2;
import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpUrl$Builder$Companion {
    public /* synthetic */ HttpUrl$Builder$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ int access$parsePort(HttpUrl$Builder$Companion httpUrl$Builder$Companion, String str, int i, int i2) {
        return httpUrl$Builder$Companion.parsePort(str, i, i2);
    }

    public static final /* synthetic */ int access$portColonOffset(HttpUrl$Builder$Companion httpUrl$Builder$Companion, String str, int i, int i2) {
        return httpUrl$Builder$Companion.portColonOffset(str, i, i2);
    }

    public static final /* synthetic */ int access$schemeDelimiterOffset(HttpUrl$Builder$Companion httpUrl$Builder$Companion, String str, int i, int i2) {
        return httpUrl$Builder$Companion.schemeDelimiterOffset(str, i, i2);
    }

    public static final /* synthetic */ int access$slashCount(HttpUrl$Builder$Companion httpUrl$Builder$Companion, String str, int i, int i2) {
        return httpUrl$Builder$Companion.slashCount(str, i, i2);
    }

    private final int parsePort(String str, int i, int i2) {
        try {
            int i3 = Integer.parseInt(HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i, i2, "", false, false, false, false, null, 248, null));
            if (1 > i3 || i3 >= 65536) {
                return -1;
            }
            return i3;
        } catch (NumberFormatException unused) {
        }
    }

    private final int portColonOffset(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '[') {
                do {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                } while (str.charAt(i) != ']');
            } else if (cCharAt == ':') {
                return i;
            }
            i++;
        }
        return i2;
    }

    private final int schemeDelimiterOffset(String str, int i, int i2) {
        if (i2 - i < 2) {
            return -1;
        }
        char cCharAt = str.charAt(i);
        if ((nc2.b(cCharAt, 97) >= 0 && nc2.b(cCharAt, 122) <= 0) || (nc2.b(cCharAt, 65) >= 0 && nc2.b(cCharAt, 90) <= 0)) {
            while (true) {
                i++;
                if (i >= i2) {
                    break;
                }
                char cCharAt2 = str.charAt(i);
                if ('a' > cCharAt2 || cCharAt2 >= '{') {
                    if ('A' > cCharAt2 || cCharAt2 >= '[') {
                        if ('0' > cCharAt2 || cCharAt2 >= ':') {
                            if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                if (cCharAt2 == ':') {
                                    return i;
                                }
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    private final int slashCount(String str, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\\' && cCharAt != '/') {
                break;
            }
            i3++;
            i++;
        }
        return i3;
    }

    private HttpUrl$Builder$Companion() {
    }
}
