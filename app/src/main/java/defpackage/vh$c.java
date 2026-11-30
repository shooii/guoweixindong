package defpackage;

import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vh$c implements lh$b {
    public final /* synthetic */ vh a;

    public vh$c(vh vhVar) {
        this.a = vhVar;
    }

    @Override // defpackage.lh$b
    public void a() {
        if (vh.a(this.a) != null) {
            vh vhVar = this.a;
            nf nfVar = nf.c;
            vh.b(vhVar, nfVar);
            vh.a(this.a).g(nfVar);
        }
    }

    @Override // defpackage.lh$b
    public void b(AudioDeviceInfo audioDeviceInfo) {
        if (vh.a(this.a) != null) {
            vh.a(this.a).j(audioDeviceInfo);
        }
    }

    public /* synthetic */ vh$c(vh vhVar, vh$a vh_a) {
        this(vhVar);
    }
}
