package cn.jiguang.av;

import android.util.Pair;
import cn.jiguang.internal.JConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j {
    private static HashMap<Object, Pair<Long, Integer>> a = new HashMap<>();

    public static boolean a(Object obj, long j, int i) {
        int iIntValue;
        Pair<Long, Integer> pair;
        if (j <= 0) {
            j = JConstants.HOUR;
        }
        if (i <= 0) {
            i = Integer.MAX_VALUE;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!a.containsKey(obj) || (pair = a.get(obj)) == null) {
                iIntValue = 0;
            } else {
                long jLongValue = ((Long) pair.first).longValue();
                iIntValue = ((Integer) pair.second).intValue();
                long jAbs = Math.abs(jCurrentTimeMillis - jLongValue);
                cn.jiguang.w.f.c("ApiFrequency", "check api frequency, functionName: " + obj + "; callApiInternalTimeLimit: " + j + ", diffInternalTime: " + jAbs + "; callApiTimesLimit： " + i + ", currentApiCallTimes: " + iIntValue);
                if (jAbs <= j || iIntValue >= i) {
                    return true;
                }
            }
            a.put(obj, new Pair<>(Long.valueOf(jCurrentTimeMillis), Integer.valueOf(iIntValue + 1)));
        } catch (Throwable th) {
            cn.jiguang.w.f.i("ApiFrequency", "isFrequency failed: " + th.getMessage());
        }
        return false;
    }

    public static boolean a(Object obj, long j) {
        return a(obj, j, 0);
    }
}
