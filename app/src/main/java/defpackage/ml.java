package defpackage;

import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ml implements ed3 {
    public static final long a = wq1.a("x");
    public static final long b = wq1.a("y");
    public static final long c = wq1.a("name");
    public static final long d = wq1.a("size");
    public static final long e = wq1.a("style");
    public static ml f = new ml();

    public static /* synthetic */ Point a(Map map) {
        return c(map);
    }

    public static /* synthetic */ Font b(Map map) {
        return d(map);
    }

    public static /* synthetic */ Point c(Map map) {
        return new Point(((Integer) map.get(Long.valueOf(a))).intValue(), ((Integer) map.get(Long.valueOf(b))).intValue());
    }

    public static /* synthetic */ Font d(Map map) {
        return new Font((String) map.get(Long.valueOf(c)), ((Integer) map.get(Long.valueOf(e))).intValue(), ((Integer) map.get(Long.valueOf(d))).intValue());
    }

    @Override // defpackage.ed3
    public w63 getObjectReader(hd3 hd3Var, Type type) {
        Class cls = Integer.TYPE;
        if (type == Color.class) {
            return jd3.l(new ml$a(), jd3.a("rgb", cls), jd3.a("r", cls), jd3.a("g", cls), jd3.a("b", cls));
        }
        if (type == Point.class) {
            return jd3.l(new kl(), jd3.a("x", cls), jd3.a("y", cls));
        }
        if (type == Font.class) {
            return jd3.l(new ll(), jd3.a("name", String.class), jd3.a("style", cls), jd3.a("size", cls));
        }
        return null;
    }
}
