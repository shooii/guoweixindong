package cn.jpush.android.n;

import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushResponse;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends JPushResponse {
    private int a;
    private JSONObject b;
    private JSONArray c;

    public d(JPushResponse jPushResponse) {
        this(jPushResponse.getCmd(), jPushResponse.getRid(), jPushResponse.rquestId, jPushResponse.getBody());
    }

    public JSONObject a() {
        return this.b;
    }

    public JSONArray b() {
        return this.c;
    }

    @Override // cn.jpush.android.local.JPushResponse
    public void parseBody() {
        String str;
        try {
            ByteBuffer byteBuffer = this.body;
            if (byteBuffer == null) {
                str = "geo pull response empty";
            } else {
                short s = byteBuffer.getShort();
                this.a = s;
                if (s == 0) {
                    byte[] bArr = new byte[this.body.getShort()];
                    this.body.get(bArr);
                    String str2 = new String(bArr, "UTF-8");
                    Logger.d("GeoPullResponse", "receive content：".concat(str2));
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str2);
                    this.c = jSONObject.getJSONArray("geofence");
                    jSONObject.remove("geofence");
                    this.b = jSONObject;
                    return;
                }
                str = "geo pull response error code :" + this.a;
            }
            Logger.ww("GeoPullResponse", str);
        } catch (Throwable unused) {
            Logger.ww("GeoPullResponse", "parse geo pull response failed");
        }
    }

    @Override // cn.jpush.android.local.JPushResponse
    public String toString() {
        return "[GeoPullResponse] - limit:" + this.b + " - geoArray:" + this.c + " - " + super.toString();
    }

    public d(int i, long j, long j2, ByteBuffer byteBuffer) {
        super(i, j, j2, byteBuffer);
        this.a = -1;
        parseBody();
    }
}
