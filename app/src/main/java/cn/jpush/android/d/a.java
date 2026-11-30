package cn.jpush.android.d;

import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a implements Serializable {
    private static final long serialVersionUID = -942487107643335186L;
    public String a;
    public String b;
    public int c;

    public a(d dVar) {
        this.c = -1;
        this.a = dVar.d;
        this.b = dVar.h;
        this.c = dVar.a;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, this.a);
            jSONObject.put("override_msg_id", this.b);
            jSONObject.put("msg_type", this.c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!a(this.a, aVar.a)) {
            return false;
        }
        int i = this.c;
        return (i == -1 || i == aVar.c) && a(this.b, aVar.b);
    }

    public String toString() {
        return "EntityKey{msg_id='" + this.a + "', override_msg_id='" + this.b + "', msgType=" + this.c + '}';
    }

    public a() {
        this.c = -1;
    }

    public a(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public static a a(JSONObject jSONObject) {
        return new a(jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID), jSONObject.optString("override_msg_id"), jSONObject.optInt("msg_type", -1));
    }

    private static boolean a(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        return str != null && str.equals(str2);
    }
}
