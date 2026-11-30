package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst$Notification;
import com.huawei.hms.push.utils.DateUtil;
import com.huawei.hms.support.log.HMSLog;
import java.io.Serializable;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RemoteMessage$Notification implements Serializable {
    private final long[] A;
    private final String B;
    private final String a;
    private final String b;
    private final String[] c;
    private final String d;
    private final String e;
    private final String[] f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final Uri n;
    private final int o;
    private final String p;
    private final int q;
    private final int r;
    private final int s;
    private final int[] t;
    private final String u;
    private final int v;
    private final String w;
    private final int x;
    private final String y;
    private final String z;

    private RemoteMessage$Notification(Bundle bundle) {
        this.a = bundle.getString(RemoteMessageConst$Notification.NOTIFY_TITLE);
        this.d = bundle.getString("content");
        this.b = bundle.getString(RemoteMessageConst$Notification.TITLE_LOC_KEY);
        this.e = bundle.getString(RemoteMessageConst$Notification.BODY_LOC_KEY);
        this.c = bundle.getStringArray(RemoteMessageConst$Notification.TITLE_LOC_ARGS);
        this.f = bundle.getStringArray(RemoteMessageConst$Notification.BODY_LOC_ARGS);
        this.g = bundle.getString(RemoteMessageConst$Notification.ICON);
        this.j = bundle.getString(RemoteMessageConst$Notification.COLOR);
        this.h = bundle.getString(RemoteMessageConst$Notification.SOUND);
        this.i = bundle.getString(RemoteMessageConst$Notification.TAG);
        this.m = bundle.getString(RemoteMessageConst$Notification.CHANNEL_ID);
        this.k = bundle.getString(RemoteMessageConst$Notification.CLICK_ACTION);
        this.l = bundle.getString(RemoteMessageConst$Notification.INTENT_URI);
        this.o = bundle.getInt(RemoteMessageConst$Notification.NOTIFY_ID);
        String string = bundle.getString(RemoteMessageConst$Notification.URL);
        this.n = !TextUtils.isEmpty(string) ? Uri.parse(string) : null;
        this.p = bundle.getString(RemoteMessageConst$Notification.NOTIFY_ICON);
        this.q = bundle.getInt(RemoteMessageConst$Notification.DEFAULT_LIGHT_SETTINGS);
        this.r = bundle.getInt(RemoteMessageConst$Notification.DEFAULT_SOUND);
        this.s = bundle.getInt(RemoteMessageConst$Notification.DEFAULT_VIBRATE_TIMINGS);
        this.t = bundle.getIntArray(RemoteMessageConst$Notification.LIGHT_SETTINGS);
        this.u = bundle.getString(RemoteMessageConst$Notification.WHEN);
        this.v = bundle.getInt(RemoteMessageConst$Notification.LOCAL_ONLY);
        this.w = bundle.getString(RemoteMessageConst$Notification.BADGE_SET_NUM, null);
        this.x = bundle.getInt(RemoteMessageConst$Notification.AUTO_CANCEL);
        this.y = bundle.getString(RemoteMessageConst$Notification.PRIORITY, null);
        this.z = bundle.getString(RemoteMessageConst$Notification.TICKER);
        this.A = bundle.getLongArray(RemoteMessageConst$Notification.VIBRATE_TIMINGS);
        this.B = bundle.getString(RemoteMessageConst$Notification.VISIBILITY, null);
    }

    private Integer a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            HMSLog.w("RemoteMessage", "NumberFormatException: get " + str + " failed.");
            return null;
        }
    }

    public Integer getBadgeNumber() {
        return a(this.w);
    }

    public String getBody() {
        return this.d;
    }

    public String[] getBodyLocalizationArgs() {
        String[] strArr = this.f;
        return strArr == null ? new String[0] : (String[]) strArr.clone();
    }

    public String getBodyLocalizationKey() {
        return this.e;
    }

    public String getChannelId() {
        return this.m;
    }

    public String getClickAction() {
        return this.k;
    }

    public String getColor() {
        return this.j;
    }

    public String getIcon() {
        return this.g;
    }

    public Uri getImageUrl() {
        String str = this.p;
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    public Integer getImportance() {
        return a(this.y);
    }

    public String getIntentUri() {
        return this.l;
    }

    public int[] getLightSettings() {
        int[] iArr = this.t;
        return iArr == null ? new int[0] : (int[]) iArr.clone();
    }

    public Uri getLink() {
        return this.n;
    }

    public int getNotifyId() {
        return this.o;
    }

    public String getSound() {
        return this.h;
    }

    public String getTag() {
        return this.i;
    }

    public String getTicker() {
        return this.z;
    }

    public String getTitle() {
        return this.a;
    }

    public String[] getTitleLocalizationArgs() {
        String[] strArr = this.c;
        return strArr == null ? new String[0] : (String[]) strArr.clone();
    }

    public String getTitleLocalizationKey() {
        return this.b;
    }

    public long[] getVibrateConfig() {
        long[] jArr = this.A;
        return jArr == null ? new long[0] : (long[]) jArr.clone();
    }

    public Integer getVisibility() {
        return a(this.B);
    }

    public Long getWhen() {
        if (TextUtils.isEmpty(this.u)) {
            return null;
        }
        try {
            return Long.valueOf(DateUtil.parseUtcToMillisecond(this.u));
        } catch (StringIndexOutOfBoundsException unused) {
            HMSLog.w("RemoteMessage", "StringIndexOutOfBoundsException: parse when failed.");
            return null;
        } catch (ParseException unused2) {
            HMSLog.w("RemoteMessage", "ParseException: parse when failed.");
            return null;
        }
    }

    public boolean isAutoCancel() {
        return this.x == 1;
    }

    public boolean isDefaultLight() {
        return this.q == 1;
    }

    public boolean isDefaultSound() {
        return this.r == 1;
    }

    public boolean isDefaultVibrate() {
        return this.s == 1;
    }

    public boolean isLocalOnly() {
        return this.v == 1;
    }

    public /* synthetic */ RemoteMessage$Notification(Bundle bundle, RemoteMessage$a remoteMessage$a) {
        this(bundle);
    }
}
