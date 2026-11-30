package com.umeng.commonsdk.framework;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMWorkDispatch$1 extends Handler {
    public UMWorkDispatch$1(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 768) {
            UMWorkDispatch.access$000(message);
            return;
        }
        if (i == 784) {
            UMWorkDispatch.access$200();
        } else if (i == 770) {
            UMWorkDispatch.access$100();
        } else {
            if (i != 771) {
                return;
            }
            UMWorkDispatch.access$000(message);
        }
    }
}
