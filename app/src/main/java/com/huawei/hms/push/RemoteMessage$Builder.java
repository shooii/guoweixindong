package com.huawei.hms.push;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.constant.RemoteMessageConst$MessageBody;
import com.huawei.hms.support.api.push.PushException;
import com.huawei.hms.support.log.HMSLog;
import defpackage.xm5;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RemoteMessage$Builder {
    private final Bundle a;
    private final Map<String, String> b;

    public RemoteMessage$Builder(String str) {
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = new HashMap();
        bundle.putString(RemoteMessageConst.TO, str);
    }

    public RemoteMessage$Builder addData(String str, String str2) {
        if (str != null) {
            this.b.put(str, str2);
            return this;
        }
        xm5.a("add data failed, key is null.");
        return null;
    }

    public RemoteMessage build() {
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map$Entry<String, String> map$Entry : this.b.entrySet()) {
                jSONObject.put(map$Entry.getKey(), map$Entry.getValue());
            }
            try {
                String string = jSONObject.toString();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(RemoteMessageConst.COLLAPSE_KEY, this.a.getString(RemoteMessageConst.COLLAPSE_KEY));
                jSONObject2.put(RemoteMessageConst.TTL, this.a.getInt(RemoteMessageConst.TTL));
                jSONObject2.put(RemoteMessageConst.SEND_MODE, this.a.getInt(RemoteMessageConst.SEND_MODE));
                jSONObject2.put(RemoteMessageConst.RECEIPT_MODE, this.a.getInt(RemoteMessageConst.RECEIPT_MODE));
                JSONObject jSONObject3 = new JSONObject();
                if (jSONObject.length() != 0) {
                    jSONObject3.put("data", string);
                }
                jSONObject3.put(RemoteMessageConst.MSGID, this.a.getString(RemoteMessageConst.MSGID));
                jSONObject2.put(RemoteMessageConst$MessageBody.MSG_CONTENT, jSONObject3);
                bundle.putByteArray(RemoteMessageConst.MSGBODY, jSONObject2.toString().getBytes(m.a));
                bundle.putString(RemoteMessageConst.TO, this.a.getString(RemoteMessageConst.TO));
                bundle.putString(RemoteMessageConst.MSGTYPE, this.a.getString(RemoteMessageConst.MSGTYPE));
                return new RemoteMessage(bundle);
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: parse message body failed.");
                throw new PushException(PushException.EXCEPTION_SEND_FAILED);
            }
        } catch (JSONException unused2) {
            HMSLog.w("RemoteMessage", "JSONException: parse data to json failed.");
            throw new PushException(PushException.EXCEPTION_SEND_FAILED);
        }
    }

    public RemoteMessage$Builder clearData() {
        this.b.clear();
        return this;
    }

    public RemoteMessage$Builder setCollapseKey(String str) {
        this.a.putString(RemoteMessageConst.COLLAPSE_KEY, str);
        return this;
    }

    public RemoteMessage$Builder setData(Map<String, String> map) {
        this.b.clear();
        for (Map$Entry<String, String> map$Entry : map.entrySet()) {
            this.b.put(map$Entry.getKey(), map$Entry.getValue());
        }
        return this;
    }

    public RemoteMessage$Builder setMessageId(String str) {
        this.a.putString(RemoteMessageConst.MSGID, str);
        return this;
    }

    public RemoteMessage$Builder setMessageType(String str) {
        this.a.putString(RemoteMessageConst.MSGTYPE, str);
        return this;
    }

    public RemoteMessage$Builder setReceiptMode(int i) {
        if (i == 1 || i == 0) {
            this.a.putInt(RemoteMessageConst.RECEIPT_MODE, i);
            return this;
        }
        xm5.a("receipt mode can only be 0 or 1.");
        return null;
    }

    public RemoteMessage$Builder setSendMode(int i) {
        if (i == 0 || i == 1) {
            this.a.putInt(RemoteMessageConst.SEND_MODE, i);
            return this;
        }
        xm5.a("send mode can only be 0 or 1.");
        return null;
    }

    public RemoteMessage$Builder setTtl(int i) {
        if (i < 1 || i > 1296000) {
            xm5.a("ttl must be greater than or equal to 1 and less than or equal to 1296000");
            return null;
        }
        this.a.putInt(RemoteMessageConst.TTL, i);
        return this;
    }
}
