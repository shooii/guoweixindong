package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m7$c implements s42$a {
    public final /* synthetic */ InterpretationModel a;

    public m7$c(InterpretationModel interpretationModel) {
        this.a = interpretationModel;
    }

    public static /* synthetic */ void b(InterpretationModel interpretationModel, StringBuilder sb) {
        InterpretationDao interpretationDao = MyApplication.e.interpretationDao();
        for (InterpretationModel interpretationModel2 : interpretationDao.getByRecordTime(interpretationModel.getRecordTime())) {
            if (TextUtils.isEmpty(interpretationModel2.getTranslateSummary())) {
                interpretationModel2.setTranslateSummary(sb.toString());
                interpretationDao.update(interpretationModel2);
                xg4.f().C(null);
                xg4.f().D(interpretationModel2);
            }
        }
    }

    @Override // defpackage.s42$a
    public void onSuccess(String str) {
        try {
            JSONObject object = JSON.parseObject(str);
            StringBuilder sb = new StringBuilder();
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
            new Thread(new o7(this.a, sb)).start();
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }

    @Override // defpackage.s42$a
    public void a(String str) {
    }
}
