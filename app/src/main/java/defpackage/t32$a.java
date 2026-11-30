package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class t32$a extends BroadcastReceiver {
    public final /* synthetic */ t32 a;

    public t32$a(t32 t32Var) {
        this.a = t32Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1) == 0 && t32.i3(this.a) != null && t32.i3(this.a).p()) {
            t32.k3(this.a);
        }
    }
}
