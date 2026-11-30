package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import com.bumptech.glide.a;
import defpackage.g85;
import defpackage.gf5;
import defpackage.kt3.b;
import java.util.Objects;
import net.bitdynamic.bitdynamicapp.R.color;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WarrantyOrderActivity$b implements kt3.b {
    public final /* synthetic */ WarrantyOrderActivity a;

    public WarrantyOrderActivity$b(WarrantyOrderActivity warrantyOrderActivity) {
        this.a = warrantyOrderActivity;
    }

    public static /* synthetic */ void b(WarrantyOrderActivity$b warrantyOrderActivity.b, String str) {
        warrantyOrderActivity.b.c(str);
    }

    @Override // defpackage.kt3.b
    public void a(String str, long j) {
        if (TextUtils.isEmpty(str) || j <= 0) {
            return;
        }
        WarrantyOrderActivity.c1(this.a, str);
        WarrantyOrderActivity.b1(this.a, j);
        this.a.runOnUiThread(new gf5(this, str));
    }

    public final /* synthetic */ void c(String str) {
        WarrantyOrderActivity.a1(this.a).setVisibility(8);
        WarrantyOrderActivity.Y0(this.a).setVisibility(0);
        a.u(this.a).s(str).k0(new u25[]{new vp1(), new g94(g85.e(4))}).h(R.color.l).y0(WarrantyOrderActivity.Z0(this.a));
    }

    @Override // defpackage.kt3.b
    public void onFailure(Exception exc) {
        Objects.toString(exc);
    }
}
