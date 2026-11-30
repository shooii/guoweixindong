package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
import android.widget.TextView$OnEditorActionListener;
import net.bitdynamic.bitdynamicapp.view.TextTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ay4 implements TextView$OnEditorActionListener {
    public final /* synthetic */ TextTranslationActivity a;

    public /* synthetic */ ay4(TextTranslationActivity textTranslationActivity) {
        this.a = textTranslationActivity;
    }

    @Override // android.widget.TextView$OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        return TextTranslationActivity.N0(this.a, textView, i, keyEvent);
    }
}
