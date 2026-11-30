package cn.jpush.android.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class InAppSlotParams {
    public int a = 0;
    public String b = "";
    public String c = "";

    public static InAppSlotParams$Builder builder() {
        return new InAppSlotParams$Builder();
    }

    public static InAppSlotParams parseJSONString(String str) {
        InAppSlotParams inAppSlotParams = new InAppSlotParams();
        try {
            JSONObject jSONObject = new JSONObject(str);
            inAppSlotParams.a = jSONObject.optInt(InAppSlotParams$SLOT_KEY.SEQ, 0);
            inAppSlotParams.b = jSONObject.optString(InAppSlotParams$SLOT_KEY.SLOT, "");
            inAppSlotParams.c = jSONObject.optString(InAppSlotParams$SLOT_KEY.EVENT, "");
        } catch (Throwable unused) {
        }
        return inAppSlotParams;
    }

    public String toJSONString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(InAppSlotParams$SLOT_KEY.SEQ, this.a);
            jSONObject.put(InAppSlotParams$SLOT_KEY.SLOT, this.b);
            jSONObject.put(InAppSlotParams$SLOT_KEY.EVENT, this.c);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "InAppSlotParams{sequence=" + this.a + ", adSlot='" + this.b + "', adEvent='" + this.c + "'}";
    }
}
