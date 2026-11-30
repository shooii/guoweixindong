package defpackage;

import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kw2$a extends TimerTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ kw2 b;

    public kw2$a(kw2 kw2Var, int i) {
        this.b = kw2Var;
        this.a = i;
    }

    public static /* synthetic */ void a(kw2$a kw2_a, int i) {
        kw2_a.b(i);
    }

    public final /* synthetic */ void b(int i) {
        int currentPosition = kw2.S1(this.b).getCurrentPosition();
        kw2.T1(this.b).setProgress(currentPosition / i);
        kw2.U1(this.b).setText(g85.i(currentPosition / 1000));
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            if (kw2.S1(this.b) == null || !kw2.S1(this.b).isPlaying()) {
                return;
            }
            this.b.m().runOnUiThread(new jw2(this, this.a));
        } catch (Exception e) {
            e.toString();
            cancel();
        }
    }
}
