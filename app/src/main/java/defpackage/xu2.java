package defpackage;

import androidx.media3.exoplayer.m;
import com.google.common.collect.p$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class xu2 implements Runnable {
    public final /* synthetic */ m a;
    public final /* synthetic */ p$a b;
    public final /* synthetic */ cv2$b c;

    public /* synthetic */ xu2(m mVar, p$a p_a, cv2$b cv2_b) {
        this.a = mVar;
        this.b = p_a;
        this.c = cv2_b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.a(this.a, this.b, this.c);
    }
}
