package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import androidx.appcompat.app.a;
import net.bitdynamic.bitdynamicapp.view.SettingActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class hg4 implements View$OnClickListener {
    public final /* synthetic */ SettingActivity a;
    public final /* synthetic */ a b;

    public /* synthetic */ hg4(SettingActivity settingActivity, a aVar) {
        this.a = settingActivity;
        this.b = aVar;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        SettingActivity.J0(this.a, this.b, view);
    }
}
