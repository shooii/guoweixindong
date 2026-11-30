package com.iflytek.sparkchain.core.chain.qa;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KnowBot$1 implements Runnable {
    final /* synthetic */ KnowBot this$0;
    final /* synthetic */ String val$question;
    final /* synthetic */ Object val$usrTag;

    public KnowBot$1(KnowBot knowBot, String str, Object obj) {
        this.this$0 = knowBot;
        this.val$question = str;
        this.val$usrTag = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.knowBotArun(this.val$question, this.val$usrTag);
    }
}
