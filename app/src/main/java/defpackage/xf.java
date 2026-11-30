package defpackage;

import net.bitdynamic.bitdynamicapp.model.AudioHistoryModel;
import net.bitdynamic.bitdynamicapp.view.AudioHistoryActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class xf implements Runnable {
    public final /* synthetic */ AudioHistoryActivity a;
    public final /* synthetic */ AudioHistoryModel b;

    public /* synthetic */ xf(AudioHistoryActivity audioHistoryActivity, AudioHistoryModel audioHistoryModel) {
        this.a = audioHistoryActivity;
        this.b = audioHistoryModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioHistoryActivity.Q0(this.a, this.b);
    }
}
