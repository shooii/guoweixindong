package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pj2$a {
    public static final String d;
    public static final Map e;
    public boolean a = true;
    public Map b = e;
    public boolean c = true;

    static {
        String strB = b();
        d = strB;
        HashMap map = new HashMap(2);
        if (!TextUtils.isEmpty(strB)) {
            map.put("User-Agent", Collections.singletonList(new pj2$b(strB)));
        }
        e = Collections.unmodifiableMap(map);
    }

    public static String b() {
        String property = System.getProperty("http.agent");
        if (TextUtils.isEmpty(property)) {
            return property;
        }
        int length = property.length();
        StringBuilder sb = new StringBuilder(property.length());
        for (int i = 0; i < length; i++) {
            char cCharAt = property.charAt(i);
            if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                sb.append(cCharAt);
            } else {
                sb.append('?');
            }
        }
        return sb.toString();
    }

    public pj2 a() {
        this.a = true;
        return new pj2(this.b);
    }
}
