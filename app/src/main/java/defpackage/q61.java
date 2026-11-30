package defpackage;

import com.bluetrum.devicemanager.models.RemoteEqSetting;
import net.bitdynamic.bitdynamicapp.view.EffectActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class q61 implements aj3 {
    public final /* synthetic */ EffectActivity a;

    public /* synthetic */ q61(EffectActivity effectActivity) {
        this.a = effectActivity;
    }

    public final void onChanged(Object obj) {
        EffectActivity.J0(this.a, (RemoteEqSetting) obj);
    }
}
