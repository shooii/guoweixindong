package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiHelper$3 implements ChatListener {
    final /* synthetic */ AiHelper this$0;

    public AiHelper$3(AiHelper aiHelper) {
        this.this$0 = aiHelper;
    }

    @Override // com.iflytek.sparkchain.core.ChatListener
    public void onChatError(AIChatHandle aIChatHandle, int i, String str) {
        if (AiHelper.access$200(this.this$0) != null) {
            AiHelper.access$200(this.this$0).onChatError(aIChatHandle, i, str);
        }
        AiHelper.access$100(this.this$0).remove(aIChatHandle.getUsrContextIndex());
    }

    @Override // com.iflytek.sparkchain.core.ChatListener
    public void onChatOutput(AIChatHandle aIChatHandle, String str, String str2, String str3, int i) {
        if (AiHelper.access$200(this.this$0) != null) {
            AiHelper.access$200(this.this$0).onChatOutput(aIChatHandle, str, str2, str3, i);
        }
    }

    @Override // com.iflytek.sparkchain.core.ChatListener
    public void onChatToken(AIChatHandle aIChatHandle, int i, int i2, int i3) {
        if (AiHelper.access$200(this.this$0) != null) {
            AiHelper.access$200(this.this$0).onChatToken(aIChatHandle, i, i2, i3);
        }
        AiHelper.access$100(this.this$0).remove(aIChatHandle.getUsrContextIndex());
    }
}
