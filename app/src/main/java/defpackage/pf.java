package defpackage;

import android.media.AudioManager$OnAudioFocusChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class pf implements AudioManager$OnAudioFocusChangeListener {
    public final /* synthetic */ rf a;

    public /* synthetic */ pf(rf rfVar) {
        this.a = rfVar;
    }

    @Override // android.media.AudioManager$OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        rf.a(this.a, i);
    }
}
