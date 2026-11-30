package cn.jiguang.ap;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j extends k {
    private String a;
    private String b;
    private int c;
    private int d;

    public j(Context context) {
        super(context, "NET_HTTP");
    }

    public void a(HttpRequest httpRequest, boolean z) {
        int length;
        this.a = z ? "POST" : "GET";
        if (!z) {
            String[] strArrSplit = httpRequest.getUrl().split(" \\?");
            this.b = strArrSplit[0];
            if (strArrSplit.length > 1) {
                length = strArrSplit[1].getBytes().length;
            }
            e();
        }
        this.b = httpRequest.getUrl();
        length = httpRequest.getParas().length;
        this.c = length;
        e();
    }

    @Override // cn.jiguang.ap.k
    public JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", this.a);
        jSONObject.put("url", this.b);
        jSONObject.put("request_byte", this.c);
        jSONObject.put("response_byte", this.d);
        return jSONObject;
    }

    public void a(HttpResponse httpResponse) {
        f();
        d(httpResponse.getStatusCode());
        if (httpResponse.getStatusCode() == -1) {
            c(httpResponse.getResponseCode());
        }
        if (TextUtils.isEmpty(httpResponse.getResponseBody())) {
            return;
        }
        this.d = httpResponse.getResponseBody().getBytes().length;
    }
}
