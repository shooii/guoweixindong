package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class fo5$a extends Handler {
    public final /* synthetic */ fo5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo5$a(fo5 fo5Var, Looper looper) {
        super(looper);
        this.a = fo5Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Messenger messenger;
        Throwable th;
        Bundle data;
        try {
            data = message.getData();
            try {
                messenger = message.replyTo;
                if (data != null) {
                    try {
                        if (!data.isEmpty()) {
                            if (!this.a.r(data.getString(bv.aF))) {
                                if (message.what == 1) {
                                    dq5.p(null, 2102);
                                    yo5 yo5VarU = fo5.u("invalid handlder scode!!!#1002");
                                    ro5 ro5Var = new ro5();
                                    ro5Var.p("#1002");
                                    ro5Var.n("conitue");
                                    fo5.q(this.a, messenger, yo5VarU, yo5VarU.O(), ro5Var);
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            xp5.h(th, "ApsServiceCore", "ActionHandler handlerMessage");
                        } catch (Throwable th3) {
                            xp5.h(th3, "actionHandler", "handleMessage");
                            return;
                        }
                    }
                }
            } catch (Throwable th4) {
                messenger = null;
                th = th4;
            }
        } catch (Throwable th5) {
            messenger = null;
            th = th5;
            data = null;
        }
        int i = message.what;
        if (i == 0) {
            fo5.n(this.a, data);
            fo5.p(this.a, messenger, data);
        } else if (i != 1) {
            switch (i) {
                case 9:
                    fo5.n(this.a, data);
                    fo5.m(this.a);
                    break;
                case 10:
                    fo5.n(this.a, data);
                    this.a.i(messenger, data, "FINE_LOC", 1);
                    break;
                case 11:
                    this.a.D();
                    break;
                case 12:
                    fo5.o(this.a, messenger);
                    break;
                case 13:
                    Messenger messenger2 = message.replyTo;
                    if (messenger2 != null && fo5.A(this.a) != null && !fo5.A(this.a).contains(messenger2)) {
                        fo5.A(this.a).add(messenger2);
                        if (fo5.A(this.a).size() == 1) {
                            fo5.E(this.a);
                        }
                    }
                    break;
                case 14:
                    Messenger messenger3 = message.replyTo;
                    if (messenger3 != null && fo5.A(this.a) != null && fo5.A(this.a).contains(messenger3)) {
                        fo5.A(this.a).remove(messenger3);
                    }
                    if (fo5.A(this.a) != null && fo5.A(this.a).size() == 0) {
                        this.a.n.D();
                    }
                    break;
                case 15:
                    fo5.n(this.a, data);
                    this.a.i(messenger, data, "COARSE_LOC", 1);
                    break;
                case 16:
                    if (data != null && !data.isEmpty()) {
                        fo5.v(this.a).put(data.getString("objHash"), Boolean.TRUE);
                        this.a.B();
                    }
                    break;
                case 17:
                    if (data != null && !data.isEmpty()) {
                        fo5.v(this.a).put(data.getString("objHash"), Boolean.FALSE);
                        this.a.B();
                    }
                    break;
                case 18:
                    fo5.n(this.a, data);
                    this.a.i(messenger, data, "FINE_LOC", 12);
                    break;
                case 19:
                    fo5.n(this.a, data);
                    this.a.h(messenger, data);
                    break;
            }
        } else {
            fo5.n(this.a, data);
            fo5.z(this.a, messenger, data);
        }
        super.handleMessage(message);
    }
}
