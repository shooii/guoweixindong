package com.huawei.hms.support.api.client;

import com.huawei.hms.common.api.OptionalPendingResult;
import com.huawei.hms.common.api.internal.OptionalPendingResultImpl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PendingResultsCreator {
    public static PendingResult<Status> discardedPendingResult() {
        return new PendingResultsCreator$DiscardedPendingResult();
    }

    public static <R extends Result> OptionalPendingResult<R> instantPendingResult(R r) {
        return new OptionalPendingResultImpl(new PendingResultsCreator$InstantPendingResult(r));
    }

    public static <R extends Result> PendingResult<R> discardedPendingResult(R r) {
        return new PendingResultsCreator$DiscardedPendingResult(r);
    }

    public static PendingResult<Status> instantPendingResult(Status status) {
        return new PendingResultsCreator$InstantPendingResult(status);
    }
}
