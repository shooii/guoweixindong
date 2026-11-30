package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class z05$a implements Callback {
    public final /* synthetic */ InterpretationModel a;
    public final /* synthetic */ z05 b;

    public z05$a(z05 z05Var, InterpretationModel interpretationModel) {
        this.b = z05Var;
        this.a = interpretationModel;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            StringBuilder sb = new StringBuilder();
            response.code();
            try {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody == null) {
                    if (responseBodyBody != null) {
                        responseBodyBody.close();
                        return;
                    }
                    return;
                }
                try {
                    JSONObject object = JSON.parseObject(responseBodyBody.string());
                    if (sp0.s == 3) {
                        if (object != null && object.containsKey("output")) {
                            JSONArray jSONArray = object.getJSONArray("output");
                            for (int i = 0; i < jSONArray.size(); i++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i);
                                String string = jSONObject.getString("type");
                                if (!TextUtils.isEmpty(string) && "message".equals(string)) {
                                    JSONArray jSONArray2 = jSONObject.getJSONArray("content");
                                    for (int i2 = 0; i2 < jSONArray2.size(); i2++) {
                                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                                        String string2 = jSONObject2.getString("type");
                                        if (!TextUtils.isEmpty(string2) && "output_text".equals(string2)) {
                                            sb.append(jSONObject2.getString("text"));
                                        }
                                    }
                                }
                            }
                        }
                    } else if (object.containsKey("choices")) {
                        JSONArray jSONArray3 = object.getJSONArray("choices");
                        for (int i3 = 0; i3 < jSONArray3.size(); i3++) {
                            JSONObject jSONObject3 = jSONArray3.getJSONObject(i3);
                            if (jSONObject3.containsKey("message")) {
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("message");
                                if (jSONObject4.containsKey("content")) {
                                    sb.append(jSONObject4.getString("content"));
                                }
                            }
                        }
                    }
                    if (sb.length() > 0) {
                        String strI = gj2.i(this.a.getOriginLanguage());
                        String string3 = sb.toString();
                        if (string3.length() > 250) {
                            string3 = string3.substring(0, 250);
                        }
                        z05.b(this.b).G(this.a.getDuration(), string3, strI, new z05$a$a(this, string3));
                    }
                    responseBodyBody.close();
                } catch (Throwable th) {
                    try {
                        responseBodyBody.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                e.getMessage();
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }
}
