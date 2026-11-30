package cn.jpush.android.api;

import android.R$color;
import android.app.Notification;
import android.app.Notification$BigPictureStyle;
import android.app.Notification$BigTextStyle;
import android.app.Notification$Builder;
import android.app.Notification$InboxStyle;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import android.widget.RemoteViews;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.x.a;
import cn.jpush.android.x.b;
import cn.jpush.android.x.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DefaultPushNotificationBuilder implements PushNotificationBuilder {
    public static final int NOTI_STYLE_BIG_PICTURE = 3;
    public static final int NOTI_STYLE_BIG_TEXT = 1;
    public static final int NOTI_STYLE_INBOX = 2;
    private static final String TAG = "DefaultPushNotificationBuilder";
    protected Context context;
    protected NotificationMessage notificationMessage;

    public RemoteViews buildContentView(String str, String str2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0244 A[PHI: r0
  0x0244: PHI (r0v23 int) = (r0v21 int), (r0v22 int) binds: [B:111:0x0242, B:116:0x024f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // cn.jpush.android.api.PushNotificationBuilder
    public Notification buildNotification(Map<String, String> map) {
        String string;
        Context context = this.context;
        if (context == null) {
            Logger.w(TAG, "Can't find valid context when build notification.");
            return null;
        }
        try {
            string = context.getApplicationInfo().loadLabel(this.context.getPackageManager()).toString();
        } catch (Throwable unused) {
            string = null;
        }
        if (map.containsKey(JPushInterface.EXTRA_MSG_ID)) {
            map.get(JPushInterface.EXTRA_MSG_ID);
        }
        String str = map.containsKey(JPushInterface.EXTRA_ALERT) ? map.get(JPushInterface.EXTRA_ALERT) : "";
        if (TextUtils.isEmpty(str)) {
            Logger.ww(TAG, "No notification content to show. Give up.");
            return null;
        }
        if (map.containsKey(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON)) {
            map.get(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON);
        }
        String str2 = map.containsKey(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON) ? map.get(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON) : "";
        if (map.containsKey(JPushInterface.EXTRA_NOTIFICATION_TITLE)) {
            string = map.get(JPushInterface.EXTRA_NOTIFICATION_TITLE);
        }
        String str3 = map.containsKey(JPushInterface.EXTRA_BIG_TEXT) ? map.get(JPushInterface.EXTRA_BIG_TEXT) : "";
        String str4 = map.containsKey(JPushInterface.EXTRA_INBOX) ? map.get(JPushInterface.EXTRA_INBOX) : "";
        int i = map.containsKey(JPushInterface.EXTRA_NOTI_PRIORITY) ? Integer.parseInt(map.get(JPushInterface.EXTRA_NOTI_PRIORITY)) : 0;
        int i2 = map.containsKey(JPushInterface.EXTRA_NOTI_IMPORTANCE) ? Integer.parseInt(map.get(JPushInterface.EXTRA_NOTI_IMPORTANCE)) : -1;
        String str5 = map.containsKey(JPushInterface.EXTRA_NOTI_CATEGORY) ? map.get(JPushInterface.EXTRA_NOTI_CATEGORY) : "";
        String str6 = map.containsKey(JPushInterface.EXTRA_BIG_PIC_PATH) ? map.get(JPushInterface.EXTRA_BIG_PIC_PATH) : "";
        int i3 = map.containsKey(JPushInterface.EXTRA_ALERT_TYPE) ? Integer.parseInt(map.get(JPushInterface.EXTRA_ALERT_TYPE)) : -1;
        int i4 = (i3 < -1 || i3 > 7) ? -1 : i3;
        RemoteViews remoteViewsBuildContentView = buildContentView(str, string);
        Notification$Builder notification$Builder = new Notification$Builder(this.context);
        notification$Builder.setContentTitle(string).setContentText(str).setTicker(str);
        int iA = g.a(this.context);
        if (iA != 0) {
            Logger.dd(TAG, "setSmallIcon with resId:" + iA);
        } else {
            Logger.ww(TAG, "not found small icon in your app,will setSmallIcon with android.R.color.transparent ");
            iA = R$color.transparent;
        }
        notification$Builder.setSmallIcon(iA);
        Object objB = b.b(this.context, str2);
        if (objB instanceof Icon) {
            notification$Builder.setLargeIcon((Icon) objB);
        } else if (objB instanceof Bitmap) {
            notification$Builder.setLargeIcon((Bitmap) objB);
        }
        int i5 = 1;
        notification$Builder.setShowWhen(true);
        Context context2 = this.context;
        NotificationMessage notificationMessage = this.notificationMessage;
        a.a(context2, notification$Builder, notificationMessage != null ? notificationMessage.notificationChannelId : "", "", i, i4, (String) null, i2);
        int i6 = i;
        int i7 = i4;
        if (remoteViewsBuildContentView == null) {
            if (!TextUtils.isEmpty(str3)) {
                Notification$BigTextStyle notification$BigTextStyle = new Notification$BigTextStyle();
                notification$BigTextStyle.bigText(str3);
                notification$Builder.setStyle(notification$BigTextStyle);
            }
            if (!TextUtils.isEmpty(str4)) {
                Notification$InboxStyle notification$InboxStyle = new Notification$InboxStyle();
                try {
                    TreeMap treeMap = new TreeMap();
                    JSONObject jSONObject = new JSONObject(str4);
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
                    Logger.ee(TAG, "Set inbox style error: " + th.getMessage());
                }
                notification$Builder.setStyle(notification$InboxStyle);
            }
            if (!TextUtils.isEmpty(str6)) {
                Logger.i(TAG, "Set notification BPS with picture path:" + str6);
                try {
                    Notification$BigPictureStyle notification$BigPictureStyle = new Notification$BigPictureStyle();
                    notification$BigPictureStyle.bigPicture(BitmapFactory.decodeFile(str6));
                    notification$Builder.setStyle(notification$BigPictureStyle);
                } catch (Throwable unused2) {
                    Logger.ww(TAG, "Create big picture style failed.");
                }
            }
        }
        if (i6 != 0) {
            if (i6 == 1) {
                notification$Builder.setPriority(i5);
            } else {
                int i8 = 2;
                if (i6 == 2) {
                    notification$Builder.setPriority(i8);
                } else if (i6 == -1) {
                    notification$Builder.setPriority(-1);
                } else {
                    i8 = -2;
                    if (i6 == -2) {
                        notification$Builder.setPriority(i8);
                    } else {
                        i5 = 0;
                        notification$Builder.setPriority(i5);
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str5)) {
            notification$Builder.setCategory(str5);
        }
        if (remoteViewsBuildContentView != null) {
            notification$Builder.setContent(remoteViewsBuildContentView);
            if (this.context.getApplicationInfo().targetSdkVersion >= 31) {
                notification$Builder.setCustomBigContentView(remoteViewsBuildContentView);
            }
        } else {
            Logger.i(TAG, " Use default notification view! ");
        }
        notification$Builder.setDefaults(i7);
        return getNotification(notification$Builder);
    }

    @Override // cn.jpush.android.api.PushNotificationBuilder
    public String getDeveloperArg0() {
        return null;
    }

    public Notification getNotification(Notification$Builder notification$Builder) {
        try {
            Context context = this.context;
            NotificationMessage notificationMessage = this.notificationMessage;
            b.a(context, notificationMessage.customButtons, notification$Builder, notificationMessage.msgId, (byte) notificationMessage.platform);
            return notification$Builder.build();
        } catch (Throwable th) {
            Logger.ww(TAG, "Build notification error:", th);
            return null;
        }
    }

    public String toString() {
        return "";
    }

    public void resetNotificationParams(Notification notification) {
    }

    /* JADX WARN: Code duplicated, block: B:28:0x010f  */
    /* JADX WARN: Code duplicated, block: B:31:0x012a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0148  */
    /* JADX WARN: Code duplicated, block: B:37:0x0157  */
    /* JADX WARN: Code duplicated, block: B:40:0x0166  */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x010f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x012a, please report this as an issue */
    @Override // cn.jpush.android.api.PushNotificationBuilder
    public Notification buildNotification(Context context, NotificationMessage notificationMessage) {
        String str;
        String str2;
        this.context = context;
        this.notificationMessage = notificationMessage;
        HashMap map = new HashMap();
        if (notificationMessage != null) {
            Logger.d(TAG, "notificationContent:" + notificationMessage.notificationContent + "\nnotificationTitle" + notificationMessage.notificationTitle + "\nnotificationStyle:" + notificationMessage.notificationStyle + "\nnotificationPriority:" + notificationMessage.notificationPriority + "\nnotificationBigText:" + notificationMessage.notificationBigText + "\nnotificationBigPicPath:" + notificationMessage.notificationBigPicPath + "\nnotificationInbox:" + notificationMessage.notificationInbox + "\nnotificationCategory:" + notificationMessage.notificationCategory + "\nnotificationAlertType:" + notificationMessage.notificationAlertType + "\nnotificationSmallIcon:" + notificationMessage.notificationSmallIcon + "\nnotificationLargeIcon:" + notificationMessage.notificationLargeIcon + "\nextraJson:" + notificationMessage.notificationExtras);
            map.put(JPushInterface.EXTRA_MSG_ID, notificationMessage.msgId);
            map.put(JPushInterface.EXTRA_ALERT, notificationMessage.notificationContent);
            StringBuilder sb = new StringBuilder();
            sb.append(notificationMessage.notificationAlertType);
            sb.append("");
            map.put(JPushInterface.EXTRA_ALERT_TYPE, sb.toString());
            if (!TextUtils.isEmpty(notificationMessage.notificationTitle)) {
                map.put(JPushInterface.EXTRA_NOTIFICATION_TITLE, notificationMessage.notificationTitle);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationExtras)) {
                map.put(JPushInterface.EXTRA_EXTRA, notificationMessage.notificationExtras);
            }
            if (notificationMessage.notificationStyle == 1 && !TextUtils.isEmpty(notificationMessage.notificationBigText)) {
                str = JPushInterface.EXTRA_BIG_TEXT;
                str2 = notificationMessage.notificationBigText;
            } else if (notificationMessage.notificationStyle == 2 && !TextUtils.isEmpty(notificationMessage.notificationInbox)) {
                str = JPushInterface.EXTRA_INBOX;
                str2 = notificationMessage.notificationInbox;
            } else if (notificationMessage.notificationStyle != 3 || TextUtils.isEmpty(notificationMessage.notificationBigPicPath)) {
                if (notificationMessage.notificationPriority != 0) {
                    map.put(JPushInterface.EXTRA_NOTI_PRIORITY, notificationMessage.notificationPriority + "");
                }
                if (notificationMessage.notificationImportance != -1) {
                    map.put(JPushInterface.EXTRA_NOTI_IMPORTANCE, notificationMessage.notificationImportance + "");
                }
                if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
                    map.put(JPushInterface.EXTRA_NOTI_CATEGORY, notificationMessage.notificationCategory);
                }
                if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
                    map.put(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON, notificationMessage.notificationSmallIcon);
                }
                if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
                    map.put(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON, notificationMessage.notificationLargeIcon);
                }
            } else {
                str = JPushInterface.EXTRA_BIG_PIC_PATH;
                str2 = notificationMessage.notificationBigPicPath;
            }
            map.put(str, str2);
            if (notificationMessage.notificationPriority != 0) {
                map.put(JPushInterface.EXTRA_NOTI_PRIORITY, notificationMessage.notificationPriority + "");
            }
            if (notificationMessage.notificationImportance != -1) {
                map.put(JPushInterface.EXTRA_NOTI_IMPORTANCE, notificationMessage.notificationImportance + "");
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
                map.put(JPushInterface.EXTRA_NOTI_CATEGORY, notificationMessage.notificationCategory);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
                map.put(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON, notificationMessage.notificationSmallIcon);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
                map.put(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON, notificationMessage.notificationLargeIcon);
            }
        }
        return buildNotification(map);
    }
}
