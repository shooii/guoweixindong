package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import java.util.ArrayList;
import java.util.Date;
import net.bitdynamic.bitdynamicapp.model.LevelUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nw3 {
    public static /* synthetic */ void a(String str, String str2, String str3) {
        xg4.f().B(str);
        DeviceInfoRepository.getInstance().updateDeviceName(str2);
        DeviceInfoRepository.getInstance().updateModelUrl(str3);
    }

    public boolean b() {
        return h() - k() > -20;
    }

    public String c() {
        JSONObject jSONObjectH = pw3.h();
        return (jSONObjectH == null || !jSONObjectH.containsKey("deviceImg")) ? "" : jSONObjectH.getString("deviceImg");
    }

    public String d() {
        JSONObject jSONObjectH = pw3.h();
        return (jSONObjectH == null || !jSONObjectH.containsKey("deviceName")) ? "" : jSONObjectH.getString("deviceName");
    }

    public String e() {
        JSONObject jSONObjectH = pw3.h();
        return (jSONObjectH == null || !jSONObjectH.containsKey("lastAddress")) ? "" : jSONObjectH.getString("lastAddress");
    }

    public String f(String str) {
        try {
            JSONObject object = JSON.parseObject(str);
            return object != null ? object.getString("address") : str;
        } catch (Exception unused) {
            return null;
        }
    }

    public String g(String str) {
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null) {
                return object.getString("recordTime");
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int h() {
        JSONObject jSONObjectN = pw3.n();
        if (jSONObjectN == null || !jSONObjectN.containsKey("remainderChatsNum")) {
            return 0;
        }
        return jSONObjectN.getInteger("remainderChatsNum").intValue();
    }

    public int i() {
        JSONObject jSONObjectN = pw3.n();
        if (jSONObjectN == null || !jSONObjectN.containsKey("remainderTranscriptionSpeechText")) {
            return 0;
        }
        return jSONObjectN.getInteger("remainderTranscriptionSpeechText").intValue();
    }

    public int j() {
        JSONObject jSONObjectN = pw3.n();
        if (jSONObjectN == null || !jSONObjectN.containsKey("remainderTranslateDuration")) {
            return 0;
        }
        return jSONObjectN.getInteger("remainderTranslateDuration").intValue();
    }

    public int k() {
        JSONObject jSONObjectN = pw3.n();
        if (jSONObjectN == null || !jSONObjectN.containsKey("usedChatsNum")) {
            return 0;
        }
        return jSONObjectN.getInteger("usedChatsNum").intValue();
    }

    public int l() {
        JSONObject jSONObjectN = pw3.n();
        if (jSONObjectN == null || !jSONObjectN.containsKey("useTranscriptionSpeechText")) {
            return 0;
        }
        return jSONObjectN.getInteger("useTranscriptionSpeechText").intValue();
    }

    public int m() {
        JSONObject jSONObjectN = pw3.n();
        if (jSONObjectN == null || !jSONObjectN.containsKey("usedTranslateDuration")) {
            return 0;
        }
        return jSONObjectN.getInteger("usedTranslateDuration").intValue();
    }

    public void n(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("customizationDeviceName");
            String string2 = jSONObject.getString("deviceModelUrl");
            String string3 = jSONObject.getString("deviceMac");
            fy1.H = "0".equals(jSONObject.getString("hasScreen"));
            xg4.f().Q(jSONObject.getString("hasPhone"));
            xg4.f().O(jSONObject.getString("hasCrossAppTranslation"));
            xg4.f().R(jSONObject.getString("hasSubtitleTranslation"));
            xg4.f().P(jSONObject.getString("hasOfflineTranslation"));
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string3)) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new mw3(string3, string, string2));
            w(string, string2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void o() {
        q();
        p();
    }

    public void p() {
        pw3.N(null);
    }

    public void q() {
        JSONObject jSONObjectH = pw3.h();
        if (jSONObjectH == null || !jSONObjectH.containsKey("currentAddress")) {
            return;
        }
        jSONObjectH.put("lastAddress", jSONObjectH.getString("currentAddress"));
        pw3.G(jSONObjectH.toJSONString());
    }

    public void r() {
        JSONObject jSONObjectN = pw3.n();
        jSONObjectN.put("usedTranslateDuration", 0);
        jSONObjectN.put("usedChatsNum", 0);
        jSONObjectN.put("useTranscriptionSpeechText", 0);
        pw3.N(jSONObjectN.toJSONString());
    }

    public void s(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        if (jSONObject2 != null) {
            pw3.D(jSONObject2.getString("accountNo"));
            pw3.C(jSONObject2.getString("accountName"));
            pw3.V(jSONObject2.getString("id"));
            pw3.H(jSONObject2.getString("imUserId"));
            JSONArray jSONArray = jSONObject2.getJSONArray("useLogVoLsit");
            String string = jSONObject2.getString("faceUrl");
            pw3.U(string);
            xg4.f().S(string);
            if (jSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.size(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    String string2 = jSONObject3.getString("memberLevelName");
                    if (!TextUtils.isEmpty(string2)) {
                        LevelUsageModel levelUsageModel = new LevelUsageModel();
                        int intValue = jSONObject3.getIntValue("aiTotal");
                        int intValue2 = jSONObject3.getIntValue("atTotal");
                        int intValue3 = jSONObject3.getIntValue("numTotal");
                        int intValue4 = jSONObject3.getIntValue("useAi");
                        int intValue5 = jSONObject3.getIntValue("useAt");
                        int intValue6 = jSONObject3.getIntValue("useNum");
                        levelUsageModel.setLevelName(string2);
                        levelUsageModel.setRemainderAi(Math.max(intValue - intValue4, 0));
                        levelUsageModel.setRemainderAt(Math.max(intValue2 - intValue5, 0));
                        levelUsageModel.setRemainderChat(Math.max(intValue3 - intValue6, 0));
                        levelUsageModel.setStartTime(jSONObject3.getString("startTime"));
                        levelUsageModel.setEndTime(jSONObject3.getString("endTime"));
                        levelUsageModel.setLevelStartTime(jSONObject3.getString("levelStartTime"));
                        levelUsageModel.setLevelEndTime(jSONObject3.getString("levelEndTime"));
                        arrayList.add(levelUsageModel);
                    }
                }
                if (arrayList.isEmpty()) {
                    x(0, 0, 0);
                } else {
                    ck2.a().c(arrayList);
                    int remainderAi = 0;
                    int remainderChat = 0;
                    int remainderAt = 0;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        LevelUsageModel levelUsageModel2 = (LevelUsageModel) arrayList.get(i2);
                        remainderAi += levelUsageModel2.getRemainderAi();
                        remainderAt += levelUsageModel2.getRemainderAt();
                        remainderChat += levelUsageModel2.getRemainderChat();
                    }
                    x(remainderAi, remainderChat, remainderAt);
                }
            } else {
                x(0, 0, 0);
            }
            cl4.i = true;
            new m42().s();
        }
    }

    public void t(String str, double d, double d2) {
        JSONObject jSONObjectH = pw3.h();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("address", str);
        jSONObject.put("latitude", Double.valueOf(d));
        jSONObject.put("longitude", Double.valueOf(d2));
        jSONObject.put("recordTime", g85.f.format(new Date()));
        jSONObjectH.put("currentAddress", jSONObject.toJSONString());
        jSONObject.toJSONString();
        pw3.G(jSONObjectH.toJSONString());
    }

    public void u(String str) {
        JSONObject jSONObjectH = pw3.h();
        jSONObjectH.put("deviceImg", str);
        pw3.G(jSONObjectH.toJSONString());
    }

    public void v(String str) {
        JSONObject jSONObjectH = pw3.h();
        jSONObjectH.put("deviceName", str);
        pw3.G(jSONObjectH.toJSONString());
    }

    public void w(String str, String str2) {
        JSONObject jSONObjectH = pw3.h();
        jSONObjectH.put("deviceName", str);
        jSONObjectH.put("deviceImg", str2);
        pw3.G(jSONObjectH.toJSONString());
    }

    public void x(int i, int i2, int i3) {
        JSONObject jSONObjectN = pw3.n();
        jSONObjectN.put("remainderTranslateDuration", Integer.valueOf(i));
        jSONObjectN.put("remainderChatsNum", Integer.valueOf(i2));
        jSONObjectN.put("remainderTranscriptionSpeechText", Integer.valueOf(i3));
        pw3.N(jSONObjectN.toJSONString());
    }

    public void y(int i) {
        JSONObject jSONObjectN = pw3.n();
        jSONObjectN.put("usedChatsNum", Integer.valueOf(i));
        pw3.N(jSONObjectN.toJSONString());
    }

    public void z(int i) {
        JSONObject jSONObjectN = pw3.n();
        jSONObjectN.put("useTranscriptionSpeechText", Integer.valueOf(i));
        pw3.N(jSONObjectN.toJSONString());
    }
}
