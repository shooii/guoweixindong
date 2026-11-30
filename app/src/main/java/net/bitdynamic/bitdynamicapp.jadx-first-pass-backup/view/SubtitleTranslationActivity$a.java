package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$a extends Handler {
    public final /* synthetic */ SubtitleTranslationActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleTranslationActivity$a(SubtitleTranslationActivity subtitleTranslationActivity, Looper looper) {
        super(looper);
        this.a = subtitleTranslationActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            SubtitleTranslationActivity.o1(this.a);
        }
    }
}
