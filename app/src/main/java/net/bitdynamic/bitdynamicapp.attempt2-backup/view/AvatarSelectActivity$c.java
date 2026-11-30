package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.dl;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AvatarSelectActivity$c implements Callback {
    public final /* synthetic */ AvatarSelectActivity a;

    public AvatarSelectActivity$c(AvatarSelectActivity avatarSelectActivity) {
        this.a = avatarSelectActivity;
    }

    public static /* synthetic */ void a(AvatarSelectActivity$c avatarSelectActivity$c) {
        avatarSelectActivity$c.b();
    }

    private /* synthetic */ void b() {
        AvatarSelectActivity.N0(this.a).l();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        Log.e("AABB", "获取头像列表失败" + iOException.getMessage());
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        if (response.code() != 200 || response.body() == null || (object = JSON.parseObject(response.body().string())) == null || object.getIntValue("code") != 200) {
            return;
        }
        JSONArray jSONArray = object.getJSONArray("data");
        AvatarSelectActivity.O0(this.a).clear();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.size(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null && !TextUtils.isEmpty(jSONObject.getString("imageUrl"))) {
                    AvatarSelectActivity.O0(this.a).add(jSONObject.getString("imageUrl"));
                }
            }
        }
        AvatarSelectActivity.N0(this.a).A(AvatarSelectActivity.O0(this.a));
        this.a.runOnUiThread(new dl(this));
    }
}
