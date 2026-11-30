package com.iflytek.sparkchain.core;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiHelper$5 implements Runnable {
    final /* synthetic */ AiHelper this$0;
    final /* synthetic */ int val$index;

    public AiHelper$5(AiHelper aiHelper, int i) {
        this.this$0 = aiHelper;
        this.val$index = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("AEE", "ttsDestroy:sid:" + this.val$index);
        this.this$0.ttsDestroy(this.val$index);
    }
}
