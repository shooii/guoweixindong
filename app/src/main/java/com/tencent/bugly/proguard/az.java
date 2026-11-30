package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.app.ActivityManager$ProcessErrorStateInfo;
import android.os.Process;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class az {
    public static ActivityManager$ProcessErrorStateInfo a(ActivityManager activityManager, long j) {
        if (!aa.i()) {
            al.c("not allow collect anr process info, anr monitor is disabled", new Object[0]);
            return null;
        }
        if (activityManager == null) {
            al.c("get anr state, ActivityManager is null", new Object[0]);
            return null;
        }
        al.c("get anr state, timeout:%d", Long.valueOf(j));
        long j2 = j / 500;
        int i = 0;
        while (true) {
            ActivityManager$ProcessErrorStateInfo activityManager$ProcessErrorStateInfoA = a(activityManager.getProcessesInErrorState());
            if (activityManager$ProcessErrorStateInfoA == null) {
                al.c("found proc state is null", new Object[0]);
            } else {
                int i2 = activityManager$ProcessErrorStateInfoA.condition;
                if (i2 == 2) {
                    al.c("found proc state is anr! proc:%s", activityManager$ProcessErrorStateInfoA.processName);
                    return activityManager$ProcessErrorStateInfoA;
                }
                if (i2 == 1) {
                    al.c("found proc state is crashed!", new Object[0]);
                    return null;
                }
            }
            int i3 = i + 1;
            if (i >= j2) {
                return a("Find process anr, but unable to get anr message.");
            }
            al.c("try the %s times:", Integer.valueOf(i3));
            ap.b(500L);
            i = i3;
        }
    }

    private static ActivityManager$ProcessErrorStateInfo a(String str) {
        ActivityManager$ProcessErrorStateInfo activityManager$ProcessErrorStateInfo = new ActivityManager$ProcessErrorStateInfo();
        activityManager$ProcessErrorStateInfo.pid = Process.myPid();
        activityManager$ProcessErrorStateInfo.processName = z.a(Process.myPid());
        activityManager$ProcessErrorStateInfo.shortMsg = str;
        return activityManager$ProcessErrorStateInfo;
    }

    private static ActivityManager$ProcessErrorStateInfo a(List<ActivityManager$ProcessErrorStateInfo> list) {
        if (list != null && !list.isEmpty()) {
            int iMyPid = Process.myPid();
            for (ActivityManager$ProcessErrorStateInfo activityManager$ProcessErrorStateInfo : list) {
                if (activityManager$ProcessErrorStateInfo.pid == iMyPid) {
                    if (TextUtils.isEmpty(activityManager$ProcessErrorStateInfo.longMsg)) {
                        return null;
                    }
                    al.c("found current proc in the error state", new Object[0]);
                    return activityManager$ProcessErrorStateInfo;
                }
            }
            al.c("current proc not in the error state", new Object[0]);
            return null;
        }
        al.c("error state info list is null", new Object[0]);
        return null;
    }
}
