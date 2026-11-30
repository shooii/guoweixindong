package defpackage;

import android.text.TextUtils;
import net.bitdynamic.bitdynamicapp.BleServices;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class x34$a implements b04$b {
    public final /* synthetic */ x34 a;

    public x34$a(x34 x34Var) {
        this.a = x34Var;
    }

    @Override // defpackage.b04$b
    public void a(String str, String str2) {
        x34.h(this.a, str2);
    }

    @Override // defpackage.b04$b
    public void b(String str, String str2) {
        x34.h(this.a, str2);
    }

    @Override // defpackage.b04$b
    public void c(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        BleServices.d0(str2);
    }

    @Override // defpackage.b04$b
    public void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        BleServices.d0(str2);
    }
}
