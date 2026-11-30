package defpackage;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yg2$b implements Function {
    public static Class a;
    public static ToIntFunction b;
    public static ToIntFunction c;
    public static ToIntFunction d;
    public static ToIntFunction e;
    public static ToIntFunction f;
    public static ToIntFunction g;
    public static ToIntFunction h;
    public static Function i;
    public static Function j;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        try {
            Class<?> cls = a;
            if (cls == null) {
                cls = Class.forName("org.joda.time.DateTime");
                a = cls;
            }
            if (b == null) {
                b = ri2.h(cls.getMethod("getYear", null));
            }
            if (c == null) {
                c = ri2.h(a.getMethod("getMonthOfYear", null));
            }
            if (d == null) {
                d = ri2.h(a.getMethod("getDayOfMonth", null));
            }
            if (e == null) {
                e = ri2.h(a.getMethod("getHourOfDay", null));
            }
            if (f == null) {
                f = ri2.h(a.getMethod("getMinuteOfHour", null));
            }
            if (g == null) {
                g = ri2.h(a.getMethod("getSecondOfMinute", null));
            }
            if (h == null) {
                h = ri2.h(a.getMethod("getMillisOfSecond", null));
            }
            if (i == null) {
                i = ri2.d(a.getMethod("getZone", null));
            }
            if (j == null) {
                j = ri2.d(Class.forName("org.joda.time.DateTimeZone").getMethod("getID", null));
            }
            return ZonedDateTime.of(b.applyAsInt(obj), c.applyAsInt(obj), d.applyAsInt(obj), e.applyAsInt(obj), f.applyAsInt(obj), g.applyAsInt(obj), h.applyAsInt(obj) * wt3.CUSTOM_ERROR_CODE_BASE, ZoneId.of((String) j.apply(i.apply(obj))));
        } catch (Exception e2) {
            od2.a("convert joda org.joda.time.DateTime to java.time.ZonedDateTime error", e2);
            return null;
        }
    }
}
