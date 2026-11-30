package com.huawei.hms.push;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.constant.RemoteMessageConst$MessageBody;
import com.huawei.hms.push.constant.RemoteMessageConst$Notification;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.log.HMSLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RemoteMessage implements Parcelable {
    public static final Parcelable$Creator<RemoteMessage> CREATOR;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;
    private static final String[] c;
    private static final int[] d;
    private static final long[] e;
    private static final HashMap<String, Object> f;
    private static final HashMap<String, Object> g;
    private static final HashMap<String, Object> h;
    private static final HashMap<String, Object> i;
    private static final HashMap<String, Object> j;
    private Bundle a;
    private RemoteMessage$Notification b;

    static {
        String[] strArr = new String[0];
        c = strArr;
        int[] iArr = new int[0];
        d = iArr;
        long[] jArr = new long[0];
        e = jArr;
        HashMap<String, Object> map = new HashMap<>(8);
        f = map;
        map.put(RemoteMessageConst.FROM, "");
        map.put(RemoteMessageConst.COLLAPSE_KEY, "");
        map.put(RemoteMessageConst.SEND_TIME, "");
        map.put(RemoteMessageConst.TTL, Integer.valueOf(RemoteMessageConst.DEFAULT_TTL));
        map.put(RemoteMessageConst.URGENCY, 2);
        map.put(RemoteMessageConst.ORI_URGENCY, 2);
        map.put(RemoteMessageConst.SEND_MODE, 0);
        map.put(RemoteMessageConst.RECEIPT_MODE, 0);
        HashMap<String, Object> map2 = new HashMap<>(8);
        g = map2;
        map2.put(RemoteMessageConst$Notification.TITLE_LOC_KEY, "");
        map2.put(RemoteMessageConst$Notification.BODY_LOC_KEY, "");
        map2.put(RemoteMessageConst$Notification.NOTIFY_ICON, "");
        map2.put(RemoteMessageConst$Notification.TITLE_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst$Notification.BODY_LOC_ARGS, strArr);
        map2.put(RemoteMessageConst$Notification.TICKER, "");
        map2.put(RemoteMessageConst$Notification.NOTIFY_TITLE, "");
        map2.put("content", "");
        HashMap<String, Object> map3 = new HashMap<>(8);
        h = map3;
        map3.put(RemoteMessageConst$Notification.ICON, "");
        map3.put(RemoteMessageConst$Notification.COLOR, "");
        map3.put(RemoteMessageConst$Notification.SOUND, "");
        map3.put(RemoteMessageConst$Notification.DEFAULT_LIGHT_SETTINGS, 1);
        map3.put(RemoteMessageConst$Notification.LIGHT_SETTINGS, iArr);
        map3.put(RemoteMessageConst$Notification.DEFAULT_SOUND, 1);
        map3.put(RemoteMessageConst$Notification.DEFAULT_VIBRATE_TIMINGS, 1);
        map3.put(RemoteMessageConst$Notification.VIBRATE_TIMINGS, jArr);
        HashMap<String, Object> map4 = new HashMap<>(8);
        i = map4;
        map4.put(RemoteMessageConst$Notification.TAG, "");
        map4.put(RemoteMessageConst$Notification.WHEN, "");
        map4.put(RemoteMessageConst$Notification.LOCAL_ONLY, 1);
        map4.put(RemoteMessageConst$Notification.BADGE_SET_NUM, "");
        map4.put(RemoteMessageConst$Notification.PRIORITY, "");
        map4.put(RemoteMessageConst$Notification.AUTO_CANCEL, 1);
        map4.put(RemoteMessageConst$Notification.VISIBILITY, "");
        map4.put(RemoteMessageConst$Notification.CHANNEL_ID, "");
        HashMap<String, Object> map5 = new HashMap<>(3);
        j = map5;
        map5.put(RemoteMessageConst$Notification.CLICK_ACTION, "");
        map5.put(RemoteMessageConst$Notification.INTENT_URI, "");
        map5.put(RemoteMessageConst$Notification.URL, "");
        CREATOR = new RemoteMessage$a();
    }

    public RemoteMessage(Parcel parcel) {
        this.a = parcel.readBundle();
        this.b = (RemoteMessage$Notification) parcel.readSerializable();
    }

    private Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        JSONObject jSONObjectB = b(bundle);
        JSONObject jSONObjectA = a(jSONObjectB);
        String string = JsonUtil.getString(jSONObjectA, "data", null);
        bundle2.putString(RemoteMessageConst.ANALYTIC_INFO, JsonUtil.getString(jSONObjectA, RemoteMessageConst.ANALYTIC_INFO, null));
        bundle2.putString(RemoteMessageConst.DEVICE_TOKEN, bundle.getString(RemoteMessageConst.DEVICE_TOKEN));
        JSONObject jSONObjectD = d(jSONObjectA);
        JSONObject jSONObjectB2 = b(jSONObjectD);
        JSONObject jSONObjectC = c(jSONObjectD);
        if (bundle.getInt(RemoteMessageConst.INPUT_TYPE) == 1 && d.a(jSONObjectA, jSONObjectD, string)) {
            bundle2.putString("data", a.a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
            return bundle2;
        }
        String string2 = bundle.getString(RemoteMessageConst.TO);
        String string3 = bundle.getString(RemoteMessageConst.MSGTYPE);
        String string4 = JsonUtil.getString(jSONObjectA, RemoteMessageConst.MSGID, null);
        bundle2.putString(RemoteMessageConst.TO, string2);
        bundle2.putString("data", string);
        bundle2.putString(RemoteMessageConst.MSGID, string4);
        bundle2.putString(RemoteMessageConst.MSGTYPE, string3);
        JsonUtil.transferJsonObjectToBundle(jSONObjectB, bundle2, f);
        bundle2.putBundle(RemoteMessageConst.NOTIFICATION, a(jSONObjectB, jSONObjectA, jSONObjectD, jSONObjectB2, jSONObjectC));
        return bundle2;
    }

    private static JSONObject b(Bundle bundle) {
        try {
            return new JSONObject(a.a(bundle.getByteArray(RemoteMessageConst.MSGBODY)));
        } catch (JSONException unused) {
            HMSLog.w("RemoteMessage", "JSONException:parse message body failed.");
            return null;
        }
    }

    private static JSONObject c(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst$MessageBody.PARAM);
        }
        return null;
    }

    private static JSONObject d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst$MessageBody.PS_CONTENT);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String getAnalyticInfo() {
        return this.a.getString(RemoteMessageConst.ANALYTIC_INFO);
    }

    public Map<String, String> getAnalyticInfoMap() {
        HashMap map = new HashMap();
        String string = this.a.getString(RemoteMessageConst.ANALYTIC_INFO);
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get analyticInfo from map failed.");
            }
        }
        return map;
    }

    public String getCollapseKey() {
        return this.a.getString(RemoteMessageConst.COLLAPSE_KEY);
    }

    public String getData() {
        return this.a.getString("data");
    }

    public Map<String, String> getDataOfMap() {
        HashMap map = new HashMap();
        String string = this.a.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return map;
    }

    public String getFrom() {
        return this.a.getString(RemoteMessageConst.FROM);
    }

    public String getMessageId() {
        return this.a.getString(RemoteMessageConst.MSGID);
    }

    public String getMessageType() {
        return this.a.getString(RemoteMessageConst.MSGTYPE);
    }

    public RemoteMessage$Notification getNotification() {
        Bundle bundle = this.a.getBundle(RemoteMessageConst.NOTIFICATION);
        RemoteMessage$Notification remoteMessage$Notification = this.b;
        if (remoteMessage$Notification == null && bundle != null) {
            remoteMessage$Notification = new RemoteMessage$Notification(bundle, null);
            this.b = remoteMessage$Notification;
        }
        if (remoteMessage$Notification != null) {
            return remoteMessage$Notification;
        }
        RemoteMessage$Notification remoteMessage$Notification2 = new RemoteMessage$Notification(new Bundle(), null);
        this.b = remoteMessage$Notification2;
        return remoteMessage$Notification2;
    }

    public int getOriginalUrgency() {
        int i2 = this.a.getInt(RemoteMessageConst.ORI_URGENCY);
        if (i2 == 1 || i2 == 2) {
            return i2;
        }
        return 0;
    }

    public int getReceiptMode() {
        return this.a.getInt(RemoteMessageConst.RECEIPT_MODE);
    }

    public int getSendMode() {
        return this.a.getInt(RemoteMessageConst.SEND_MODE);
    }

    public long getSentTime() {
        try {
            String string = this.a.getString(RemoteMessageConst.SEND_TIME);
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            HMSLog.w("RemoteMessage", "NumberFormatException: get sendTime error.");
            return 0L;
        }
    }

    public String getTo() {
        return this.a.getString(RemoteMessageConst.TO);
    }

    public String getToken() {
        return this.a.getString(RemoteMessageConst.DEVICE_TOKEN);
    }

    public int getTtl() {
        return this.a.getInt(RemoteMessageConst.TTL);
    }

    public int getUrgency() {
        int i2 = this.a.getInt(RemoteMessageConst.URGENCY);
        if (i2 == 1 || i2 == 2) {
            return i2;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeBundle(this.a);
        parcel.writeSerializable(this.b);
    }

    public RemoteMessage(Bundle bundle) {
        this.a = a(bundle);
    }

    private static JSONObject b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst$MessageBody.NOTIFY_DETAIL);
        }
        return null;
    }

    private Bundle a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        Bundle bundle = new Bundle();
        JsonUtil.transferJsonObjectToBundle(jSONObject3, bundle, g);
        JsonUtil.transferJsonObjectToBundle(jSONObject4, bundle, h);
        JsonUtil.transferJsonObjectToBundle(jSONObject, bundle, i);
        JsonUtil.transferJsonObjectToBundle(jSONObject5, bundle, j);
        bundle.putInt(RemoteMessageConst$Notification.NOTIFY_ID, JsonUtil.getInt(jSONObject2, RemoteMessageConst$Notification.NOTIFY_ID, 0));
        return bundle;
    }

    private static JSONObject a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst$MessageBody.MSG_CONTENT);
        }
        return null;
    }
}
