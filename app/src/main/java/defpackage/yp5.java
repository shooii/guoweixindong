package defpackage;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class yp5 {
    public static long a(long j) {
        return j - d(j);
    }

    public static long b(long j, long j2) {
        long jD = d(j2) + a(j);
        long jAbs = Math.abs(jD - j2);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jD));
        int i = calendar.get(11);
        if (i == 23 && jAbs >= 82800000) {
            jD -= 86400000;
        }
        return (i != 0 || jAbs < 82800000) ? jD : jD + 86400000;
    }

    public static long c(long j, long j2, int i) {
        if (i <= 0) {
            return j;
        }
        try {
            return Math.abs(j - j2) > ((long) i) * 31536000000L ? b(j, j2) : j;
        } catch (Throwable unused) {
            return j;
        }
    }

    public static long d(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
