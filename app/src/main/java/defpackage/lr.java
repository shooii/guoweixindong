package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.model.VoicePlayModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class lr implements View$OnClickListener {
    public final /* synthetic */ BleServices a;
    public final /* synthetic */ VoicePlayModel b;

    public /* synthetic */ lr(BleServices bleServices, VoicePlayModel voicePlayModel) {
        this.a = bleServices;
        this.b = voicePlayModel;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        BleServices.h(this.a, this.b, view);
    }
}
