package defpackage;

import android.view.Choreographer;
import android.view.Choreographer$FrameCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fa$d extends fa$c {
    public final Choreographer b;
    public final Choreographer$FrameCallback c;

    public fa$d(fa$a fa_a) {
        super(fa_a);
        this.b = Choreographer.getInstance();
        this.c = new fa$d$a(this);
    }

    @Override // defpackage.fa$c
    public void a() {
        this.b.postFrameCallback(this.c);
    }
}
