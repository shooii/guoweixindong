package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageDetailActivity$b extends ClickableSpan {
    public final /* synthetic */ String a;
    public final /* synthetic */ MessageDetailActivity b;

    public MessageDetailActivity$b(MessageDetailActivity messageDetailActivity, String str) {
        this.b = messageDetailActivity;
        this.a = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        MessageDetailActivity.M0(this.b, this.a);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
