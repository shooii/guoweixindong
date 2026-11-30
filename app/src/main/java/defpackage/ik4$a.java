package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ik4$a extends ClickableSpan {
    public final /* synthetic */ ik4$b a;

    public ik4$a(ik4$b ik4_b) {
        this.a = ik4_b;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        View$OnClickListener view$OnClickListener = this.a.c;
        if (view$OnClickListener != null) {
            view$OnClickListener.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
