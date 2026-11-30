package defpackage;

import android.media.MediaDrm;
import android.media.MediaDrm$OnEventListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class tu1 implements MediaDrm$OnEventListener {
    public final /* synthetic */ vu1 a;
    public final /* synthetic */ va1$b b;

    public /* synthetic */ tu1(vu1 vu1Var, va1$b va1_b) {
        this.a = vu1Var;
        this.b = va1_b;
    }

    @Override // android.media.MediaDrm$OnEventListener
    public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        vu1.o(this.a, this.b, mediaDrm, bArr, i, i2, bArr2);
    }
}
