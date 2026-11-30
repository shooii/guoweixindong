package com.umeng.vt.diff;

import android.content.Context;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Channel$1 implements UMImprintChangeCallback {
    final /* synthetic */ Channel this$0;
    final /* synthetic */ Context val$context;

    public Channel$1(Channel channel, Context context) {
        this.this$0 = channel;
        this.val$context = context;
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        if ("utm-visual".equals(str)) {
            this.this$0.loadConfig(this.val$context);
        }
    }
}
