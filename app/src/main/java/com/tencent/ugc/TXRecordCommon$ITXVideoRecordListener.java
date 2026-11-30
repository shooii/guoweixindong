package com.tencent.ugc;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TXRecordCommon$ITXVideoRecordListener {
    void onRecordComplete(TXRecordCommon$TXRecordResult tXRecordCommon$TXRecordResult);

    void onRecordEvent(int i, Bundle bundle);

    void onRecordProgress(long j);
}
