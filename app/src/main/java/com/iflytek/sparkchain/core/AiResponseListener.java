package com.iflytek.sparkchain.core;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface AiResponseListener {
    void onError(String str, int i, int i2, String str2, Object obj);

    void onEvent(String str, int i, int i2, List<AiResponse> list, Object obj);

    void onResult(String str, int i, List<AiResponse> list, Object obj);
}
