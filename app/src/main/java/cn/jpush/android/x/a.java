package cn.jpush.android.x;

import android.app.Notification;
import android.app.Notification$Builder;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[Catch: all -> 0x00be, TryCatch #6 {all -> 0x00be, blocks: (B:31:0x00a7, B:35:0x00ba, B:34:0x00ae), top: B:84:0x00a7, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f A[Catch: all -> 0x0113, TRY_ENTER, TryCatch #3 {all -> 0x0113, blocks: (B:57:0x010f, B:60:0x0115, B:63:0x011a), top: B:78:0x010d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0115 A[Catch: all -> 0x0113, TryCatch #3 {all -> 0x0113, blocks: (B:57:0x010f, B:60:0x0115, B:63:0x011a), top: B:78:0x010d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #3 {all -> 0x0113, blocks: (B:57:0x010f, B:60:0x0115, B:63:0x011a), top: B:78:0x010d, outer: #1 }] */
    private static boolean a(Context context, String str, CharSequence charSequence, int i, int i2, Uri uri, boolean z) {
        boolean z2;
        boolean z3;
        NotificationChannel notificationChannel;
        boolean z4;
        boolean z5;
        if (context.getApplicationInfo().targetSdkVersion < 26) {
            Logger.d("ChannelHelper", "sdkversion < 26, no need use notificationChannel!");
            return false;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                Logger.ee("ChannelHelper", "NotificationManager is null!");
                return false;
            }
            z2 = false;
            try {
                Logger.dd("ChannelHelper", "prepare NotificationChannel, channelId=" + str + "");
                try {
                    NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(str);
                    try {
                        try {
                            try {
                                try {
                                    if (notificationChannel2 != null) {
                                        notificationChannel2.setName(charSequence);
                                        if (z) {
                                            notificationChannel2.setImportance(i);
                                            z3 = true;
                                            try {
                                                Logger.dd("ChannelHelper", "prepare NotificationChannel, channelId: " + str + "set importance:" + i);
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } else {
                                            z3 = true;
                                        }
                                        notificationManager.createNotificationChannel(notificationChannel2);
                                        return z3;
                                    }
                                    z3 = true;
                                    notificationChannel = new NotificationChannel(str, charSequence, i);
                                    if (notificationManager.getNotificationChannelGroup("JIGUANG_CHANNEL_GROUP") != null) {
                                        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("JIGUANG_CHANNEL_GROUP", cn.jpush.android.ad.b.b(context)));
                                    }
                                    notificationChannel.setGroup("JIGUANG_CHANNEL_GROUP");
                                    if ((i2 & 4) != 0) {
                                        z4 = z3;
                                    } else {
                                        z4 = false;
                                    }
                                    notificationChannel.enableLights(z4);
                                    if ((i2 & 2) != 0) {
                                        z5 = z3;
                                    } else {
                                        z5 = false;
                                    }
                                    notificationChannel.enableVibration(z5);
                                    if (uri != null) {
                                        notificationChannel.setSound(uri, null);
                                    } else if ((i2 & 1) != 0) {
                                        notificationChannel.setSound(null, null);
                                    }
                                    notificationManager.createNotificationChannel(notificationChannel);
                                    return z3;
                                    notificationChannel.enableLights(z4);
                                } catch (Throwable th2) {
                                    Logger.ww("ChannelHelper", "enableLights fail:" + th2);
                                }
                                if (notificationManager.getNotificationChannelGroup("JIGUANG_CHANNEL_GROUP") != null) {
                                    notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("JIGUANG_CHANNEL_GROUP", cn.jpush.android.ad.b.b(context)));
                                }
                                notificationChannel.setGroup("JIGUANG_CHANNEL_GROUP");
                            } catch (Throwable th3) {
                                Logger.ww("ChannelHelper", "config channel group failed:" + th3.getMessage());
                            }
                            notificationChannel.enableVibration(z5);
                        } catch (Throwable th4) {
                            Logger.ww("ChannelHelper", "enableVibration fail:" + th4);
                        }
                        if (uri != null) {
                            notificationChannel.setSound(uri, null);
                        } else if ((i2 & 1) != 0) {
                            notificationChannel.setSound(null, null);
                        }
                    } catch (Throwable th5) {
                        Logger.ww("ChannelHelper", "setSound fail:" + th5);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    z3 = true;
                }
                Logger.w("ChannelHelper", "check channelID failed:" + th.getMessage());
                notificationChannel = new NotificationChannel(str, charSequence, i);
                if ((i2 & 4) != 0) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                if ((i2 & 2) != 0) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
                notificationManager.createNotificationChannel(notificationChannel);
                return z3;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            z2 = false;
        }
        Logger.ee("ChannelHelper", "new NotificationChannel fail:" + th);
        return z2;
    }

    private static NotificationChannel b(Context context, a$a a_a) {
        if (a_a == null) {
            return null;
        }
        try {
            String str = a_a.a;
            if (!TextUtils.isEmpty(str)) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
                if (notificationChannel != null) {
                    if (a_a.e) {
                        int iA = a(a_a.c);
                        notificationChannel.setImportance(iA);
                        Logger.dd("ChannelHelper", "channel has created: " + str + ",set importance:" + iA);
                    }
                    Logger.dd("ChannelHelper", "channel has created: " + str);
                    return notificationChannel;
                }
                Logger.dd("ChannelHelper", "not found channed id from user set,will use sdk default channel ID");
            }
        } catch (Throwable th) {
            Logger.e("ChannelHelper", "config channelID error,will use sdk default channel ID:" + th);
        }
        return null;
    }

    public static int b(int i) {
        if (i == 0 || i == 1) {
            return -2;
        }
        if (i != 2) {
            return (i == 4 || i == 5) ? 1 : 0;
        }
        return -1;
    }

    private static String a(Context context, int i) {
        String str;
        boolean zContains;
        String strConcat;
        if (i == -2) {
            str = "MIN";
        } else if (i != -1) {
            str = (i == 1 || i == 2) ? "HIGH" : "DEFAULT";
        } else {
            str = "LOW";
        }
        String string = "";
        try {
            String str2 = "jg_channel_name_p_" + str.toLowerCase();
            int identifier = context.getResources().getIdentifier(str2, "string", context.getPackageName());
            if (identifier != 0) {
                string = context.getResources().getString(identifier);
                strConcat = "found " + string + " from resource by name:" + str2;
            } else {
                strConcat = "not found string value from resource by name:".concat(str2);
            }
            Logger.dd("ChannelHelper", strConcat);
        } catch (Throwable th) {
            Logger.ww("ChannelHelper", "get resource channel ID failed:" + th.getMessage());
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            zContains = Locale.getDefault().getLanguage().contains("zh");
        } catch (Throwable th2) {
            Logger.ww("ChannelHelper", "get language failed:" + th2.getMessage());
            zContains = true;
        }
        if (i == -2 || i == -1) {
            return zContains ? "不重要" : "LOW";
        }
        if (i == 1 || i == 2) {
            return zContains ? "重要" : "HIGH";
        }
        return zContains ? "普通" : "NORMAL";
    }

    private static String a(Context context, int i, int i2) {
        int iA = a(i);
        String str = "JPush_" + iA + "_" + i2;
        String strA = a(context, i);
        Logger.d("ChannelHelper", "channelId:" + str + ",channelName:" + strA + ",importance:" + iA);
        return a(context, str, strA, iA, i2, null, false) ? str : "";
    }

    private static String a(a$a a_a) {
        String str = "JPush_" + a_a.d + "_" + a_a.f;
        if (a_a.h == null) {
            return str;
        }
        return str + "_" + a_a.g;
    }

    public static void a(Context context) {
        a(context, -1, 0);
        a(context, 0, 7);
    }

    public static void a(Context context, Notification$Builder notification$Builder, String str, CharSequence charSequence, int i, int i2, String str2, int i3) {
        a$a a_a = new a$a(str, charSequence, i, i2, str2, i3);
        a(context, a_a);
        b.a(context, notification$Builder, a_a);
    }

    public static void a(Context context, Notification notification, String str, CharSequence charSequence, int i, int i2, String str2, int i3) {
        a$a a_a = new a$a(str, charSequence, i, i2, str2, i3);
        a(context, a_a);
        b.a(notification, a_a);
    }

    public static void a(Context context, a$a a_a) {
        if (b.c(context)) {
            Logger.d("ChannelHelper", "in silence push time,change defaults to 0");
            a_a.a = "";
            a_a.f = 0;
            a_a.g = null;
        } else {
            NotificationChannel notificationChannelB = b(context, a_a);
            if (notificationChannelB != null) {
                a_a.a = notificationChannelB.getId();
                a_a.b = notificationChannelB.getName();
                int importance = notificationChannelB.getImportance();
                a_a.d = importance;
                a_a.c = b(importance);
                Uri sound = notificationChannelB.getSound();
                a_a.h = sound;
                if (sound != null) {
                    a_a.g = sound.getPath();
                }
                a_a.i = true;
                return;
            }
        }
        int i = a_a.c;
        if (i == -2 || i == -1) {
            a_a.f = 0;
            a_a.g = null;
        } else if (i >= 0 && a_a.f == 0 && TextUtils.isEmpty(a_a.g)) {
            a_a.c = -1;
        }
        a_a.f &= 7;
        int i2 = a_a.c;
        if (i2 == 2) {
            a_a.c = 1;
            i2 = 1;
        }
        int iA = a(i2);
        a_a.d = iA;
        a_a.c = b(iA);
        Uri uriA = b.a(context, a_a.g);
        a_a.h = uriA;
        if (uriA != null) {
            a_a.f &= -2;
        } else {
            a_a.g = null;
        }
        if (TextUtils.isEmpty(a_a.a)) {
            a_a.a = a(a_a);
            NotificationChannel notificationChannelB2 = b(context, a_a);
            if (notificationChannelB2 != null) {
                a_a.a = notificationChannelB2.getId();
                a_a.b = notificationChannelB2.getName();
                a_a.i = true;
                return;
            }
        }
        if (TextUtils.isEmpty(a_a.b)) {
            a_a.b = ("KG_channel_normal".equals(a_a.a) && "com.tencent.karaoke".equals(context.getPackageName())) ? "普通_K歌" : a(context, a_a.c);
        }
        Logger.d("ChannelHelper", "create channelId:" + a_a.a + ",channelName:" + ((Object) a_a.b) + ",soundUri:" + a_a.h + ",importance:" + a_a.d + ", hasImportance:" + a_a.e);
        a_a.i = a(context, a_a.a, a_a.b, a_a.d, a_a.f, a_a.h, a_a.e);
    }

    public static int a(int i) {
        if (i == -2) {
            return 1;
        }
        if (i != -1) {
            return (i == 1 || i == 2) ? 4 : 3;
        }
        return 2;
    }
}
