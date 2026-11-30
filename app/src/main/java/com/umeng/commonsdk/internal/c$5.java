package com.umeng.commonsdk.internal;

import com.umeng.commonsdk.UMConfigureImpl;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.utils.onMessageSendListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$5 implements onMessageSendListener {
    final /* synthetic */ c a;

    public c$5(c cVar) {
        this.a = cVar;
    }

    @Override // com.umeng.commonsdk.utils.onMessageSendListener
    public void onMessageSend() {
        if (c.a(this.a) != null) {
            UMWorkDispatch.sendEvent(c.a(this.a), a.x, b.a(c.a(this.a)).a(), null);
        }
        UMConfigureImpl.removeMessageSendListener(this);
    }
}
