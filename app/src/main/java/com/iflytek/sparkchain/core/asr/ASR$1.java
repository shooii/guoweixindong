package com.iflytek.sparkchain.core.asr;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ASR$1 implements Runnable {
    final /* synthetic */ ASR this$0;
    final /* synthetic */ int val$indexFinal;

    public ASR$1(ASR asr, int i) {
        this.this$0 = asr;
        this.val$indexFinal = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("AEE_ASR", "asrDestroy:index:" + ASR.access$000(this.this$0));
        ASR.access$100(this.this$0, this.val$indexFinal);
    }
}
