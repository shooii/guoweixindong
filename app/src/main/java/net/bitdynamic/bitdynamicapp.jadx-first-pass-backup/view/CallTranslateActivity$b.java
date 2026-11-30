package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallTranslateActivity$b extends Handler {
    public final /* synthetic */ CallTranslateActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallTranslateActivity$b(CallTranslateActivity callTranslateActivity, Looper looper) {
        super(looper);
        this.a = callTranslateActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            CallTranslateActivity.E1(this.a, false);
            CallTranslateActivity.L1(this.a);
        }
    }
}
