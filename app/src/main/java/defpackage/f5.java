package defpackage;

import com.alibaba.fastjson.JSONObject;
import net.bitdynamic.bitdynamicapp.view.AiDynamicMainActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class f5 implements Runnable {
    public final /* synthetic */ AiDynamicMainActivity$a a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ f5(AiDynamicMainActivity$a aiDynamicMainActivity$a, JSONObject jSONObject) {
        this.a = aiDynamicMainActivity$a;
        this.b = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiDynamicMainActivity$a.b(this.a, this.b);
    }
}
