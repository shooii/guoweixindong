package cn.jpush.android.d;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$a implements Serializable {
    private static final long serialVersionUID = 1;
    public String a;
    public byte b;
    public String c;
    public int d;
    public String e;
    public String f;

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, this.a);
            jSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, (int) this.b);
            jSONObject.put("name", this.c);
            jSONObject.put("action_type", this.d);
            jSONObject.put("action", this.e);
            jSONObject.put(JThirdPlatFormInterface.KEY_DATA, this.f);
            return jSONObject;
        } catch (Exception e) {
            Logger.e("PushEntity", "CustomButton toJSON error: " + e.getMessage());
            return jSONObject;
        }
    }

    public String toString() {
        return "CustomButton{msgId='" + this.a + "', platform=" + ((int) this.b) + ", name='" + this.c + "', actionType=" + this.d + ", action='" + this.e + "', data='" + this.f + "'}";
    }

    public static d$a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        d$a d_a = new d$a();
        d_a.a = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID, "");
        d_a.b = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_ROM_TYPE, 0);
        d_a.c = jSONObject.optString("name", "");
        d_a.d = jSONObject.optInt("action_type", 0);
        d_a.e = jSONObject.optString("action", "");
        d_a.f = jSONObject.optString(JThirdPlatFormInterface.KEY_DATA, "");
        return d_a;
    }

    public static d$a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return a(new JSONObject(str));
        } catch (Throwable unused) {
            return null;
        }
    }
}
