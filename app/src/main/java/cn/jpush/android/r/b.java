package cn.jpush.android.r;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static HashMap<Integer, HashMap<Integer, cn.jpush.android.t.a>> a = new HashMap<>();
    private static HashMap<Integer, HashMap<Integer, cn.jpush.android.t.a>> b = new HashMap<>();

    public static long a(Context context, long j, boolean z) {
        long j2;
        StringBuilder sb;
        long jMax = Math.max(System.currentTimeMillis() - cn.jpush.android.s.a.a(), 0L);
        long jMax2 = Math.max(j, 0L);
        long jA = a(context);
        if (z) {
            j2 = jMax2 > jMax ? jMax2 - jMax : 0L;
        } else {
            j2 = jMax2;
        }
        long jMax3 = Math.max(jA, j2);
        Logger.d("InAppHelper", "getDelayDisplayTime - stayForegroundTime: " + jMax + ", delayDisTime: " + jMax2 + ", unionDelayTime: " + jA + ", foreDelayTime: " + j2 + ", realDelayTime: " + jMax3);
        if (jMax3 > 0) {
            sb = new StringBuilder("notify inapp should delay to show, delay time: ");
            sb.append(jMax3);
        } else {
            sb = new StringBuilder("notify inapp display directory, stay foreground time: ");
            sb.append(jMax);
        }
        sb.append(", server delay time: ");
        sb.append(jMax2);
        Logger.d("InAppHelper", sb.toString());
        return jMax3;
    }

    private static cn.jpush.android.t.a b(Context context, cn.jpush.android.d.d dVar, int i) {
        Float fValueOf = Float.valueOf(0.3f);
        boolean zC = cn.jpush.android.u.b.c(i);
        if (40 != i && !zC) {
            return new cn.jpush.android.t.a().e(-1).f(-1);
        }
        DisplayMetrics displayMetricsA = p.a(context);
        cn.jpush.android.t.a aVarB = new cn.jpush.android.t.a().a(fValueOf).b(fValueOf).a(Integer.valueOf((int) (displayMetricsA.heightPixels * 0.5f))).b(Integer.valueOf((int) (displayMetricsA.widthPixels * 0.9f))).e(-1).f(Integer.valueOf(zC ? -2 : p.a(context, 94))).c(Integer.valueOf(dVar.aH == 0 ? 48 : 80)).d(65824).a(Integer.valueOf((int) (displayMetricsA.heightPixels * 0.5f))).b(Integer.valueOf((int) (displayMetricsA.widthPixels * 0.9f)));
        Boolean bool = Boolean.TRUE;
        return aVarB.a(true).a(bool).b(bool).b(true).a(dVar.bb * 1000).b(500.0f).c(500.0f);
    }

    private static cn.jpush.android.t.a c(Context context, cn.jpush.android.d.d dVar, int i) {
        Float fValueOf = Float.valueOf(0.3f);
        boolean zC = cn.jpush.android.u.b.c(i);
        if (40 != i && !zC) {
            return new cn.jpush.android.t.a().e(-1).f(-1);
        }
        DisplayMetrics displayMetricsA = p.a(context);
        cn.jpush.android.t.a aVarF = new cn.jpush.android.t.a().a(fValueOf).b(fValueOf).a(Integer.valueOf((int) (displayMetricsA.heightPixels * 0.5f))).b(Integer.valueOf((int) (displayMetricsA.widthPixels * 0.9f))).c(Integer.valueOf(dVar.aH == 0 ? 48 : 80)).d(65824).e(Integer.valueOf(displayMetricsA.heightPixels)).f(Integer.valueOf(zC ? -2 : p.a(context, 94)));
        Boolean bool = Boolean.TRUE;
        return aVarF.a(true).a(bool).b(bool).b(true).a(dVar.bb * 1000).b(500.0f).c(500.0f);
    }

    private static long a(Context context) {
        long j = 0;
        try {
            String strB = cn.jpush.android.p.a.b(context);
            if (!TextUtils.isEmpty(strB)) {
                String[] strArrSplit = strB.split(",");
                long j2 = Long.parseLong(strArrSplit[0]);
                int i = Integer.parseInt(strArrSplit[1]);
                Logger.d("InAppHelper", "checkUnionTopBannerTime, topBanner exposureTime: " + j2 + ", server exposureTime: " + i);
                long jCurrentTimeMillis = System.currentTimeMillis() - (j2 + 3000);
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 0;
                }
                long j3 = i;
                if (jCurrentTimeMillis < j3) {
                    j = j3 - jCurrentTimeMillis;
                }
                Logger.d("InAppHelper", "checkUnionTopBannerTime, should delay time: " + j + ", leftTime: " + jCurrentTimeMillis);
            }
        } catch (Throwable unused) {
        }
        return j;
    }

    public static cn.jpush.android.t.a a(Context context, int i) {
        HashMap<Integer, cn.jpush.android.t.a> map;
        HashMap<Integer, HashMap<Integer, cn.jpush.android.t.a>> map2;
        String str;
        int i2 = context.getResources().getConfiguration().orientation;
        Logger.d("InAppHelper", "current orientation state: " + i2 + " type=" + i);
        if (i2 < 0) {
            str = "[getLayoutConfig] get screen orientation failed, curOrientation: " + i2;
        } else {
            if (i2 == 2) {
                map2 = b;
            } else {
                if (i2 == 1) {
                    map2 = a;
                } else {
                    map = null;
                }
                Logger.d("InAppHelper", "current map: " + map + " type=" + i);
                if (map == null && map.size() != 0) {
                    return map.get(Integer.valueOf(i2));
                }
                str = "current is null ";
            }
            map = map2.get(Integer.valueOf(i));
            Logger.d("InAppHelper", "current map: " + map + " type=" + i);
            if (map == null) {
            }
            str = "current is null ";
        }
        Logger.d("InAppHelper", str);
        return null;
    }

    public static void a(Context context, long j) {
        cn.jpush.android.p.a.a(context, System.currentTimeMillis() + "," + (j * 1000));
    }

    public static void a(Context context, cn.jpush.android.d.d dVar, int i) {
        a.clear();
        b.clear();
        cn.jpush.android.t.a aVarB = b(context, dVar, i);
        HashMap<Integer, cn.jpush.android.t.a> map = new HashMap<>();
        map.put(1, aVarB);
        a.put(Integer.valueOf(i), map);
        cn.jpush.android.t.a aVarC = c(context, dVar, i);
        HashMap<Integer, cn.jpush.android.t.a> map2 = new HashMap<>();
        map2.put(2, aVarC);
        b.put(Integer.valueOf(i), map2);
    }

    public static long b(Context context, long j) {
        try {
            long jA = cn.jpush.android.p.a.a(context);
            Logger.d("InAppHelper", "getIntervalTime lastShowMessageTime=" + jA);
            if (jA <= 0) {
                return j;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jAbs = Math.abs(jCurrentTimeMillis - jA);
            Logger.d("InAppHelper", "getIntervalTime currentTimeMillis=" + jCurrentTimeMillis);
            Logger.d("InAppHelper", "getIntervalTime diff=" + jAbs);
            if (jAbs > j) {
                Logger.d("InAppHelper", "getIntervalTime return value= 0");
                return 0L;
            }
            StringBuilder sb = new StringBuilder("getIntervalTime return value= ");
            long j2 = j - jAbs;
            sb.append(j2);
            Logger.d("InAppHelper", sb.toString());
            return j2;
        } catch (Throwable unused) {
            Logger.d("InAppHelper", "getIntervalTime return intervalTime= " + j);
            return j;
        }
    }
}
