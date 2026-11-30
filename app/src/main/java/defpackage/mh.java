package defpackage;

import android.media.AudioRouting;
import android.media.AudioRouting$OnRoutingChangedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class mh implements AudioRouting$OnRoutingChangedListener {
    public final /* synthetic */ lh$d a;

    public /* synthetic */ mh(lh$d lh_d) {
        this.a = lh_d;
    }

    @Override // android.media.AudioRouting$OnRoutingChangedListener
    public final void onRoutingChanged(AudioRouting audioRouting) {
        lh$d.a(this.a, audioRouting);
    }
}
