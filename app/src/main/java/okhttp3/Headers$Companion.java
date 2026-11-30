package okhttp3;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.py3;
import defpackage.ts0;
import java.util.Arrays;
import java.util.Map;
import java.util.Map$Entry;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Headers$Companion {
    public /* synthetic */ Headers$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ void access$checkName(Headers$Companion headers$Companion, String str) {
        headers$Companion.checkName(str);
    }

    public static final /* synthetic */ void access$checkValue(Headers$Companion headers$Companion, String str, String str2) {
        headers$Companion.checkValue(str, str2);
    }

    public static final /* synthetic */ String access$get(Headers$Companion headers$Companion, String[] strArr, String str) {
        return headers$Companion.get(strArr, str);
    }

    private final void checkName(String str) {
        if (str.length() <= 0) {
            xm5.a("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
            }
        }
    }

    private final void checkValue(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2));
                sb.append(Util.isSensitiveHeader(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    private final String get(String[] strArr, String str) {
        int length = strArr.length - 2;
        int iC = py3.c(length, 0, -2);
        if (iC > length) {
            return null;
        }
        while (!ap4.p(str, strArr[length], true)) {
            if (length == iC) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
    public final Headers m165deprecated_of(String... strArr) {
        strArr.getClass();
        return of((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final Headers of(Map<String, String> map) {
        map.getClass();
        String[] strArr = new String[map.size() * 2];
        int i = 0;
        for (Map$Entry<String, String> map$Entry : map.entrySet()) {
            String key = map$Entry.getKey();
            String value = map$Entry.getValue();
            String string = cp4.s0(key).toString();
            String string2 = cp4.s0(value).toString();
            checkName(string);
            checkValue(string2, string);
            strArr[i] = string;
            strArr[i + 1] = string2;
            i += 2;
        }
        return new Headers(strArr, null);
    }

    private Headers$Companion() {
    }

    /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
    public final Headers m164deprecated_of(Map<String, String> map) {
        map.getClass();
        return of(map);
    }

    public final Headers of(String... strArr) {
        strArr.getClass();
        if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                String str = strArr2[i2];
                if (str != null) {
                    strArr2[i2] = cp4.s0(str).toString();
                } else {
                    xm5.a("Headers cannot be null");
                    return null;
                }
            }
            int iC = py3.c(0, strArr2.length - 1, 2);
            if (iC >= 0) {
                while (true) {
                    String str2 = strArr2[i];
                    String str3 = strArr2[i + 1];
                    checkName(str2);
                    checkValue(str3, str2);
                    if (i == iC) {
                        break;
                    }
                    i += 2;
                }
            }
            return new Headers(strArr2, null);
        }
        xm5.a("Expected alternating header names and values");
        return null;
    }
}
