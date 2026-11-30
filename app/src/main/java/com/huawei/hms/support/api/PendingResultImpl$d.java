package com.huawei.hms.support.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PendingResultImpl$d<R extends Result> extends Handler {
    public PendingResultImpl$d(Looper looper) {
        super(looper);
    }

    public void a(ResultCallback<? super R> resultCallback, R r) {
        sendMessage(obtainMessage(1, new Pair(resultCallback, r)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(ResultCallback<? super R> resultCallback, R r) {
        resultCallback.onResult(r);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        Pair pair = (Pair) message.obj;
        b((ResultCallback) pair.first, (Result) pair.second);
    }
}
