package com.amap.api.mapcore2d;

import cn.jiguang.internal.JConstants;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gv {
    public static long a(long j, long j2) {
        try {
            return Math.abs(j - j2) > 31536000000L ? b(j, j2) : j;
        } catch (Throwable unused) {
            return j;
        }
    }

    private static long b(long j, long j2) {
        long jB = b(j2) + a(j);
        long jAbs = Math.abs(jB - j2);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jB));
        int i = calendar.get(11);
        if (i == 23 && jAbs >= 82800000) {
            jB -= JConstants.DAY;
        }
        return (i != 0 || jAbs < 82800000) ? jB : jB + JConstants.DAY;
    }

    private static long a(long j) {
        return j - b(j);
    }

    private static long b(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
