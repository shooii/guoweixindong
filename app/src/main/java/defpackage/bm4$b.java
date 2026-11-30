package defpackage;

import android.graphics.PointF;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bm4$b {
    public static final Pattern c = Pattern.compile("\\{([^}]*)\\}");
    public static final Pattern d = Pattern.compile(f85.F("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
    public static final Pattern e = Pattern.compile(f85.F("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
    public static final Pattern f = Pattern.compile("\\\\an(\\d+)");
    public final int a;
    public final PointF b;

    public bm4$b(int i, PointF pointF) {
        this.a = i;
        this.b = pointF;
    }

    public static int a(String str) {
        Matcher matcher = f.matcher(str);
        if (matcher.find()) {
            return bm4.a((String) fw3.n(matcher.group(1)));
        }
        return -1;
    }

    public static bm4$b b(String str) {
        Matcher matcher = c.matcher(str);
        PointF pointF = null;
        int i = -1;
        while (matcher.find()) {
            String str2 = (String) fw3.n(matcher.group(1));
            try {
                PointF pointFC = c(str2);
                if (pointFC != null) {
                    pointF = pointFC;
                }
            } catch (RuntimeException unused) {
            }
            try {
                int iA = a(str2);
                if (iA != -1) {
                    i = iA;
                }
            } catch (RuntimeException unused2) {
            }
        }
        return new bm4$b(i, pointF);
    }

    public static PointF c(String str) {
        String strGroup;
        String strGroup2;
        Matcher matcher = d.matcher(str);
        Matcher matcher2 = e.matcher(str);
        boolean zFind = matcher.find();
        boolean zFind2 = matcher2.find();
        if (zFind) {
            if (zFind2) {
                nn2.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
            }
            strGroup = matcher.group(1);
            strGroup2 = matcher.group(2);
        } else {
            if (!zFind2) {
                return null;
            }
            strGroup = matcher2.group(1);
            strGroup2 = matcher2.group(2);
        }
        return new PointF(Float.parseFloat(((String) fw3.n(strGroup)).trim()), Float.parseFloat(((String) fw3.n(strGroup2)).trim()));
    }

    public static String d(String str) {
        return c.matcher(str).replaceAll("");
    }
}
