package com.huawei.hms.support.api.client;

import com.huawei.hms.support.api.client.Result;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PendingResultsCreator$InstantPendingResult<R extends Result> extends EmptyPendingResult {
    public PendingResultsCreator$InstantPendingResult(R r) {
        setResult(r);
    }

    @Override // com.huawei.hms.support.api.client.EmptyPendingResult, com.huawei.hms.support.api.client.PendingResult
    public void cancel() {
        throw new IllegalStateException("cancel() is not available.");
    }

    @Override // com.huawei.hms.support.api.client.EmptyPendingResult, com.huawei.hms.support.api.client.PendingResult
    public void setResultCallback(ResultCallback resultCallback) {
        resultCallback.onResult(getResult());
    }
}
