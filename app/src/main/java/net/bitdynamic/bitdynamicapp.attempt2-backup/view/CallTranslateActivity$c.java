package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.telephony.PhoneStateListener;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallTranslateActivity$c extends PhoneStateListener {
    public final /* synthetic */ CallTranslateActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallTranslateActivity$c(CallTranslateActivity callTranslateActivity, Executor executor) {
        super(executor);
        this.a = callTranslateActivity;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) {
        super.onCallStateChanged(i, str);
        CallTranslateActivity.M1(i);
    }
}
