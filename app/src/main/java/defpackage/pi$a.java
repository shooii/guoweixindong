package defpackage;

import android.os.Handler$Callback;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class pi$a implements Handler$Callback {
    public final /* synthetic */ pi a;

    public pi$a(pi piVar) {
        this.a = piVar;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message.what != pi.a(this.a)) {
            return false;
        }
        pi.b(this.a);
        return true;
    }
}
