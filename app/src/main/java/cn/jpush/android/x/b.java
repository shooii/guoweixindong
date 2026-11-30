package cn.jpush.android.x;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.Notification$BigPictureStyle;
import android.app.Notification$BigTextStyle;
import android.app.Notification$Builder;
import android.app.Notification$InboxStyle;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.ad.o;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationCustomButton;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.api.PushNotificationBuilder;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.d.d$a;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.JNotifyActivity;
import cn.jpush.android.service.JPushMessageReceiver;
import cn.jpush.android.support.JPushSupport;
import cn.jpush.android.ui.PopWinActivity;
import cn.jpush.android.ui.PushActivity;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.File;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.UUID;
import java.util.zip.Adler32;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static Integer a;
    private static Boolean b;

    public static c a(Context context, String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb;
        c cVar = new c();
        try {
            if (!TextUtils.isEmpty(str3)) {
                if (cn.jpush.android.ad.b.c(str3)) {
                    try {
                        String strD = d(JPushConstants.mApplicationContext, str3, 307200);
                        if (!TextUtils.isEmpty(strD)) {
                            try {
                                Bitmap bitmapDecodeFile = cn.jpush.android.ad.d.a(strD) ? BitmapFactory.decodeFile(strD) : null;
                                if (bitmapDecodeFile != null) {
                                    Logger.d("NotificationHelper", "set small icon with path bitmap:" + bitmapDecodeFile);
                                    cVar.a(100);
                                    cVar.a(bitmapDecodeFile);
                                    return cVar;
                                }
                                Logger.d("NotificationHelper", "not set small icon by bitmap");
                                Icon iconA = g.a(strD);
                                if (iconA != null) {
                                    Logger.d("NotificationHelper", "set small icon success by path:" + strD);
                                    cVar.a(102);
                                    cVar.a(iconA);
                                    return cVar;
                                }
                            } catch (Throwable th) {
                                Logger.w("NotificationHelper", "resource not found with sdcard path", th);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sb = new StringBuilder();
                        sb.append(str3);
                        sb.append(" load small bitmap failed:");
                        Logger.w("NotificationHelper", sb.toString(), th);
                    }
                } else {
                    try {
                        int iC = g.c(context, str3);
                        if (iC != 0) {
                            cVar.a(101);
                            cVar.b(iC);
                            Logger.d("NotificationHelper", "set small icon success by resId:" + iC + ",resName:" + str3);
                            return cVar;
                        }
                        try {
                            Bitmap bitmapA = g.a(context, str3);
                            if (bitmapA != null) {
                                Logger.d("NotificationHelper", "set small icon with local resource bitmap:" + bitmapA);
                                cVar.a(100);
                                cVar.a(bitmapA);
                            } else {
                                Logger.d("NotificationHelper", "not set small icon by bitmap local");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            sb = new StringBuilder();
                            sb.append(str3);
                            sb.append(" load small Bitmap res id failed:");
                            Logger.w("NotificationHelper", sb.toString(), th);
                        }
                    } catch (Throwable th4) {
                        Logger.w("NotificationHelper", str3 + " load small res id failed:", th4);
                    }
                    Logger.d("NotificationHelper", "load small icon failed:" + th.getMessage());
                }
                return cVar;
            }
            Logger.d("NotificationHelper", "[buildSmallIcon] smallIcon is empty");
        } catch (Throwable th5) {
            Logger.d("NotificationHelper", "load small icon failed:" + th5.getMessage());
        }
        if (TextUtils.isEmpty(str2) || str2.equals(context.getPackageName())) {
            int iA = g.a(context);
            if (iA == 0) {
                cVar.a(972L);
                return cVar;
            }
            cVar.a(101);
            cVar.b(iA);
            Logger.d("NotificationHelper", "set small icon success by mine icon resId:" + iA);
            return cVar;
        }
        try {
            if (cn.jpush.android.ad.b.a(context, str2, str5)) {
                Bitmap bitmapC = c(context, str2);
                if (bitmapC == null) {
                    Logger.w("NotificationHelper", "not found targetApp small icon bitmap,will give up notify the msg");
                    cVar.a(972L);
                } else {
                    cVar.a(100);
                    cVar.a(bitmapC);
                    Logger.d("NotificationHelper", "set small icon success by targetAppBitmap");
                }
            } else {
                Logger.w("NotificationHelper", "targetApp ：" + str2 + " is not install,will give up notify the msg");
                cVar.a(993L);
            }
            return cVar;
        } catch (Throwable th6) {
            Logger.w("NotificationHelper", "set small icon by targetApp icon bitmap failed:" + th6.getMessage());
            cVar.a(972L);
            return cVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00fa A[PHI: r0 r11
  0x00fa: PHI (r0v14 android.app.Notification) = (r0v13 android.app.Notification), (r0v28 android.app.Notification) binds: [B:35:0x00df, B:39:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00fa: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v22 java.lang.String) binds: [B:35:0x00df, B:39:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0109 A[Catch: all -> 0x0113, TRY_ENTER, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010e A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0117 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:54:0x011c A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0136 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0147 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0153 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0182 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:67:0x018b A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0191 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0195 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:72:0x019e A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ab A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01c7 A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #0 {all -> 0x0113, blocks: (B:45:0x00fb, B:48:0x0109, B:50:0x010e, B:55:0x0120, B:57:0x0136, B:58:0x0138, B:60:0x0147, B:61:0x0149, B:63:0x0153, B:65:0x0187, B:67:0x018b, B:75:0x01c3, B:77:0x01c7, B:68:0x0191, B:70:0x0195, B:72:0x019e, B:74:0x01bc, B:73:0x01ab, B:64:0x0182, B:53:0x0117, B:54:0x011c), top: B:84:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0153, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x01ab, please report this as an issue */
    public static void b(Context context, cn.jpush.android.d.d dVar) {
        boolean z;
        Notification notification;
        boolean z2;
        int iA;
        Intent intentC;
        NotificationManager notificationManager;
        Logger.d("NotificationHelper", "showNotification start :" + dVar);
        JCoreHelper.triggerSceneCheck(context);
        try {
            if (TextUtils.isEmpty(dVar.y)) {
                a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                Logger.w("NotificationHelper", "notificationContent is empty");
                cn.jpush.android.helper.d.a(dVar.d, 1716L, context);
                return;
            }
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            NotificationMessage notificationMessageB = dVar.b();
            if (a(context, messageReceiverClass, dVar, notificationMessageB)) {
                return;
            }
            String developerArg0 = "";
            c cVarA = a(JPushConstants.mApplicationContext, dVar.K, dVar.R, !TextUtils.isEmpty(dVar.K) ? dVar.L : dVar.N, dVar.d, dVar.O);
            if (cVarA.e() != 0) {
                cn.jpush.android.helper.d.a(dVar.d, cVarA.e(), context);
                Logger.ww("NotificationHelper", "build small icon failed,will not notify this notification");
                return;
            }
            c cVar = new c();
            if (!TextUtils.isEmpty(dVar.M)) {
                cVar = a(JPushConstants.mApplicationContext, dVar.M, 307200);
                if (cVar.e() != 0) {
                    cVar = new c();
                }
            }
            try {
                notification = !TextUtils.isEmpty(messageReceiverClass) ? ((JPushMessageReceiver) Class.forName(messageReceiverClass).newInstance()).getNotification(context, notificationMessageB) : null;
            } catch (Throwable th) {
                Logger.ww("NotificationHelper", "get notification from JPushMessageReceiver failed:" + th.getMessage());
            }
            z = true;
            if (notification == null) {
                PushNotificationBuilder pushNotificationBuilderA = a(context, notificationMessageB);
                if (pushNotificationBuilderA != null) {
                    notification = pushNotificationBuilderA.buildNotification(context, notificationMessageB);
                    developerArg0 = pushNotificationBuilderA.getDeveloperArg0();
                }
                if (notification == null) {
                    try {
                        notification = a(context, dVar, cVarA, cVar);
                        z2 = true;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    z2 = false;
                }
                iA = a(dVar);
                dVar.e = iA;
                dVar.at = developerArg0;
                if (dVar.Y) {
                    intentC = c(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                } else if (2 == dVar.ad) {
                    intentC = b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                } else {
                    intentC = a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                }
                notification.contentIntent = e(context, intentC);
                notification.deleteIntent = e(context, c(context, "cn.jpush.android.intent.NOTIFICATION_DISMISS", dVar));
                if (dVar.m == 1) {
                    dVar.t = 1;
                }
                notification.flags = a(dVar.t) | 1;
                if (c(context)) {
                    notification.defaults = 0;
                }
                notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    Logger.dd("NotificationHelper", "notify: id=" + iA + " messageId=" + dVar.d + " overmessageid=" + dVar.h);
                    a(context, dVar.aj, notification);
                    notificationManager.notify(iA, notification);
                    a(context, iA);
                } else {
                    Logger.w("NotificationHelper", "NotificationManager is null");
                }
                if (dVar.m == 1) {
                    Logger.d("NotificationHelper", "local notification not offer to notification queue");
                } else {
                    if (dVar.ai == 0) {
                        b(context, iA);
                        if (d(context) == 0) {
                            Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
                            cn.jpush.android.helper.d.a(dVar.d, 1036L, context);
                        }
                    } else {
                        Logger.d("NotificationHelper", "Third notification:" + ((int) dVar.ai));
                    }
                    cn.jpush.android.helper.d.a(dVar.d, 1018L, context);
                }
                if (dVar.ai == 0) {
                    a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                    return;
                }
                return;
            }
            z2 = false;
            try {
                iA = a(dVar);
                dVar.e = iA;
                dVar.at = developerArg0;
                if (dVar.Y) {
                    intentC = c(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                } else if (2 == dVar.ad) {
                    intentC = b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                } else {
                    intentC = a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
                }
                notification.contentIntent = e(context, intentC);
                notification.deleteIntent = e(context, c(context, "cn.jpush.android.intent.NOTIFICATION_DISMISS", dVar));
                if (dVar.m == 1) {
                    dVar.t = 1;
                }
                notification.flags = a(dVar.t) | 1;
                if (c(context)) {
                    notification.defaults = 0;
                }
                notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    Logger.dd("NotificationHelper", "notify: id=" + iA + " messageId=" + dVar.d + " overmessageid=" + dVar.h);
                    a(context, dVar.aj, notification);
                    notificationManager.notify(iA, notification);
                    a(context, iA);
                } else {
                    Logger.w("NotificationHelper", "NotificationManager is null");
                }
                if (dVar.m == 1) {
                    Logger.d("NotificationHelper", "local notification not offer to notification queue");
                } else {
                    if (dVar.ai == 0) {
                        b(context, iA);
                        if (d(context) == 0) {
                            Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
                            cn.jpush.android.helper.d.a(dVar.d, 1036L, context);
                        }
                    } else {
                        Logger.d("NotificationHelper", "Third notification:" + ((int) dVar.ai));
                    }
                    cn.jpush.android.helper.d.a(dVar.d, 1018L, context);
                }
                if (dVar.ai == 0) {
                    a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                z = z2;
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
        cn.jpush.android.helper.d.a(dVar.d, 1080L, context);
        if (!z) {
            a(context, 1000, 0, th.getMessage());
        }
        Logger.e("NotificationHelper", "showNotification failed:" + th.getMessage());
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
    
        if (r9 <= r4) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Context context) {
        String strH = cn.jpush.android.cache.a.h(context);
        if (TextUtils.isEmpty(strH)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strH);
            int iOptInt = jSONObject.optInt("startHour", -1);
            int iOptInt2 = jSONObject.optInt("startMins", -1);
            int iOptInt3 = jSONObject.optInt("endHour", -1);
            int iOptInt4 = jSONObject.optInt("endtMins", -1);
            if (iOptInt >= 0 && iOptInt2 >= 0 && iOptInt3 >= 0 && iOptInt4 >= 0 && iOptInt2 <= 59 && iOptInt4 <= 59 && iOptInt3 <= 23 && iOptInt <= 23) {
                Calendar calendar = Calendar.getInstance();
                int i = calendar.get(11);
                int i2 = calendar.get(12);
                Logger.v("NotificationHelper", "nowHour:" + i + ", nowMin:" + i2 + ", startHour:" + iOptInt + ", startMin:" + iOptInt2 + ", endHour:" + iOptInt3 + ", endMin:" + iOptInt4);
                if (iOptInt < iOptInt3) {
                    if ((i <= iOptInt || i >= iOptInt3) && ((i != iOptInt || i2 < iOptInt2) && (i != iOptInt3 || i2 > iOptInt4))) {
                        return false;
                    }
                } else if (iOptInt == iOptInt3) {
                    if (iOptInt2 >= iOptInt4) {
                        if (i == iOptInt && i2 > iOptInt4 && i2 < iOptInt2) {
                            return false;
                        }
                    } else if (i != iOptInt || i2 < iOptInt2 || i2 > iOptInt4) {
                        return false;
                    }
                } else if (iOptInt > iOptInt3) {
                    if (i > iOptInt) {
                        if (i > 23) {
                        }
                    }
                    if (i >= 0) {
                        if (i >= iOptInt3) {
                        }
                    }
                    if (i == iOptInt) {
                        if (i2 < iOptInt2) {
                        }
                    }
                    if (i == iOptInt3) {
                    }
                }
                Logger.ii("NotificationHelper", "Current time is in the range of silence time - " + iOptInt + ":" + iOptInt2 + " ~ " + iOptInt3 + ":" + iOptInt4);
                return true;
            }
        } catch (JSONException unused) {
        }
        return false;
    }

    private static boolean d(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
            if (notificationChannel != null && notificationChannel.getImportance() != 0) {
                Logger.dd("NotificationHelper", str + " channel is opened,will use it");
                return true;
            }
            Logger.ww("NotificationHelper", str + " channel maybe closed,please check it");
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean e(Context context) {
        try {
            if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
                Logger.ww("NotificationHelper", "sdk is banned, call failed");
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void f(Context context, cn.jpush.android.d.d dVar) {
        Context context2;
        boolean z;
        String str = dVar.d;
        String str2 = dVar.Z;
        String str3 = "";
        if (TextUtils.isEmpty(str2)) {
            context2 = context;
            Logger.w("NotificationHelper", "Show url is Empty! Give up to download!");
            z = false;
        } else {
            context2 = context;
            String strA = cn.jpush.android.w.b.a(context2, str2, "rich", 5, 5000L);
            boolean zIsEmpty = TextUtils.isEmpty(strA);
            str3 = zIsEmpty ? "" : strA;
            z = !zIsEmpty;
        }
        String strC = cn.jpush.android.ad.d.c(context2, str);
        if (!z) {
            Logger.w("NotificationHelper", "NOTE: failed to download html page. Give up this.");
            cn.jpush.android.helper.d.a(str, 1014L, context2);
            cn.jpush.android.helper.d.a(str, 1021L, (String) null, context2);
            return;
        }
        String str4 = strC + str + ".html";
        String strSubstring = str2.substring(0, str2.lastIndexOf("/") + 1);
        if (dVar.af.isEmpty()) {
            dVar.ab = dVar.Z;
            b(context2, dVar);
            return;
        }
        if (!h.a(dVar.af, context2, strSubstring, str, true)) {
            Logger.d("NotificationHelper", "Loads rich push resources failed, webView will open url!");
            cn.jpush.android.helper.d.a(str, 1014L, context2);
            b(context2, dVar);
            return;
        }
        Logger.d("NotificationHelper", "Loads rich push resources succeed, webView will open cache!");
        if (!cn.jpush.android.ad.d.b(str4, str3.replaceAll("img src=\"".concat(strSubstring), "img src=\"" + strC))) {
            cn.jpush.android.helper.d.a(str, 1014L, context2);
            return;
        }
        dVar.ab = "file://".concat(str4);
        cn.jpush.android.helper.d.a(str, 995L, context2);
        b(context2, dVar);
    }

    private static void g(Context context, cn.jpush.android.d.d dVar) {
        String str;
        String str2 = dVar.B;
        dVar.B = "";
        if (dVar.z != 3 || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.startsWith(JPushConstants.HTTP_PRE) || str2.startsWith(JPushConstants.HTTPS_PRE)) {
            String strA = a(context, str2, dVar.d);
            if (!TextUtils.isEmpty(strA)) {
                dVar.B = strA;
                return;
            }
            str = "Get network picture failed, show basic notification only.";
        } else {
            String strE = cn.jpush.android.ad.d.e(context, str2);
            if (!TextUtils.isEmpty(strE)) {
                dVar.B = strE;
                return;
            }
            str = "Get developer picture failed, show basic notification only.";
        }
        Logger.ww("NotificationHelper", str);
    }

    private static boolean h(Context context, int i) {
        try {
            Intent intent = new Intent();
            intent.setAction("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent.putExtra("packageName", context.getPackageName());
            intent.putExtra("className", h(context));
            intent.putExtra("notificationNum", i);
            intent.addFlags(16777216);
            context.sendBroadcast(intent);
            return true;
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " setVivoBadge wrong error:" + th);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #3 {all -> 0x0046, blocks: (B:3:0x0006, B:10:0x0042, B:23:0x0061, B:33:0x0086, B:34:0x0089), top: B:40:0x0006 }] */
    private static boolean i(Context context, int i) {
        Throwable th;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Exception e;
        String str;
        try {
            Uri uri = Uri.parse("content://com.vivo.abe.provider.launcher.notification.num");
            Bundle bundle = new Bundle();
            String packageName = context.getPackageName();
            String strH = h(context);
            bundle.putString("package", packageName);
            bundle.putString("class", strH);
            bundle.putInt("badgenumber", i);
            try {
                contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        try {
                            int i2 = contentProviderClientAcquireUnstableContentProviderClient.call("change_badge", null, bundle).getInt("result");
                            if (i2 == 0) {
                                contentProviderClientAcquireUnstableContentProviderClient.close();
                                return true;
                            }
                            str = "[setViVoBadgeVOS] result: " + i2;
                        } catch (Exception e2) {
                            e = e2;
                            Logger.e("NotificationHelper", "[setViVoBadgeVOS] Exception calling VIVO badge interface: " + e.getMessage(), e);
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            }
                            Logger.w("NotificationHelper", "[setViVoBadgeVOS] VIVO badge setting failed, returning false");
                            return false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                        throw th;
                    }
                } else {
                    str = "[setViVoBadgeVOS] Failed to get ContentProviderClient, VIVO badge interface not supported";
                }
                Logger.w("NotificationHelper", str);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
            } catch (Exception e3) {
                e = e3;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            } catch (Throwable th3) {
                th = th3;
                contentProviderClientAcquireUnstableContentProviderClient = null;
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            Logger.e("NotificationHelper", "[setViVoBadgeVOS] Failed to set VIVO badge: " + th4.getMessage(), th4);
        }
        Logger.w("NotificationHelper", "[setViVoBadgeVOS] VIVO badge setting failed, returning false");
        return false;
    }

    private static boolean j(Context context, int i) {
        try {
            Logger.d("NotificationHelper", "【setEMUIBadge】number：" + i);
            Bundle bundle = new Bundle();
            bundle.putString("package", context.getPackageName());
            bundle.putString("class", h(context));
            bundle.putInt("badgenumber", i);
            context.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
            return true;
        } catch (Exception e) {
            Logger.e("NotificationHelper", "e: " + e);
            return false;
        }
    }

    public static /* synthetic */ void e(Context context, cn.jpush.android.d.d dVar) {
        f(context, dVar);
    }

    private static PendingIntent e(Context context, Intent intent) {
        ActivityOptions activityOptionsA = a();
        return PendingIntent.getActivity(context, o.a(), intent, 1140850688, activityOptionsA == null ? null : activityOptionsA.toBundle());
    }

    private static boolean e(Context context, int i) {
        try {
            Object objInvoke = Class.forName("com.skyui.push.sdk.SkyPushAgent").getMethod("getPushService", null).invoke(null, null);
            objInvoke.getClass().getMethod("setAppBadgeCount", Context.class, Integer.TYPE, String.class).invoke(objInvoke, context, Integer.valueOf(i), null);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String h(Context context) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null && launchIntentForPackage.getComponent() != null) {
                return launchIntentForPackage.getComponent().getClassName();
            }
        } catch (Throwable unused) {
        }
        return g(context);
    }

    private static String g(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setPackage(context.getPackageName());
            intent.addCategory("android.intent.category.LAUNCHER");
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, DataUtil.SIZE_64K);
            if (resolveInfoResolveActivity == null) {
                resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            }
            if (resolveInfoResolveActivity != null) {
                return resolveInfoResolveActivity.activityInfo.name;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static boolean g(Context context, int i) {
        boolean zH;
        boolean zI;
        try {
            Logger.d("NotificationHelper", "setViVoBadge curNum:" + i);
            try {
                zH = h(context, i);
            } catch (Throwable unused) {
                zH = false;
            }
            try {
                zI = i(context, i);
            } catch (Throwable unused2) {
                zI = false;
            }
            return zI || zH;
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " setVivoBadge wrong error:" + th);
            return false;
        }
    }

    public static NotificationMessage d(Context context, Intent intent) {
        cn.jpush.android.d.d dVarB = b(context, intent);
        NotificationMessage notificationMessage = new NotificationMessage();
        if (dVarB != null) {
            notificationMessage = dVarB.b();
        }
        if (TextUtils.isEmpty(notificationMessage.appkey)) {
            notificationMessage.appkey = JCoreHelper.getAppKey(context);
        }
        return notificationMessage;
    }

    private static String d(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith(JPushConstants.HTTP_PRE) && !str.startsWith(JPushConstants.HTTPS_PRE)) {
            return null;
        }
        String strC = c(context, str, i);
        if (!TextUtils.isEmpty(strC)) {
            return strC;
        }
        Logger.ww("NotificationHelper", "Get network picture failed.");
        return null;
    }

    public static void d(Context context, int i) {
        try {
            Logger.d("NotificationHelper", "action:cleanNotification - notificationId:" + i);
            ((NotificationManager) context.getSystemService("notification")).cancel(i);
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "cancelNotification failed:" + th.getMessage());
        }
    }

    public static /* synthetic */ void d(Context context, cn.jpush.android.d.d dVar) {
        g(context, dVar);
    }

    public static int d(Context context) {
        if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
            Logger.ww("NotificationHelper", "sdk is banned, call failed");
            return 0;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                return -1;
            }
            boolean zAreNotificationsEnabled = notificationManager.areNotificationsEnabled();
            Logger.d("NotificationHelper", "from NotificationManager enable=" + zAreNotificationsEnabled);
            return zAreNotificationsEnabled ? 1 : 0;
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "isNotificationEnabled e:" + th);
            return -1;
        }
    }

    public static boolean f(Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean f(Context context, int i) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = Uri.parse("content://com.hihonor.android.launcher.settings/badge/");
            if (TextUtils.isEmpty(contentResolver.getType(uri))) {
                uri = Uri.parse("content://com.huawei.android.launcher.settings/badge/");
                if (TextUtils.isEmpty(contentResolver.getType(uri))) {
                    Logger.e("NotificationHelper", " setHonorBadge fail, uri is null");
                    return false;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("package", context.getPackageName());
            bundle.putString("class", h(context));
            bundle.putInt("badgenumber", i);
            contentResolver.call(uri, "change_badge", (String) null, bundle);
            return true;
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " setHonorBadge wrong error:" + th);
            return false;
        }
    }

    public static synchronized Bitmap c(Context context, String str) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            Drawable applicationIcon = packageManager.getApplicationIcon(packageManager.getApplicationInfo(str, 0));
            if (applicationIcon != null) {
                if (!(applicationIcon instanceof AdaptiveIconDrawable)) {
                    return ((BitmapDrawable) applicationIcon).getBitmap();
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap$Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                applicationIcon.draw(canvas);
                Logger.d("NotificationHelper", "adaptive-icon to bitmap");
                return bitmapCreateBitmap;
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "getTargetAppBitmap failed:" + th.getMessage());
        }
        return null;
    }

    public static d$a c(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("custom_button");
        Logger.d("NotificationHelper", "parseCustomButtonFromIntent: " + stringExtra);
        return d$a.a(stringExtra);
    }

    public static String c(Context context, String str, int i) {
        if (!cn.jpush.android.ad.b.a(str, false)) {
            Logger.i("NotificationHelper", "The url is not a picture resources.");
            return "";
        }
        Logger.i("NotificationHelper", "The url is a picture resources.");
        String strD = cn.jpush.android.ad.b.d(str);
        if (TextUtils.isEmpty(strD)) {
            strD = UUID.randomUUID().toString();
        }
        String str2 = cn.jpush.android.ad.d.c(context, "noti_res") + (strD + cn.jpush.android.ad.b.b(str));
        Logger.i("NotificationHelper", "picture notification resource path: ".concat(str2));
        if (!new File(str2).exists()) {
            byte[] bArrA = cn.jpush.android.w.b.a(context, str, "notify_img", 2, i);
            return (bArrA == null || !cn.jpush.android.ad.d.a(str2, bArrA)) ? "" : str2;
        }
        Logger.d("NotificationHelper", "need not download again with same url:" + str);
        return str2;
    }

    public static void c(Context context, int i) {
        if (i <= 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int iA = f.a();
            if (iA != 0) {
                d(context, iA);
            }
        }
    }

    public static void c(Context context, cn.jpush.android.d.d dVar) {
        if (dVar != null) {
            d(context, a(dVar));
        }
    }

    private static Intent c(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, JNotifyActivity.class);
        intent.setFlags(8388608);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        return intent;
    }

    public static int a(cn.jpush.android.d.d dVar) {
        return a(TextUtils.isEmpty(dVar.h) ? dVar.d : dVar.h, 0);
    }

    public static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            Logger.d("NotificationHelper", "action:getNotificationID - empty messageId");
            return 0;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            Logger.w("NotificationHelper", "Ths msgId is not a integer");
            Adler32 adler32 = new Adler32();
            adler32.update(str.getBytes());
            int value = (int) adler32.getValue();
            return value < 0 ? Math.abs(value) : value;
        }
    }

    private static ActivityOptions a() {
        if (Build$VERSION.SDK_INT < 34) {
            return null;
        }
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            try {
                int i = ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_ALLOWED").getInt(null);
                ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_DENIED").getInt(null);
                ActivityOptions.class.getMethod("setPendingIntentCreatorBackgroundActivityStartMode", Integer.TYPE).invoke(activityOptionsMakeBasic, Integer.valueOf(i));
                return activityOptionsMakeBasic;
            } catch (Throwable unused) {
                return activityOptionsMakeBasic;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static Notification a(Notification$Builder notification$Builder) {
        try {
            return notification$Builder.build();
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "Build notification error:" + th.getMessage());
            return null;
        }
    }

    private static Notification a(Context context, cn.jpush.android.d.d dVar, c cVar, c cVar2) {
        OutOfMemoryError outOfMemoryError;
        StringBuilder sb;
        a$a a_a = new a$a(dVar.I, "", dVar.D, dVar.H, dVar.au, dVar.E);
        a.a(context, a_a);
        Notification$Builder notification$Builder = new Notification$Builder(context);
        notification$Builder.setContentTitle(dVar.v).setContentText(dVar.y).setTicker(dVar.y);
        if (!TextUtils.isEmpty(dVar.u)) {
            notification$Builder.setColor(Color.parseColor(dVar.u));
        }
        a(JPushConstants.mApplicationContext, notification$Builder, cVar, cVar2);
        notification$Builder.setShowWhen(true);
        a(context, notification$Builder, a_a);
        if (!d(context, a_a.a)) {
            cn.jpush.android.helper.d.a(dVar.d, 1037L, context);
        }
        if (dVar.z == 1 && !TextUtils.isEmpty(dVar.A)) {
            Notification$BigTextStyle notification$BigTextStyle = new Notification$BigTextStyle();
            notification$BigTextStyle.bigText(dVar.A);
            notification$Builder.setStyle(notification$BigTextStyle);
        }
        if (dVar.z == 2 && !TextUtils.isEmpty(dVar.C)) {
            Notification$InboxStyle notification$InboxStyle = new Notification$InboxStyle();
            try {
                TreeMap treeMap = new TreeMap();
                JSONObject jSONObject = new JSONObject(dVar.C);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    treeMap.put(next, jSONObject.optString(next));
                }
                Iterator it = treeMap.values().iterator();
                while (it.hasNext()) {
                    notification$InboxStyle.addLine((String) it.next());
                }
                notification$InboxStyle.setSummaryText(" + " + jSONObject.length() + " new messages");
            } catch (Throwable th) {
                Logger.ee("NotificationHelper", "Set inbox style error: " + th.getMessage());
            }
            notification$Builder.setStyle(notification$InboxStyle);
        }
        if (dVar.z == 3 && !TextUtils.isEmpty(dVar.B)) {
            Logger.i("NotificationHelper", "Set notification BPS with picture path:" + dVar.B);
            try {
                Notification$BigPictureStyle notification$BigPictureStyle = new Notification$BigPictureStyle();
                notification$BigPictureStyle.bigPicture(BitmapFactory.decodeFile(dVar.B));
                notification$Builder.setStyle(notification$BigPictureStyle);
            } catch (OutOfMemoryError e) {
                outOfMemoryError = e;
                sb = new StringBuilder("Create bitmap failed caused by OutOfMemoryError.error:");
                sb.append(outOfMemoryError);
                Logger.ww("NotificationHelper", sb.toString());
            } catch (Throwable th2) {
                outOfMemoryError = th2;
                sb = new StringBuilder("Create big picture style failed. error:");
                sb.append(outOfMemoryError);
                Logger.ww("NotificationHelper", sb.toString());
            }
        }
        if (!TextUtils.isEmpty(dVar.F)) {
            notification$Builder.setCategory(dVar.F);
        }
        a(context, dVar.bX, notification$Builder, dVar.d, dVar.ai);
        return a(notification$Builder);
    }

    public static Intent a(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PushActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        if (!cn.jpush.android.ad.b.j(context)) {
            intent.addFlags(32768);
        }
        return intent;
    }

    private static Intent a(Context context, String str, JSONObject jSONObject) {
        Intent intent = new Intent(str);
        intent.setClass(context, JNotifyActivity.class);
        intent.setFlags(8388608);
        if (jSONObject != null) {
            intent.putExtra("custom_button", jSONObject.toString());
            return intent;
        }
        Logger.ee("NotificationHelper", "CustomButton parse failed, customButton is null, action: " + str);
        return intent;
    }

    public static Uri a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (context.getResources().getIdentifier(str, "raw", context.getPackageName()) != 0) {
                Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
                StringBuilder sb = new StringBuilder("found sound uri=");
                sb.append(uri);
                Logger.d("NotificationHelper", sb.toString());
                return uri;
            }
            Logger.d("NotificationHelper", "not found sound=" + str);
            return null;
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "find sound e:" + th);
            return null;
        }
    }

    private static PushNotificationBuilder a(Context context, NotificationMessage notificationMessage) {
        try {
            int i = JPushSupport.b;
            return (PushNotificationBuilder) JPushSupport.class.getDeclaredMethod("getNotificationBuilder", Context.class, NotificationMessage.class).invoke(JPushSupport.class, context, notificationMessage);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static c a(Context context, String str, int i) {
        c cVar = new c();
        Object objB = b(context, str, i);
        if (objB == null) {
            cVar.a(973L);
            return cVar;
        }
        if (objB instanceof Icon) {
            cVar.a(102);
            cVar.a(objB);
            return cVar;
        }
        if (!(objB instanceof Bitmap)) {
            cVar.a(973L);
            return cVar;
        }
        cVar.a(100);
        cVar.a((Bitmap) objB);
        return cVar;
    }

    private static int a(int i) {
        if (i != 0) {
            if (i != 1) {
                return i != 2 ? 1 : 32;
            }
            return 16;
        }
        return 1;
    }

    private static String a(Context context, String str, String str2) {
        if (!cn.jpush.android.ad.b.a(str, false)) {
            Logger.i("NotificationHelper", "The url is not a picture resources.");
            return "";
        }
        Logger.i("NotificationHelper", "The url is a picture resources.");
        String str3 = cn.jpush.android.ad.d.c(context, str2) + (str2 + cn.jpush.android.ad.b.b(str));
        Logger.i("NotificationHelper", "Big picture notification resource path: ".concat(str3));
        byte[] bArrA = cn.jpush.android.w.b.a(context, str, "notify_img", 5, 5000L, 4);
        return (bArrA == null || !cn.jpush.android.ad.d.a(str3, bArrA)) ? "" : str3;
    }

    public static void a(Notification notification, Context context, String str, String str2, PendingIntent pendingIntent) {
        try {
            Class.forName("android.app.Notification").getDeclaredMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, str, str2, pendingIntent);
        } catch (Exception unused) {
        }
    }

    public static void a(Notification notification, a$a a_a) {
    }

    public static void a(Context context) {
        while (true) {
            int iA = f.a();
            if (iA == 0) {
                return;
            } else {
                d(context, iA);
            }
        }
    }

    public static void a(Context context, int i, int i2, String str) {
        a(context, i, i2, str, (Bundle) null);
    }

    public static void a(Context context, int i, int i2, String str, Bundle bundle) {
        try {
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            if (TextUtils.isEmpty(messageReceiverClass)) {
                return;
            }
            boolean zA = true;
            if (i == -1 || i == 1) {
                try {
                    zA = a((Class<?>) JPushMessageReceiver.class, Class.forName(messageReceiverClass), "onConnected", (Class<?>[]) new Class[]{Context.class, Boolean.TYPE});
                    Logger.d("NotificationHelper", "method isImplemented: " + zA);
                } catch (Throwable unused) {
                }
            }
            if (zA) {
                Intent intent = new Intent();
                intent.setClassName(context, messageReceiverClass);
                intent.setAction(cn.jpush.android.ad.b.e(context, "cmd_msg"));
                intent.putExtra("cmd", i);
                intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i2);
                intent.putExtra("message", str);
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                if (JPushConstants.getPushMessageReceiver(context) != null) {
                    cn.jpush.android.helper.b.a(JPushConstants.getPushMessageReceiver(context), context, intent);
                } else {
                    cn.jpush.android.helper.b.a(context, intent);
                }
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "sendCmdMsgToUser failed:" + th.getMessage());
        }
    }

    public static void a(Context context, int i, boolean z) {
        try {
            boolean z2 = true;
            if (d(context) != 1) {
                z2 = false;
            }
            Logger.d("NotificationHelper", "[checkNotificationSettings] new state:" + z2 + ",last state:" + b + ",soucre:" + i + ",isFocre:" + z);
            if (!z2) {
                Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
            }
            Boolean bool = b;
            if (bool != null && z2 == bool.booleanValue() && !z) {
                Logger.d("NotificationHelper", "[checkNotificationSettings] no change");
                return;
            }
            b = Boolean.valueOf(z2);
            JPushMessageReceiver pushMessageReceiver = JPushConstants.getPushMessageReceiver(context);
            if (pushMessageReceiver != null) {
                pushMessageReceiver.onNotificationSettingsCheck(context, b.booleanValue(), i);
            } else {
                try {
                    Intent intent = new Intent(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
                    intent.setAction("on_noti_settings_check");
                    intent.putExtra("isOn", b);
                    intent.putExtra("source", i);
                    cn.jpush.android.helper.b.a(context, intent);
                } catch (Throwable th) {
                    Logger.w("NotificationHelper", "checkNotificationSettings send to user e:" + th);
                }
            }
            cn.jpush.android.aa.a.a().a(context, "on_check");
        } catch (Throwable th2) {
            Logger.w("NotificationHelper", "checkNotificationSettings e:" + th2);
        }
    }

    public static void a(Context context, Notification$Builder notification$Builder, a$a a_a) {
        if (a_a != null) {
            try {
                if (a_a.i) {
                    Logger.d("NotificationHelper", "setChannelId =" + a_a.a);
                    d(context, a_a.a);
                    notification$Builder.setChannelId(a_a.a);
                }
                notification$Builder.setPriority(a_a.c);
                notification$Builder.setDefaults(a_a.f);
                notification$Builder.setSound(a_a.h);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context, cn.jpush.android.d.d dVar) {
        Logger.d("NotificationHelper", "[processMessage] pushEntity:" + dVar);
        if (dVar.ae == 0) {
            JCoreHelper.majorExecutor(context, JPushConstants.SDK_TYPE, new b$a(context, dVar));
            return;
        }
        Logger.d("NotificationHelper", "Unexpected: unknown show  mode - " + dVar.ae);
        cn.jpush.android.helper.d.a(dVar.d, 1713L, context);
    }

    public static void a(Context context, Integer num, Notification notification) {
        if (num == null) {
            return;
        }
        Key<Integer> keyBadgeCurNum = Key.BadgeCurNum();
        int iIntValue = ((Integer) Sp.get(context, keyBadgeCurNum)).intValue();
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        if (num.intValue() != 0) {
            if (num.intValue() + iIntValue < 0) {
                num = Integer.valueOf(-iIntValue);
            }
            iIntValue += num.intValue();
            Sp.set(context, keyBadgeCurNum.set(Integer.valueOf(iIntValue)));
        }
        Logger.d("NotificationHelper", "curNum：" + iIntValue + ",addNum:" + num);
        a(context, notification, num.intValue(), iIntValue);
    }

    public static void a(Context context, String str, cn.jpush.android.d.d dVar, Intent intent) {
        a(context, str, dVar, intent, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0109 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #0 {all -> 0x001f, blocks: (B:3:0x0006, B:5:0x0015, B:7:0x001b, B:10:0x0023, B:12:0x0028, B:14:0x002e, B:15:0x0031, B:16:0x004d, B:19:0x0055, B:21:0x005d, B:54:0x0103, B:56:0x0109, B:22:0x0067, B:24:0x006e, B:25:0x0072, B:27:0x007a, B:28:0x0080, B:30:0x0088, B:32:0x008e, B:33:0x00a3, B:34:0x00a9, B:36:0x00b1, B:37:0x00b5, B:39:0x00bb, B:40:0x00bf, B:42:0x00c7, B:43:0x00cb, B:45:0x00d3, B:46:0x00d7, B:48:0x00df, B:49:0x00e3, B:51:0x00eb, B:52:0x00ef, B:53:0x00f3), top: B:60:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static void a(Context context, String str, cn.jpush.android.d.d dVar, Intent intent, String str2) {
        Bundle extras;
        try {
            Intent intent2 = new Intent(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
            if (intent != null && (extras = intent.getExtras()) != null) {
                intent2.putExtras(extras);
            }
            intent2.setAction(str);
            if (dVar != null) {
                if (!TextUtils.isEmpty(str2)) {
                    dVar.a(str2);
                }
                intent2.putExtra("msg_data", dVar.c());
                Logger.d("NotificationHelper", "send broadcast pushEntry: " + dVar.c());
            }
            JPushMessageReceiver pushMessageReceiver = JPushConstants.getPushMessageReceiver(context);
            if (pushMessageReceiver != null) {
                if (str.equals(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY)) {
                    intent2.setAction(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                    pushMessageReceiver.onMultiActionClicked(context, intent2);
                } else {
                    NotificationMessage notificationMessage = new NotificationMessage();
                    if (dVar != null) {
                        notificationMessage = dVar.b();
                    }
                    if (TextUtils.isEmpty(notificationMessage.appkey)) {
                        notificationMessage.appkey = JCoreHelper.getAppKey(context);
                    }
                    if (str.equals("cn.jpush.android.intent.NOTIFICATION_OPENED_CUSTOM_BUTTON")) {
                        d$a d_aC = c(context, intent2);
                        if (d_aC != null) {
                            pushMessageReceiver.onNotifyButtonClick(context, new NotificationCustomButton(d_aC.a, d_aC.b, d_aC.c, d_aC.d, d_aC.e, d_aC.f));
                        } else {
                            Logger.e("NotificationHelper", "CustomButton is null");
                        }
                    } else if (str.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                        pushMessageReceiver.onNotifyMessageArrived(context, notificationMessage);
                    } else if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                        pushMessageReceiver.onNotifyMessageDismiss(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                        pushMessageReceiver.onNotifyMessageOpened(context, notificationMessage);
                    } else if (str.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                        pushMessageReceiver.onNotifyMessageUnShow(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_IN_APP_MSG_SHOW)) {
                        pushMessageReceiver.onInAppMessageShow(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_IN_APP_MSG_CLICK)) {
                        pushMessageReceiver.onInAppMessageClick(context, notificationMessage);
                    }
                }
                if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                    cn.jpush.android.k.a.b(context, dVar);
                }
            }
            Logger.d("NotificationHelper", "send intent: " + intent2);
            cn.jpush.android.helper.b.a(context, intent2);
            if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                cn.jpush.android.k.a.b(context, dVar);
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "sendToUserReceiver failed:" + th.getMessage());
        }
    }

    public static void a(Context context, JSONArray jSONArray, Notification$Builder notification$Builder, String str, byte b2) {
        String string;
        StringBuilder sb = new StringBuilder("addCustomButtons: customButtons = ");
        sb.append(jSONArray != null ? jSONArray.toString() : "null");
        Logger.d("NotificationHelper", sb.toString());
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            d$a d_aA = d$a.a(jSONObjectOptJSONObject);
            if (d_aA == null) {
                StringBuilder sb2 = new StringBuilder("CustomButton parse failed, fromJSON is null, customButton: ");
                sb2.append(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "null");
                string = sb2.toString();
            } else {
                if (TextUtils.isEmpty(d_aA.c)) {
                    string = "CustomButton name is Empty";
                } else {
                    d_aA.a = str;
                    d_aA.b = b2;
                    notification$Builder.addAction(g.a(context), d_aA.c, e(context, a(context, "cn.jpush.android.intent.NOTIFICATION_OPENED_CUSTOM_BUTTON", d_aA.a())));
                }
            }
            Logger.w("NotificationHelper", string);
        }
    }

    private static boolean a(Notification notification, int i) {
        try {
            Integer numValueOf = a;
            if (numValueOf == null) {
                try {
                    numValueOf = Integer.valueOf(cn.jpush.android.ad.b.e("ro.miui.ui.version.name"));
                    a = numValueOf;
                } catch (Throwable unused) {
                    numValueOf = 7;
                    a = numValueOf;
                }
            }
            if (notification == null) {
                return false;
            }
            if (numValueOf.intValue() >= 12) {
                notification.number = i;
                return false;
            }
            Object obj = notification.getClass().getDeclaredField("extraNotification").get(notification);
            obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i));
            return true;
        } catch (Exception unused2) {
        }
    }

    public static boolean a(Context context, int i) {
        StringBuilder sb;
        boolean z = false;
        try {
            StatusBarNotification[] activeNotifications = ((NotificationManager) context.getSystemService("notification")).getActiveNotifications();
            Logger.d("NotificationHelper", "active size:" + activeNotifications.length);
            int length = activeNotifications.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (activeNotifications[i2].getId() == i) {
                    z = true;
                    break;
                }
            }
            if (z) {
                sb = new StringBuilder();
                sb.append("show  notification success:");
                sb.append(i);
            } else {
                sb = new StringBuilder();
                sb.append("show  notification maybe failed:");
                sb.append(i);
            }
            Logger.dd("NotificationHelper", sb.toString());
            return z;
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "[checkNotficationShow] failed:" + th.getMessage());
            return z;
        }
    }

    private static boolean a(Context context, Notification$Builder notification$Builder, c cVar, c cVar2) {
        boolean z;
        int iA = cVar.a();
        if (iA == 102) {
            notification$Builder.setSmallIcon((Icon) cVar.b());
            z = true;
        } else {
            z = false;
        }
        if (!z && iA == 100) {
            notification$Builder.setSmallIcon(Icon.createWithBitmap(cVar.c()));
            z = true;
        }
        if (!z && iA == 101) {
            try {
                context.getResources().getDrawable(cVar.d());
                Logger.d("NotificationHelper", "set small icon by local resId:" + cVar.d());
                notification$Builder.setSmallIcon(cVar.d());
                z = true;
            } catch (Throwable unused) {
                Logger.w("NotificationHelper", "resource not found with local app");
            }
        }
        if (!z) {
            return false;
        }
        int iA2 = cVar2.a();
        if (iA2 == 102) {
            notification$Builder.setLargeIcon((Icon) cVar2.b());
        } else if (iA2 == 100) {
            notification$Builder.setLargeIcon(cVar2.c());
        } else {
            Logger.d("NotificationHelper", "not set large icon");
        }
        return true;
    }

    public static boolean a(Context context, Notification notification, int i, int i2) {
        String str = Build.MANUFACTURER;
        if (str.equalsIgnoreCase("xiaomi")) {
            return a(notification, i);
        }
        if (b()) {
            if (i2 == 0 || i != 0) {
                return j(context, i2);
            }
            return false;
        }
        if (cn.jpush.android.ad.b.b()) {
            if (i2 == 0 || i != 0) {
                return g(context, i2);
            }
            return false;
        }
        if (str.equalsIgnoreCase("HONOR")) {
            if (i2 == 0 || i != 0) {
                return f(context, i2);
            }
            return false;
        }
        if (!str.equalsIgnoreCase("NIO")) {
            Logger.d("NotificationHelper", "not support");
            return false;
        }
        if (i2 == 0 || i != 0) {
            return e(context, i2);
        }
        return false;
    }

    public static boolean a(Context context, Intent intent) {
        String strOptString;
        String str = "";
        try {
            String stringExtra = intent.getStringExtra("msg_data");
            if (TextUtils.isEmpty(stringExtra)) {
                return true;
            }
            Logger.d("NotificationHelper", "handleOriginalMessage string=" + stringExtra);
            JSONObject jSONObject = new JSONObject(stringExtra);
            Logger.d("NotificationHelper", "handleOriginalMessage json=" + jSONObject);
            strOptString = jSONObject.optString("messageId");
            try {
                Logger.d("NotificationHelper", "handleOriginalMessage msgID=" + strOptString);
                String strOptString2 = jSONObject.optString("originalMessage");
                Logger.d("NotificationHelper", "handleOriginalMessage originalMessage=" + strOptString2);
                JSONObject jSONObject2 = new JSONObject(strOptString2);
                Logger.d("NotificationHelper", "handleOriginalMessage jsonObject=" + jSONObject2);
                if (1 == jSONObject2.optInt("notificaion_type")) {
                    Logger.d("NotificationHelper", "handleOriginalMessage local notification return true");
                    return true;
                }
                String strOptString3 = jSONObject2.optString("n_ssl");
                Logger.d("NotificationHelper", "handleOriginalMessage server ssl=" + strOptString3);
                String strA = n.a(JCoreHelper.getUid(context) + strOptString);
                if (!TextUtils.isEmpty(strA)) {
                    strA = strA.toLowerCase().replace(":", "");
                }
                Logger.d("NotificationHelper", "handleOriginalMessage local ssl=" + strA);
                if (TextUtils.equals(strA, strOptString3)) {
                    Logger.d("NotificationHelper", "handleOriginalMessage check success");
                    return true;
                }
                Logger.d("NotificationHelper", "handleOriginalMessage check fail drop it");
                cn.jpush.android.helper.d.a(strOptString, 1107L, context);
                return false;
            } catch (Throwable unused) {
                str = strOptString;
                strOptString = str;
            }
        } catch (Throwable unused2) {
        }
        strOptString = str;
        Logger.d("NotificationHelper", "handleOriginalMessage check fail drop it");
        cn.jpush.android.helper.d.a(strOptString, 1107L, context);
        return false;
    }

    public static boolean a(Context context, String str, cn.jpush.android.d.d dVar, NotificationMessage notificationMessage) {
        try {
            if (Class.forName(str).getMethod("onNotifyMessageUnShow", Context.class, NotificationMessage.class) == null) {
                Logger.dd("NotificationHelper", "not found onNotifyMessageUnShow method");
                return false;
            }
            if (!TextUtils.isEmpty(dVar.J)) {
                if (dVar.J.equals("0")) {
                    if (cn.jpush.android.ad.b.j(context)) {
                        Logger.dd("NotificationHelper", "displayForeground...");
                        a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                        cn.jpush.android.helper.d.a(dVar.d, 1060L, context);
                        return true;
                    }
                } else if (!((JPushMessageReceiver) Class.forName(str).newInstance()).isNeedShowNotification(context, notificationMessage, cn.jpush.android.ad.b.d(context))) {
                    Logger.dd("NotificationHelper", "need not show notication by user");
                    a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                    cn.jpush.android.helper.d.a(dVar.d, 1061L, context);
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "check display foreground failed:" + th.getMessage());
        }
    }

    public static boolean a(Class<?> cls, Class<?> cls2, String str, Class<?>... clsArr) {
        try {
            return !cls2.getDeclaredMethod(str, clsArr).getDeclaringClass().equals(cls.getDeclaredMethod(str, clsArr).getDeclaringClass());
        } catch (NoSuchMethodException unused) {
            return false;
        } catch (Throwable unused2) {
            return true;
        }
    }

    public static cn.jpush.android.d.d b(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("msg_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return cn.jpush.android.d.d.b(stringExtra);
    }

    public static Object b(Context context, String str) {
        return b(context, str, 307200);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:30:0x0083, B:33:0x008b), top: B:38:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Object b(Context context, String str, int i) {
        Bitmap bitmapDecodeFile;
        Icon iconB;
        if (TextUtils.isEmpty(str)) {
            Logger.d("NotificationHelper", "large icon is empty");
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                if (cn.jpush.android.ad.b.c(str)) {
                    String strD = d(JPushConstants.mApplicationContext, str, i);
                    if (TextUtils.isEmpty(strD) || !new File(strD).exists()) {
                        bitmapDecodeFile = null;
                    } else {
                        bitmapDecodeFile = BitmapFactory.decodeFile(strD);
                        try {
                            Logger.d("NotificationHelper", "set large icon with path bitmap:" + strD);
                        } catch (Throwable th) {
                            th = th;
                            Logger.d("NotificationHelper", "load large icon failed:" + th.getMessage());
                        }
                    }
                } else {
                    Bitmap bitmapA = g.a(context, str);
                    try {
                        Logger.d("NotificationHelper", "set large icon with res bitmap:" + str);
                        bitmapDecodeFile = bitmapA;
                    } catch (Throwable th2) {
                        bitmapDecodeFile = bitmapA;
                        th = th2;
                        Logger.d("NotificationHelper", "load large icon failed:" + th.getMessage());
                    }
                }
                if (bitmapDecodeFile != null) {
                    return bitmapDecodeFile;
                }
                try {
                    iconB = g.b(context, str);
                    if (iconB != null) {
                        return iconB;
                    }
                    Logger.d("NotificationHelper", "not set large icon");
                    return null;
                } catch (Throwable th3) {
                    Logger.w("NotificationHelper", "setLargeIcon failed:" + th3.getMessage());
                    return null;
                }
            }
            bitmapDecodeFile = null;
        } catch (Throwable th4) {
            th = th4;
            bitmapDecodeFile = null;
        }
        if (bitmapDecodeFile != null) {
            return bitmapDecodeFile;
        }
        iconB = g.b(context, str);
        if (iconB != null) {
            return iconB;
        }
        Logger.d("NotificationHelper", "not set large icon");
        return null;
    }

    public static void b(Context context, int i) {
        int iA;
        if (!f.b(i)) {
            f.a(i);
        }
        int i2 = cn.jpush.android.cache.a.i(context);
        Logger.d("NotificationHelper", "queueSize:" + f.b() + ", max num:" + i2);
        if (f.b() <= i2 || (iA = f.a()) == 0) {
            return;
        }
        d(context, iA);
    }

    public static Intent b(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PopWinActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        return intent;
    }

    private static boolean b() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
            if (!TextUtils.isEmpty(str)) {
                Logger.i("NotificationHelper", "get EMUI version is:" + str);
                return cn.jpush.android.ad.b.a(str.toLowerCase().replace("emotionui_", ""), "8.0") >= 0;
            }
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " getEmuiVersion wrong error:" + th);
        }
        return false;
    }

    public static boolean b(Context context) {
        try {
            if (!cn.jpush.android.cache.a.f(context)) {
                Logger.ii("NotificationHelper", "Notification was disabled by JPushInterface.setPushTime !");
                return false;
            }
            String strG = cn.jpush.android.cache.a.g(context);
            if (TextUtils.isEmpty(strG)) {
                Logger.i("NotificationHelper", "no time limited");
                return true;
            }
            Logger.i("NotificationHelper", "push time is ：" + strG);
            String[] strArrSplit = strG.split("_");
            String str = strArrSplit[0];
            String str2 = strArrSplit[1];
            char[] charArray = str.toCharArray();
            String[] strArrSplit2 = str2.split("\\^");
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(7);
            int i2 = calendar.get(11);
            for (char c : charArray) {
                if (i == Integer.valueOf(String.valueOf(c)).intValue() + 1) {
                    int iIntValue = Integer.valueOf(strArrSplit2[0]).intValue();
                    int iIntValue2 = Integer.valueOf(strArrSplit2[1]).intValue();
                    if (i2 >= iIntValue && i2 <= iIntValue2) {
                        return true;
                    }
                }
            }
            Logger.ii("NotificationHelper", "Current time is out of the push time - " + strG);
            return false;
        } catch (Exception unused) {
            return true;
        }
    }
}
