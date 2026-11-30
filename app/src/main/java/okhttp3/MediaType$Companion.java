package okhttp3;

import defpackage.ap4;
import defpackage.ts0;
import defpackage.u42;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MediaType$Companion {
    public /* synthetic */ MediaType$Companion(ts0 ts0Var) {
        this();
    }

    /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
    public final MediaType m191deprecated_get(String str) {
        str.getClass();
        return get(str);
    }

    /* JADX INFO: renamed from: -deprecated_parse, reason: not valid java name */
    public final MediaType m192deprecated_parse(String str) {
        str.getClass();
        return parse(str);
    }

    public final MediaType get(String str) {
        str.getClass();
        Matcher matcher = MediaType.access$getTYPE_SUBTYPE$cp().matcher(str);
        if (!matcher.lookingAt()) {
            u42.a("No subtype found for: \"", str, 34);
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strGroup.toLowerCase(locale);
        lowerCase.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        locale.getClass();
        String lowerCase2 = strGroup2.toLowerCase(locale);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = MediaType.access$getPARAMETER$cp().matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + StringUtil.DOUBLE_QUOTE).toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (ap4.B(strGroup4, "'", false, 2, null) && ap4.o(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new MediaType(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]), null);
    }

    public final MediaType parse(String str) {
        str.getClass();
        try {
            return get(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private MediaType$Companion() {
    }
}
