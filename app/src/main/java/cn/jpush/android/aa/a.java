package cn.jpush.android.aa;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private Context a;
    private b b;

    private a() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(Context context, String str) {
        String str2;
        a(context);
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1589456679:
                if (str.equals("clear_all_notify")) {
                    b = 0;
                }
                break;
            case -1346339041:
                if (str.equals("set_mobile")) {
                    b = 1;
                }
                break;
            case -1258365551:
                if (str.equals("clear_by_id")) {
                    b = 2;
                }
                break;
            case -834809288:
                if (str.equals("is_enable")) {
                    b = 3;
                }
                break;
            case -653414577:
                if (str.equals("clear_local_notify")) {
                    b = 4;
                }
                break;
            case -370069005:
                if (str.equals("geo_interval")) {
                    b = 5;
                }
                break;
            case -98347653:
                if (str.equals("add_local_notify")) {
                    b = 6;
                }
                break;
            case -63913041:
                if (str.equals("geo_fence_max_num")) {
                    b = 7;
                }
                break;
            case 283445295:
                if (str.equals("delete_geo_fence")) {
                    b = 8;
                }
                break;
            case 784590234:
                if (str.equals("go_settings")) {
                    b = 9;
                }
                break;
            case 1554655777:
                if (str.equals("rm_local_notify")) {
                    b = 10;
                }
                break;
            case 1833972392:
                if (str.equals("on_check")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
        }
        switch (b) {
            case 0:
                str2 = "JPushInterface#clearAllNotifications";
                break;
            case 1:
                str2 = "JPushInterface#setMobileNumber";
                break;
            case 2:
                str2 = "JPushInterface#clearNotificationById";
                break;
            case 3:
                str2 = "JPushInterface#isNotificationEnabled";
                break;
            case 4:
                str2 = "JPushInterface#clearLocalNotifications";
                break;
            case 5:
                str2 = "JPushInterface#setGeofenceInterval";
                break;
            case 6:
                str2 = "JPushInterface#addLocalNotification";
                break;
            case 7:
                str2 = "JPushInterface#setMaxGeofenceNumber";
                break;
            case 8:
                str2 = "JPushInterface#deleteGeofence";
                break;
            case 9:
                str2 = "JPushInterface#goToAppNotificationSettings";
                break;
            case 10:
                str2 = "JPushInterface#removeLocalNotification";
                break;
            case 11:
                str2 = "JPushMessageReceiver#onNotificationSettingsCheck";
                break;
            default:
                str2 = "";
                break;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Logger.d("JPushApiStatistics", "  statistic api =".concat(str2));
        JCoreHelper.normalExecutor(this.a, null, new a$a(this, str2));
    }

    public void b() {
        long jLongValue = ((Long) Sp.get(this.a, Key.LastReportApiStatisticTime())).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - jLongValue);
        if (jLongValue == 0 || jAbs >= JConstants.DAY) {
            JCoreHelper.normalExecutor(this.a, null, new a$a(this, ""));
            return;
        }
        Logger.dd("JPushApiStatistics", "Less 24 hours since the last report so return. lastTime=" + jLongValue + " currentTime=" + jCurrentTimeMillis + " diffTime=" + jAbs);
    }

    public /* synthetic */ a(a$1 a_1) {
        this();
    }

    public static /* synthetic */ Context b(a aVar) {
        return aVar.a;
    }

    public static /* synthetic */ b a(a aVar) {
        return aVar.b;
    }

    public void a(Context context) {
        if (this.a == null || this.b == null) {
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            this.b = new b(applicationContext);
        }
    }

    public static final a a() {
        return a$b.a();
    }
}
