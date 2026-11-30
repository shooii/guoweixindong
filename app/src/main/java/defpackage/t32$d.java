package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class t32$d extends Handler {
    public final /* synthetic */ t32 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32$d(t32 t32Var, Looper looper) {
        super(looper);
        this.a = t32Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            Integer num = (Integer) message.obj;
            if (num.intValue() == 10) {
                t32.l3(this.a);
                return;
            }
            int iIntValue = num.intValue();
            t32 t32Var = this.a;
            if (iIntValue == 1) {
                if (t32.i3(t32Var) != null) {
                    t32.i3(this.a).A();
                }
            } else if (t32.i3(t32Var) != null) {
                t32.i3(this.a).F();
                t32.i3(this.a).k();
            }
        }
    }
}
