package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.time.ZonedDateTime;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yg2$c implements Function {
    public static Constructor a;
    public static Method b;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
        try {
            if (b == null) {
                b = Class.forName("org.joda.time.DateTimeZone").getMethod("forID", String.class);
            }
            if (a == null) {
                Class<?> cls = Class.forName("org.joda.time.DateTime");
                Class cls2 = Integer.TYPE;
                a = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, cls2, b.getDeclaringClass());
            }
            String id = zonedDateTime.getZone().getId();
            if ("Z".equals(id)) {
                id = "UTC";
            }
            return a.newInstance(Integer.valueOf(zonedDateTime.getYear()), Integer.valueOf(zonedDateTime.getMonthValue()), Integer.valueOf(zonedDateTime.getDayOfMonth()), Integer.valueOf(zonedDateTime.getHour()), Integer.valueOf(zonedDateTime.getMinute()), Integer.valueOf(zonedDateTime.getSecond()), Integer.valueOf(zonedDateTime.getNano() / wt3.CUSTOM_ERROR_CODE_BASE), b.invoke(null, id));
        } catch (Exception e) {
            od2.a("build DateTime error", e);
            return null;
        }
    }
}
