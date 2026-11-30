package defpackage;

import net.bitdynamic.bitdynamicapp.view.AudioHistoryActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class tf implements Runnable {
    public final /* synthetic */ AudioHistoryActivity a;

    public /* synthetic */ tf(AudioHistoryActivity audioHistoryActivity) {
        this.a = audioHistoryActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioHistoryActivity.P0(this.a);
    }
}
