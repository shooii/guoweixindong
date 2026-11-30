package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class il2 extends URLSpan {
    public final xr2 a;
    public final String b;
    public final fl2 c;

    public il2(xr2 xr2Var, String str, fl2 fl2Var) {
        super(str);
        this.a = xr2Var;
        this.b = str;
        this.c = fl2Var;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.c.a(view, this.b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a.f(textPaint);
    }
}
