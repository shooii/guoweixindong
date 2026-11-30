package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.rz2$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiDynamicMainActivity$b implements rz2$a {
    public final /* synthetic */ AiDynamicMainActivity a;

    public AiDynamicMainActivity$b(AiDynamicMainActivity aiDynamicMainActivity) {
        this.a = aiDynamicMainActivity;
    }

    @Override // defpackage.rz2$a
    public void b(String str) {
        AiDynamicMainActivity.k1(this.a, str);
    }

    @Override // defpackage.rz2$a
    public void c(String str) {
        if (str == null || str.trim().equals("")) {
            return;
        }
        this.a.i0.append(str);
    }
}
