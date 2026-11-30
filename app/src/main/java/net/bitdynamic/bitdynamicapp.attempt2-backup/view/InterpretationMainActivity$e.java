package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.e34$b;
import defpackage.jc2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$e implements e34$b {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$e(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    public static /* synthetic */ void c(InterpretationMainActivity$e interpretationMainActivity$e) {
        interpretationMainActivity$e.d();
    }

    private /* synthetic */ void d() {
        InterpretationMainActivity.u1(this.a).g();
    }

    @Override // defpackage.e34$b
    public void a(String str, String str2) {
        if (InterpretationMainActivity.u1(this.a) == null) {
            return;
        }
        InterpretationMainActivity.u1(this.a).f();
        this.a.runOnUiThread(new jc2(this));
    }

    @Override // defpackage.e34$b
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        InterpretationMainActivity interpretationMainActivity = this.a;
        String strTrim = str.trim();
        if (str2.startsWith("zh")) {
            str2 = "cn";
        }
        InterpretationMainActivity.D1(interpretationMainActivity, strTrim, str2);
    }
}
