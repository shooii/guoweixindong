package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.h5;
import defpackage.nk4$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiDynamicMainActivity$c implements nk4$b {
    public final /* synthetic */ AiDynamicMainActivity a;

    public AiDynamicMainActivity$c(AiDynamicMainActivity aiDynamicMainActivity) {
        this.a = aiDynamicMainActivity;
    }

    public static /* synthetic */ void b(AiDynamicMainActivity$c aiDynamicMainActivity$c) {
        aiDynamicMainActivity$c.c();
    }

    @Override // defpackage.nk4$b
    public void a(int i, String str, String str2) {
        if (i == 2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                str.startsWith("嗯");
                AiDynamicMainActivity.k1(this.a, str);
                this.a.i0.append(str);
            }
            this.a.runOnUiThread(new h5(this));
        }
    }

    public final /* synthetic */ void c() {
        AiDynamicMainActivity.j1(this.a).e();
    }

    @Override // defpackage.nk4$b
    public void onError(int i, String str) {
    }
}
