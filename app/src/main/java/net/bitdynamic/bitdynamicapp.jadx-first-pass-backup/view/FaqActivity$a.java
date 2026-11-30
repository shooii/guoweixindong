package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.cj2;
import defpackage.fy1;
import defpackage.nh1;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaqActivity$a implements Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ FaqActivity b;

    public FaqActivity$a(FaqActivity faqActivity, int i) {
        this.b = faqActivity;
        this.a = i;
    }

    public static /* synthetic */ void a(FaqActivity$a faqActivity.a) {
        faqActivity.a.b();
    }

    private /* synthetic */ void b() {
        FaqActivity.K0(this.b).A(fy1.B);
        FaqActivity.K0(this.b).l();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            if (response.code() == 200) {
                JSONObject object = JSON.parseObject(response.body().string());
                object.toJSONString();
                if (object.getIntValue("code") == 200) {
                    int intValue = object.getIntValue("total");
                    JSONArray jSONArray = object.getJSONArray("rows");
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.size(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string = jSONObject.getString("question");
                        String string2 = jSONObject.getString("answer");
                        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                            arrayList.add(new cj2(string, string2, "", ""));
                        }
                    }
                    if (arrayList.size() > 0 && arrayList.size() != fy1.B.size()) {
                        fy1.B = arrayList;
                        this.b.runOnUiThread(new nh1(this));
                    }
                    if (intValue > 10) {
                        FaqActivity.L0(this.b, this.a + 1);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
