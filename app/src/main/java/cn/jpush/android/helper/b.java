package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.CmdMessage;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationCustomButton;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.d.d$a;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.InitProvider;
import cn.jpush.android.service.JPushMessageReceiver;
import com.amap.api.services.core.AMapException;
import defpackage.wt3;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static boolean a = false;
    private static Boolean c;
    private ThreadPoolExecutor b;

    private b() {
        b();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00da A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0103 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0140 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0150 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0165 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:9:0x0019, B:11:0x0056, B:14:0x0061, B:16:0x0069, B:17:0x0070, B:19:0x0075, B:21:0x007d, B:27:0x0093, B:33:0x00a9, B:35:0x00ad, B:36:0x00c3, B:38:0x00cb, B:39:0x00d2, B:41:0x00da, B:42:0x00e1, B:44:0x00e9, B:45:0x00f0, B:47:0x00f8, B:48:0x00ff, B:50:0x0103, B:54:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x0121, B:61:0x0125, B:63:0x012b, B:65:0x0140, B:67:0x0150, B:68:0x0154, B:70:0x015e, B:71:0x0165, B:72:0x016b, B:73:0x0174, B:22:0x0082, B:24:0x0087, B:26:0x008f, B:28:0x0097, B:30:0x009c, B:32:0x00a4), top: B:79:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x015e A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00ad, please report this as an issue */
    public static void a(Context context, NotificationMessage notificationMessage, String str) {
        String str2;
        String str3;
        int i;
        ArrayList<String> arrayList;
        StringBuilder sb;
        String strC;
        ArrayList<String> arrayList2;
        int size;
        int i2;
        String strA;
        String str4;
        if (context == null || notificationMessage == null || TextUtils.isEmpty(str)) {
            Logger.dd("JMessageReceiverHelper", "Send broad cast to app failed,the params are incorrect!");
            return;
        }
        Intent intent = new Intent(str);
        try {
            Logger.dd("JMessageReceiverHelper", "Send push received broadcast to developer defined receiver");
            Bundle bundle = new Bundle();
            bundle.putString(JPushInterface.EXTRA_MSG_ID, notificationMessage.msgId);
            bundle.putInt(JPushInterface.EXTRA_NOTIFICATION_ID, notificationMessage.notificationId);
            bundle.putString(JPushInterface.EXTRA_ALERT, notificationMessage.notificationContent);
            bundle.putString(JPushInterface.EXTRA_ALERT_TYPE, notificationMessage.notificationAlertType + "");
            if (!TextUtils.isEmpty(notificationMessage.notificationTitle)) {
                bundle.putString(JPushInterface.EXTRA_NOTIFICATION_TITLE, notificationMessage.notificationTitle);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationExtras)) {
                bundle.putString(JPushInterface.EXTRA_EXTRA, notificationMessage.notificationExtras);
            }
            if (notificationMessage.notificationStyle == 1 && !TextUtils.isEmpty(notificationMessage.notificationBigText)) {
                str2 = JPushInterface.EXTRA_BIG_TEXT;
                str3 = notificationMessage.notificationBigText;
            } else {
                if (notificationMessage.notificationStyle != 2 || TextUtils.isEmpty(notificationMessage.notificationInbox)) {
                    if (notificationMessage.notificationStyle == 3 && !TextUtils.isEmpty(notificationMessage.notificationBigPicPath)) {
                        str2 = JPushInterface.EXTRA_BIG_PIC_PATH;
                        str3 = notificationMessage.notificationBigPicPath;
                    }
                    if (notificationMessage.notificationPriority != 0) {
                        bundle.putString(JPushInterface.EXTRA_NOTI_PRIORITY, notificationMessage.notificationPriority + "");
                    }
                    if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
                        bundle.putString(JPushInterface.EXTRA_NOTI_CATEGORY, notificationMessage.notificationCategory);
                    }
                    if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
                        bundle.putString(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON, notificationMessage.notificationSmallIcon);
                    }
                    if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
                        bundle.putString(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON, notificationMessage.notificationLargeIcon);
                    }
                    if (!TextUtils.isEmpty(notificationMessage.developerArg0)) {
                        intent.putExtra(JPushInterface.EXTRA_NOTIFICATION_DEVELOPER_ARG0, notificationMessage.developerArg0);
                    }
                    if (notificationMessage.isRichPush) {
                        i = notificationMessage.richType;
                        if (i != 0 && i != 4 && (str4 = notificationMessage._webPagePath) != null && str4.startsWith("file://")) {
                            String strReplaceFirst = notificationMessage._webPagePath.replaceFirst("file://", "");
                            notificationMessage._webPagePath = strReplaceFirst;
                            intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_PATH, strReplaceFirst);
                        }
                        arrayList = notificationMessage.showResourceList;
                        if (arrayList != null && arrayList.size() > 0) {
                            sb = new StringBuilder();
                            strC = cn.jpush.android.ad.d.c(context, notificationMessage.msgId);
                            arrayList2 = notificationMessage.showResourceList;
                            size = arrayList2.size();
                            i2 = 0;
                            while (i2 < size) {
                                String str5 = arrayList2.get(i2);
                                i2++;
                                strA = str5;
                                if (strA.startsWith(JPushConstants.HTTP_PRE)) {
                                    strA = cn.jpush.android.ad.d.a(strA, false);
                                }
                                if (TextUtils.isEmpty(sb.toString())) {
                                    sb.append(",");
                                }
                                sb.append(strC);
                                sb.append(strA);
                            }
                            intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_RES, sb.toString());
                        }
                    }
                    intent.putExtras(bundle);
                    intent.addCategory(notificationMessage.appId);
                    intent.setPackage(context.getPackageName());
                    context.sendBroadcast(intent, notificationMessage.appId + ".permission.JPUSH_MESSAGE");
                }
                str2 = JPushInterface.EXTRA_INBOX;
                str3 = notificationMessage.notificationInbox;
            }
            bundle.putString(str2, str3);
            if (notificationMessage.notificationPriority != 0) {
                bundle.putString(JPushInterface.EXTRA_NOTI_PRIORITY, notificationMessage.notificationPriority + "");
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
                bundle.putString(JPushInterface.EXTRA_NOTI_CATEGORY, notificationMessage.notificationCategory);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
                bundle.putString(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON, notificationMessage.notificationSmallIcon);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
                bundle.putString(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON, notificationMessage.notificationLargeIcon);
            }
            if (!TextUtils.isEmpty(notificationMessage.developerArg0)) {
                intent.putExtra(JPushInterface.EXTRA_NOTIFICATION_DEVELOPER_ARG0, notificationMessage.developerArg0);
            }
            if (notificationMessage.isRichPush) {
                i = notificationMessage.richType;
                if (i != 0) {
                    String strReplaceFirst2 = notificationMessage._webPagePath.replaceFirst("file://", "");
                    notificationMessage._webPagePath = strReplaceFirst2;
                    intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_PATH, strReplaceFirst2);
                }
                arrayList = notificationMessage.showResourceList;
                if (arrayList != null) {
                    sb = new StringBuilder();
                    strC = cn.jpush.android.ad.d.c(context, notificationMessage.msgId);
                    arrayList2 = notificationMessage.showResourceList;
                    size = arrayList2.size();
                    i2 = 0;
                    while (i2 < size) {
                        String str6 = arrayList2.get(i2);
                        i2++;
                        strA = str6;
                        if (strA.startsWith(JPushConstants.HTTP_PRE)) {
                            strA = cn.jpush.android.ad.d.a(strA, false);
                        }
                        if (TextUtils.isEmpty(sb.toString())) {
                            sb.append(",");
                        }
                        sb.append(strC);
                        sb.append(strA);
                    }
                    intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_RES, sb.toString());
                }
            }
            intent.putExtras(bundle);
            intent.addCategory(notificationMessage.appId);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent, notificationMessage.appId + ".permission.JPUSH_MESSAGE");
        } catch (Throwable th) {
            Logger.ww("JMessageReceiverHelper", "sendNotificationReceivedBroadcast error:" + th.getMessage());
            cn.jpush.android.ad.b.a(context, intent, notificationMessage.appId + ".permission.JPUSH_MESSAGE");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0215 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x021f A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0227 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x022d A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0237 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x023f A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0245 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0255  */
    /* JADX WARN: Code duplicated, block: B:115:0x0256 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0263 A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[Catch: all -> 0x0012, PHI: r14
  0x0021: PHI (r14v3 cn.jpush.android.service.JPushMessageReceiver) = (r14v0 cn.jpush.android.service.JPushMessageReceiver), (r14v2 cn.jpush.android.service.JPushMessageReceiver) binds: [B:9:0x0016, B:11:0x001c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0042 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x007b A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0081 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008d A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00db A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0105 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010e A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0116 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011c A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0132 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0139 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0141 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x014a A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0152 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x015b A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0163 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016c A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0178 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0185 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0191 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0199 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7 A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c8 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d0 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e8 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f1 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01fc A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0207 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x020f A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:5:0x000e, B:10:0x0018, B:13:0x0021, B:16:0x003a, B:18:0x0042, B:25:0x005d, B:29:0x007b, B:31:0x0081, B:32:0x0086, B:34:0x008d, B:36:0x0094, B:37:0x0099, B:24:0x0055, B:38:0x00a0, B:40:0x00a8, B:41:0x00b5, B:43:0x00c1, B:44:0x00ca, B:46:0x00d6, B:47:0x00db, B:49:0x00e3, B:50:0x00ec, B:54:0x00fd, B:56:0x0105, B:57:0x010e, B:59:0x0116, B:61:0x011c, B:62:0x0132, B:63:0x0139, B:65:0x0141, B:66:0x014a, B:68:0x0152, B:69:0x015b, B:71:0x0163, B:72:0x016c, B:74:0x0178, B:76:0x0185, B:77:0x018c, B:78:0x0191, B:80:0x0199, B:81:0x01ab, B:84:0x01b7, B:88:0x01c3, B:89:0x01c8, B:91:0x01d0, B:92:0x01e8, B:94:0x01f1, B:96:0x01fc, B:97:0x0207, B:99:0x020f, B:101:0x0215, B:102:0x021f, B:104:0x0227, B:106:0x022d, B:107:0x0237, B:109:0x023f, B:111:0x0245, B:112:0x024e, B:116:0x0258, B:115:0x0256, B:117:0x0263), top: B:124:0x0018 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0021, please report this as an issue */
    public static void b(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        String str;
        JPushMessageReceiver jPushMessageReceiver2;
        String action;
        String str2;
        cn.jpush.android.d.d dVarB;
        cn.jpush.android.d.d dVarB2;
        cn.jpush.android.d.d dVarB3;
        cn.jpush.android.d.d dVarB4;
        String stringExtra;
        Intent intent2;
        d$a d_aC;
        int intExtra;
        JPushMessage jPushMessageA;
        if (intent == null) {
            str = "intent  was null";
        } else if (jPushMessageReceiver == null) {
            try {
                jPushMessageReceiver = JPushConstants.getPushMessageReceiver(context);
                if (jPushMessageReceiver == null) {
                    str = "jPushMessageReceiver  was null";
                } else {
                    jPushMessageReceiver2 = jPushMessageReceiver;
                    action = intent.getAction();
                    Logger.d("JMessageReceiverHelper", "do receiver action :" + action);
                    if (action == null) {
                        str = "Unexpected error, action is null";
                    } else {
                        if (action.equals("tag_alias_message")) {
                            if (action.equals("mobile_result")) {
                                jPushMessageReceiver2.onMobileNumberOperatorResult(context, e.a().a(context, intent));
                                return;
                            }
                            if (action.equals(cn.jpush.android.ad.b.e(context, "custom_msg"))) {
                                jPushMessageReceiver2.onMessage(context, cn.jpush.android.d.b.a(intent));
                                return;
                            }
                            if (action.equals(cn.jpush.android.ad.b.e(context, "cmd_msg"))) {
                                a(jPushMessageReceiver2, context, intent);
                                return;
                            }
                            if (action.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                                jPushMessageReceiver2.onNotifyMessageArrived(context, cn.jpush.android.x.b.d(context, intent));
                                return;
                            }
                            if (action.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                                try {
                                    jPushMessageReceiver2.onNotifyMessageUnShow(context, cn.jpush.android.x.b.d(context, intent));
                                    return;
                                } catch (Throwable unused) {
                                    return;
                                }
                            }
                            if (action.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                                jPushMessageReceiver2.onNotifyMessageOpened(context, cn.jpush.android.x.b.d(context, intent));
                                return;
                            }
                            if (action.equals("cn.jpush.android.intent.NOTIFICATION_OPENED_CUSTOM_BUTTON")) {
                                d_aC = cn.jpush.android.x.b.c(context, intent);
                                if (d_aC != null) {
                                    jPushMessageReceiver2.onNotifyButtonClick(context, new NotificationCustomButton(d_aC.a, d_aC.b, d_aC.c, d_aC.d, d_aC.e, d_aC.f));
                                    return;
                                } else {
                                    Logger.ee("JMessageReceiverHelper", "CustomButton is null");
                                    return;
                                }
                            }
                            if (action.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                                jPushMessageReceiver2.onNotifyMessageDismiss(context, cn.jpush.android.x.b.d(context, intent));
                                return;
                            }
                            if (action.equals(JPushInterface.ACTION_IN_APP_MSG_SHOW)) {
                                jPushMessageReceiver2.onInAppMessageShow(context, cn.jpush.android.x.b.d(context, intent));
                                return;
                            }
                            if (action.equals(JPushInterface.ACTION_IN_APP_MSG_CLICK)) {
                                jPushMessageReceiver2.onInAppMessageClick(context, cn.jpush.android.x.b.d(context, intent));
                                return;
                            }
                            if (JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY.equals(intent.getAction())) {
                                intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                                if (intent.getExtras() != null) {
                                    intent2.putExtras(intent.getExtras());
                                }
                                jPushMessageReceiver2.onMultiActionClicked(context, intent2);
                                return;
                            }
                            if ("on_noti_settings_check".equals(action)) {
                                jPushMessageReceiver2.onNotificationSettingsCheck(context, intent.getBooleanExtra("isOn", false), intent.getIntExtra("source", 0));
                                return;
                            }
                            str2 = "";
                            if ("cn.jpush.android.intent.GEO_RECEIVED".equals(action)) {
                                stringExtra = intent.getStringExtra("geo");
                                if (TextUtils.isEmpty(stringExtra)) {
                                    str2 = stringExtra;
                                }
                                jPushMessageReceiver2.onGeofenceReceived(context, str2);
                                return;
                            }
                            if ("cn.jpush.android.intent.GEO_REGION".equals(action)) {
                                jPushMessageReceiver2.onGeofenceRegion(context, intent.getStringExtra("geo"), intent.getDoubleExtra("geoLng", 200.0d), intent.getDoubleExtra("geoLat", 200.0d));
                                return;
                            }
                            if ("cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_ARRIVED".equals(action)) {
                                dVarB4 = cn.jpush.android.x.b.b(context, intent);
                                Logger.d("JMessageReceiverHelper", "notify inapp received by receiver");
                                if (dVarB4 != null) {
                                    cn.jpush.android.q.a.a().a(context, dVarB4, 1001);
                                    return;
                                }
                                return;
                            }
                            if ("check_can_show_message".equals(action)) {
                                dVarB3 = cn.jpush.android.x.b.b(context, intent);
                                if (dVarB3 != null) {
                                    cn.jpush.android.q.a.a().a(context, dVarB3, AMapException.CODE_AMAP_INVALID_USER_IP);
                                    return;
                                }
                                return;
                            }
                            if ("handle_message_failed".equals(action)) {
                                dVarB2 = cn.jpush.android.x.b.b(context, intent);
                                if (dVarB2 != null) {
                                    cn.jpush.android.q.a.a().a(context, dVarB2, AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
                                    return;
                                }
                                return;
                            }
                            if ("cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_CANCEL".equals(action)) {
                                Logger.d("JMessageReceiverHelper", "unsupport action type, action: ".concat(action));
                                return;
                            }
                            dVarB = cn.jpush.android.x.b.b(context, intent);
                            if (dVarB != null) {
                                cn.jpush.android.q.a.a().a(context, dVarB, 1004);
                            }
                            StringBuilder sb = new StringBuilder("notify inapp cancel cmd, cancel messageId: ");
                            if (dVarB == null) {
                                str2 = dVarB.d;
                            }
                            sb.append(str2);
                            Logger.dd("JMessageReceiverHelper", sb.toString());
                            return;
                        }
                        intExtra = intent.getIntExtra("message_type", -1);
                        if (1 != intExtra || 2 == intExtra || 3 == intExtra) {
                            jPushMessageA = cn.jpush.android.ab.d.a().a(context, intent);
                        } else {
                            jPushMessageA = null;
                        }
                        Logger.d("JMessageReceiverHelper", "messageType:" + intExtra + ",jPushMessage:" + jPushMessageA);
                        if (jPushMessageA == null) {
                            if (intExtra == 1) {
                                if (jPushMessageA.isTagCheckOperator()) {
                                    jPushMessageReceiver2.onCheckTagOperatorResult(context, jPushMessageA);
                                    return;
                                } else {
                                    jPushMessageReceiver2.onTagOperatorResult(context, jPushMessageA);
                                    return;
                                }
                            }
                            if (intExtra == 2) {
                                jPushMessageReceiver2.onAliasOperatorResult(context, jPushMessageA);
                                return;
                            } else if (intExtra == 3) {
                                jPushMessageReceiver2.onPropertyOperatorResult(context, jPushMessageA);
                                return;
                            } else {
                                Logger.w("JMessageReceiverHelper", "unsupport message type");
                                return;
                            }
                        }
                        str = "parse tagalias message failed";
                    }
                }
            } catch (Throwable th) {
                Logger.ww("JMessageReceiverHelper", "MessageReceiver run failed:" + th.getMessage());
                return;
            }
        } else {
            jPushMessageReceiver2 = jPushMessageReceiver;
            action = intent.getAction();
            Logger.d("JMessageReceiverHelper", "do receiver action :" + action);
            if (action == null) {
                str = "Unexpected error, action is null";
            } else {
                if (action.equals("tag_alias_message")) {
                    if (action.equals("mobile_result")) {
                        jPushMessageReceiver2.onMobileNumberOperatorResult(context, e.a().a(context, intent));
                        return;
                    }
                    if (action.equals(cn.jpush.android.ad.b.e(context, "custom_msg"))) {
                        jPushMessageReceiver2.onMessage(context, cn.jpush.android.d.b.a(intent));
                        return;
                    }
                    if (action.equals(cn.jpush.android.ad.b.e(context, "cmd_msg"))) {
                        a(jPushMessageReceiver2, context, intent);
                        return;
                    }
                    if (action.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                        jPushMessageReceiver2.onNotifyMessageArrived(context, cn.jpush.android.x.b.d(context, intent));
                        return;
                    }
                    if (action.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                        jPushMessageReceiver2.onNotifyMessageUnShow(context, cn.jpush.android.x.b.d(context, intent));
                        return;
                    }
                    if (action.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                        jPushMessageReceiver2.onNotifyMessageOpened(context, cn.jpush.android.x.b.d(context, intent));
                        return;
                    }
                    if (action.equals("cn.jpush.android.intent.NOTIFICATION_OPENED_CUSTOM_BUTTON")) {
                        d_aC = cn.jpush.android.x.b.c(context, intent);
                        if (d_aC != null) {
                            jPushMessageReceiver2.onNotifyButtonClick(context, new NotificationCustomButton(d_aC.a, d_aC.b, d_aC.c, d_aC.d, d_aC.e, d_aC.f));
                            return;
                        } else {
                            Logger.ee("JMessageReceiverHelper", "CustomButton is null");
                            return;
                        }
                    }
                    if (action.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                        jPushMessageReceiver2.onNotifyMessageDismiss(context, cn.jpush.android.x.b.d(context, intent));
                        return;
                    }
                    if (action.equals(JPushInterface.ACTION_IN_APP_MSG_SHOW)) {
                        jPushMessageReceiver2.onInAppMessageShow(context, cn.jpush.android.x.b.d(context, intent));
                        return;
                    }
                    if (action.equals(JPushInterface.ACTION_IN_APP_MSG_CLICK)) {
                        jPushMessageReceiver2.onInAppMessageClick(context, cn.jpush.android.x.b.d(context, intent));
                        return;
                    }
                    if (JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY.equals(intent.getAction())) {
                        intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                        if (intent.getExtras() != null) {
                            intent2.putExtras(intent.getExtras());
                        }
                        jPushMessageReceiver2.onMultiActionClicked(context, intent2);
                        return;
                    }
                    if ("on_noti_settings_check".equals(action)) {
                        jPushMessageReceiver2.onNotificationSettingsCheck(context, intent.getBooleanExtra("isOn", false), intent.getIntExtra("source", 0));
                        return;
                    }
                    str2 = "";
                    if ("cn.jpush.android.intent.GEO_RECEIVED".equals(action)) {
                        stringExtra = intent.getStringExtra("geo");
                        if (TextUtils.isEmpty(stringExtra)) {
                            str2 = stringExtra;
                        }
                        jPushMessageReceiver2.onGeofenceReceived(context, str2);
                        return;
                    }
                    if ("cn.jpush.android.intent.GEO_REGION".equals(action)) {
                        jPushMessageReceiver2.onGeofenceRegion(context, intent.getStringExtra("geo"), intent.getDoubleExtra("geoLng", 200.0d), intent.getDoubleExtra("geoLat", 200.0d));
                        return;
                    }
                    if ("cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_ARRIVED".equals(action)) {
                        dVarB4 = cn.jpush.android.x.b.b(context, intent);
                        Logger.d("JMessageReceiverHelper", "notify inapp received by receiver");
                        if (dVarB4 != null) {
                            cn.jpush.android.q.a.a().a(context, dVarB4, 1001);
                            return;
                        }
                        return;
                    }
                    if ("check_can_show_message".equals(action)) {
                        dVarB3 = cn.jpush.android.x.b.b(context, intent);
                        if (dVarB3 != null) {
                            cn.jpush.android.q.a.a().a(context, dVarB3, AMapException.CODE_AMAP_INVALID_USER_IP);
                            return;
                        }
                        return;
                    }
                    if ("handle_message_failed".equals(action)) {
                        dVarB2 = cn.jpush.android.x.b.b(context, intent);
                        if (dVarB2 != null) {
                            cn.jpush.android.q.a.a().a(context, dVarB2, AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
                            return;
                        }
                        return;
                    }
                    if ("cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_CANCEL".equals(action)) {
                        Logger.d("JMessageReceiverHelper", "unsupport action type, action: ".concat(action));
                        return;
                    }
                    dVarB = cn.jpush.android.x.b.b(context, intent);
                    if (dVarB != null) {
                        cn.jpush.android.q.a.a().a(context, dVarB, 1004);
                    }
                    StringBuilder sb2 = new StringBuilder("notify inapp cancel cmd, cancel messageId: ");
                    if (dVarB == null) {
                        str2 = dVarB.d;
                    }
                    sb2.append(str2);
                    Logger.dd("JMessageReceiverHelper", sb2.toString());
                    return;
                }
                intExtra = intent.getIntExtra("message_type", -1);
                if (1 != intExtra) {
                    jPushMessageA = cn.jpush.android.ab.d.a().a(context, intent);
                } else {
                    jPushMessageA = cn.jpush.android.ab.d.a().a(context, intent);
                }
                Logger.d("JMessageReceiverHelper", "messageType:" + intExtra + ",jPushMessage:" + jPushMessageA);
                if (jPushMessageA == null) {
                    if (intExtra == 1) {
                        if (jPushMessageA.isTagCheckOperator()) {
                            jPushMessageReceiver2.onCheckTagOperatorResult(context, jPushMessageA);
                            return;
                        } else {
                            jPushMessageReceiver2.onTagOperatorResult(context, jPushMessageA);
                            return;
                        }
                    }
                    if (intExtra == 2) {
                        jPushMessageReceiver2.onAliasOperatorResult(context, jPushMessageA);
                        return;
                    } else if (intExtra == 3) {
                        jPushMessageReceiver2.onPropertyOperatorResult(context, jPushMessageA);
                        return;
                    } else {
                        Logger.w("JMessageReceiverHelper", "unsupport message type");
                        return;
                    }
                }
                str = "parse tagalias message failed";
            }
        }
        Logger.w("JMessageReceiverHelper", str);
    }

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    public static void a(Context context, Intent intent) {
        StringBuilder sb;
        if (context == null) {
            return;
        }
        try {
            String packageName = context.getPackageName();
            if (JPushConstants.isForeGround == 0) {
                Logger.d("JMessageReceiverHelper", "foreground no need provider,use sendBroadcast");
                sb = new StringBuilder();
                sb.append(packageName);
                sb.append(".permission.JPUSH_MESSAGE");
            } else {
                if (a(context)) {
                    Logger.d("JMessageReceiverHelper", "send by provider intent=" + intent);
                    context.getContentResolver().call(Uri.parse("content://" + (packageName + ".jiguang.InitProvider") + "/"), "null", "null", cn.jpush.android.ad.b.a(intent));
                    return;
                }
                Logger.d("JMessageReceiverHelper", "no support provider ,use sendBroadcast");
                sb = new StringBuilder();
                sb.append(packageName);
                sb.append(".permission.JPUSH_MESSAGE");
            }
            context.sendBroadcast(intent, sb.toString());
        } catch (Throwable th) {
            Logger.d("JMessageReceiverHelper", "send Throwable: " + th);
        }
    }

    public static void a(Context context, CustomMessage customMessage) {
        if (context == null || customMessage == null) {
            Logger.dd("JMessageReceiverHelper", "Send custom message to app failed, param is invalid!");
            return;
        }
        Logger.dd("JMessageReceiverHelper", "not found user push message,use old action to user");
        Intent intent = new Intent(JPushInterface.ACTION_MESSAGE_RECEIVED);
        intent.putExtra(JPushInterface.EXTRA_APP_KEY, customMessage.senderId);
        intent.putExtra(JPushInterface.EXTRA_MESSAGE, customMessage.message);
        intent.putExtra(JPushInterface.EXTRA_CONTENT_TYPE, customMessage.contentType);
        intent.putExtra(JPushInterface.EXTRA_TITLE, customMessage.title);
        intent.putExtra(JPushInterface.EXTRA_EXTRA, customMessage.extra);
        intent.putExtra(JPushInterface.EXTRA_MSG_ID, customMessage.messageId);
        if (JPushConstants.SDK_VERSION_CODE >= 387) {
            intent.putExtra(JPushInterface.EXTRA_TYPE_PLATFORM, customMessage.platform);
        }
        intent.addCategory(customMessage.appId);
        intent.setPackage(context.getPackageName());
        Locale locale = Locale.ENGLISH;
        context.sendBroadcast(intent, String.format(locale, "%s.permission.JPUSH_MESSAGE", customMessage.appId));
        Logger.i("JMessageReceiverHelper", "Send broadcast to app: ".concat(String.format(locale, "%s.permission.JPUSH_MESSAGE", customMessage.appId)));
    }

    public static b a() {
        return b$b.a();
    }

    public void a(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        if (context == null) {
            return;
        }
        ThreadPoolExecutor threadPoolExecutor = this.b;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            b();
        }
        this.b.execute(new b$a(this, context.getApplicationContext(), jPushMessageReceiver, intent));
    }

    public static void a(JPushMessageReceiver jPushMessageReceiver, Context context, Intent intent) {
        try {
            int intExtra = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -2);
            int intExtra2 = intent.getIntExtra("cmd", -2);
            String stringExtra = intent.getStringExtra("message");
            Logger.d("JMessageReceiverHelper", "[callCmdMessage] code:" + intExtra + ",cmd:" + intExtra2 + ",message:" + stringExtra);
            Bundle extras = intent.getExtras();
            if (intExtra2 == -1) {
                a.a(context, false);
                jPushMessageReceiver.onConnected(context, false);
                return;
            }
            if (intExtra2 == 0) {
                if (intExtra == 0) {
                    a.b(context, stringExtra);
                    jPushMessageReceiver.onRegister(context, stringExtra);
                    return;
                } else {
                    a.b(context, "");
                    jPushMessageReceiver.onCommandResult(context, new CmdMessage(intExtra2, intExtra, stringExtra, extras));
                    return;
                }
            }
            if (intExtra2 == 1) {
                a.a(context, true);
                jPushMessageReceiver.onConnected(context, true);
                if (a) {
                    return;
                }
                a = true;
                Bundle bundle = new Bundle();
                bundle.putInt("cmd", 2008);
                bundle.putInt(JThirdPlatFormInterface.KEY_CODE, 0);
                bundle.putString("message", "success");
                jPushMessageReceiver.onCommandResult(context, new CmdMessage(2008, 0, stringExtra, bundle));
                return;
            }
            if (intExtra2 != 2001) {
                if (intExtra2 != 2009 && intExtra2 != 10000) {
                    switch (intExtra2) {
                        case 2003:
                        case wt3.ERROR_CODE_IO_BAD_HTTP_STATUS /* 2004 */:
                        case wt3.ERROR_CODE_IO_FILE_NOT_FOUND /* 2005 */:
                        case wt3.ERROR_CODE_IO_NO_PERMISSION /* 2006 */:
                        case wt3.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED /* 2007 */:
                            break;
                        default:
                            switch (intExtra2) {
                                case 100001:
                                case 100002:
                                case 100003:
                                case 100004:
                                case 100005:
                                    break;
                                default:
                                    Logger.dd("JMessageReceiverHelper", "unkown cmd:" + intExtra2);
                                    break;
                            }
                            return;
                    }
                }
                jPushMessageReceiver.onCommandResult(context, new CmdMessage(intExtra2, intExtra, stringExtra, extras));
            }
        } catch (Throwable th) {
            Logger.e("JMessageReceiverHelper", "callCmdMessage failed:" + th.getMessage());
        }
    }

    private static boolean a(Context context) {
        try {
            if (cn.jpush.android.m.a.e < 470) {
                Logger.d("JMessageReceiverHelper", "jcore < 470");
                return false;
            }
            Boolean bool = c;
            if (bool != null) {
                return bool.booleanValue();
            }
            String packageName = context.getPackageName();
            int i = InitProvider.a;
            ComponentInfo componentInfoA = cn.jpush.android.ad.b.a(context, packageName, (Class<?>) InitProvider.class);
            if (componentInfoA != null) {
                c = Boolean.valueOf(context.getPackageName().equals(componentInfoA.processName));
                Logger.d("JMessageReceiverHelper", "isSupportProvider info=" + c);
            } else {
                Logger.d("JMessageReceiverHelper", "ComponentInfo is null");
                c = Boolean.FALSE;
            }
            return c.booleanValue();
        } catch (Throwable th) {
            c = Boolean.FALSE;
            Logger.d("JMessageReceiverHelper", "throwable=" + th);
        }
    }

    public static void b(Context context, Intent intent) {
        try {
            Logger.i("JMessageReceiverHelper", "Click notification action with extra: " + intent.getExtras().getString(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA));
            Intent intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
            intent2.putExtras(intent.getExtras());
            intent2.addCategory(context.getPackageName());
            intent2.setPackage(context.getPackageName());
            context.sendBroadcast(intent2, context.getPackageName() + ".permission.JPUSH_MESSAGE");
        } catch (Throwable th) {
            Logger.ww("JMessageReceiverHelper", "Click notification sendBroadcast :" + th.getMessage());
        }
    }

    private void b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque());
        this.b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
