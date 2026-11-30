package com.iflytek.sparkchain.core;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiHelper$4 implements AiResponseListener {
    final /* synthetic */ AiHelper this$0;

    public AiHelper$4(AiHelper aiHelper) {
        this.this$0 = aiHelper;
    }

    @Override // com.iflytek.sparkchain.core.AiResponseListener
    public void onError(String str, int i, int i2, String str2, Object obj) {
        AiListener aiListener = (AiListener) AiHelper.access$300(this.this$0).get(str);
        if (aiListener != null) {
            aiListener.onError(i, i2, str2, obj);
        } else if (AiHelper.access$400(this.this$0) != null) {
            AiHelper.access$400(this.this$0).onError(str, i, i2, str2, obj);
        }
    }

    @Override // com.iflytek.sparkchain.core.AiResponseListener
    public void onEvent(String str, int i, int i2, List<AiResponse> list, Object obj) {
        AiListener aiListener = (AiListener) AiHelper.access$300(this.this$0).get(str);
        if (aiListener != null) {
            aiListener.onEvent(i, i2, list, obj);
        } else if (AiHelper.access$400(this.this$0) != null) {
            AiHelper.access$400(this.this$0).onEvent(str, i, i2, list, obj);
        }
    }

    @Override // com.iflytek.sparkchain.core.AiResponseListener
    public void onResult(String str, int i, List<AiResponse> list, Object obj) {
        AiListener aiListener = (AiListener) AiHelper.access$300(this.this$0).get(str);
        if (aiListener != null) {
            aiListener.onResult(i, list, obj);
        } else if (AiHelper.access$400(this.this$0) != null) {
            AiHelper.access$400(this.this$0).onResult(str, i, list, obj);
        }
    }
}
