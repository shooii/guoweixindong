package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AudioHistoryActivity$a implements Runnable {
    public final /* synthetic */ AudioHistoryActivity a;

    public AudioHistoryActivity$a(AudioHistoryActivity audioHistoryActivity) {
        this.a = audioHistoryActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (AudioHistoryActivity.T0(this.a) == null || !AudioHistoryActivity.T0(this.a).isPlaying() || AudioHistoryActivity.U0(this.a) < 0) {
            return;
        }
        AudioHistoryActivity.S0(this.a).J(AudioHistoryActivity.U0(this.a), AudioHistoryActivity.T0(this.a).getCurrentPosition() / 1000, AudioHistoryActivity.T0(this.a).getDuration() / 1000);
        AudioHistoryActivity.V0(this.a).postDelayed(this, 500L);
    }
}
