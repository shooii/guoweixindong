package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiRequest {
    private int handle;

    private AiRequest(int i) {
        this.handle = i;
    }

    public static AiRequest$Builder builder() {
        return new AiRequest$Builder();
    }

    public int getHandle() {
        return this.handle;
    }

    public AiRequest() {
    }

    public /* synthetic */ AiRequest(int i, AiRequest$1 aiRequest$1) {
        this(i);
    }
}
