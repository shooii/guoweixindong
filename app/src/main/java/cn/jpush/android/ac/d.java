package cn.jpush.android.ac;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.d.d$a;
import cn.jpush.android.helper.Logger;
import java.util.LinkedList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public static int a;

    public static void a(Context context, String str, String str2, int i, byte b, int i2) {
        if (context == null) {
            Logger.ww("PluginPlatformsNotificationHelper", "context was null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.ww("PluginPlatformsNotificationHelper", "content was null");
            return;
        }
        Logger.v("PluginPlatformsNotificationHelper", "message content:" + str);
        cn.jpush.android.d.d dVarA = a(context, str, str2);
        Logger.v("PluginPlatformsNotificationHelper", "entity:" + dVarA);
        if (dVarA == null) {
            Logger.ww("PluginPlatformsNotificationHelper", "entity was null");
            return;
        }
        if (TextUtils.isEmpty(dVarA.d)) {
            Logger.ww("PluginPlatformsNotificationHelper", "message id was empty");
            return;
        }
        dVarA.ai = b;
        dVarA.e = i;
        if (i2 == 0) {
            c(context, dVarA, str2, i);
            LinkedList linkedList = new LinkedList();
            linkedList.add(dVarA.d);
            cn.jpush.android.x.d.a(context, linkedList, 1);
            return;
        }
        if (i2 == 1) {
            a(context, dVarA, str2, i);
        } else {
            if (i2 != 2) {
                return;
            }
            b(context, dVarA, str2, i);
        }
    }

    public static void b(Context context, String str, String str2, int i, byte b, int i2) {
        if (context == null) {
            Logger.ww("PluginPlatformsNotificationHelper", "customButton context was null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.ww("PluginPlatformsNotificationHelper", "customButton content was null");
            return;
        }
        Logger.v("PluginPlatformsNotificationHelper", "customButton content:" + str);
        d$a d_aA = d$a.a(str);
        Logger.v("PluginPlatformsNotificationHelper", "customButton:" + d_aA);
        if (d_aA == null) {
            Logger.ww("PluginPlatformsNotificationHelper", "customButton was null");
            return;
        }
        if (TextUtils.isEmpty(d_aA.a)) {
            Logger.ww("PluginPlatformsNotificationHelper", "customButton id was empty");
        } else {
            if (i2 != 3) {
                return;
            }
            a(context, d_aA);
            LinkedList linkedList = new LinkedList();
            linkedList.add(d_aA.a);
            cn.jpush.android.x.d.a(context, linkedList, 1);
        }
    }

    private static void c(Context context, cn.jpush.android.d.d dVar, String str, int i) {
        Logger.v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageClick");
        if (!dVar.Y) {
            cn.jpush.android.x.b.a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, (Intent) null);
        } else if (dVar.ai == 8) {
            a(context, dVar);
        }
    }

    private static void b(Context context, cn.jpush.android.d.d dVar, String str, int i) {
        Logger.v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageUnShow in foreground");
        dVar.e = i;
        cn.jpush.android.x.b.a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
        cn.jpush.android.helper.d.a(dVar.d, str, dVar.ai, 1060L, context);
    }

    private static void a(Context context, d$a d_a) {
        Logger.v("PluginPlatformsNotificationHelper", "Action - onCustomButtonClick");
        Intent intent = new Intent();
        intent.putExtra("custom_button", d_a.a().toString());
        cn.jpush.android.x.b.a(context, "cn.jpush.android.intent.NOTIFICATION_OPENED_CUSTOM_BUTTON", (cn.jpush.android.d.d) null, intent);
    }

    private static void a(Context context, cn.jpush.android.d.d dVar) {
        Intent intentB = 2 == dVar.ad ? cn.jpush.android.x.b.b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : cn.jpush.android.x.b.a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
        if (intentB != null) {
            intentB.addFlags(268435456);
            context.getApplicationContext().startActivity(intentB);
        }
    }

    private static void a(Context context, cn.jpush.android.d.d dVar, String str, int i) {
        Logger.v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageArrived");
        cn.jpush.android.x.b.a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
        cn.jpush.android.helper.d.a(dVar.d, str, dVar.ai, 1018L, context);
    }

    public static cn.jpush.android.d.d a(Context context, String str, String str2) {
        return cn.jpush.android.d.d.a(context, str, str2);
    }
}
