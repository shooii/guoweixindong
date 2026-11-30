package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$c extends BroadcastReceiver {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$c(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(intent.getAction())) {
            intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
        }
    }
}
