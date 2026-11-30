package com.huawei.agconnect;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalBrdMnger$1 extends Handler {
    final /* synthetic */ LocalBrdMnger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalBrdMnger$1(LocalBrdMnger localBrdMnger, Looper looper) {
        super(looper);
        this.this$0 = localBrdMnger;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            LocalBrdMnger.access$000(this.this$0);
        } else {
            super.handleMessage(message);
        }
    }
}
