package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OfflineTranslationActivity$b extends Handler {
    public final /* synthetic */ OfflineTranslationActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflineTranslationActivity$b(OfflineTranslationActivity offlineTranslationActivity, Looper looper) {
        super(looper);
        this.a = offlineTranslationActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            OfflineTranslationActivity.y1(this.a);
        }
    }
}
