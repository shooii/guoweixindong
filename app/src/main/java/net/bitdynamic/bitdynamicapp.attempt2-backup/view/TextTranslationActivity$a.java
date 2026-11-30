package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.Editable;
import android.text.TextWatcher;
import defpackage.cy4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TextTranslationActivity$a implements TextWatcher {
    public final /* synthetic */ TextTranslationActivity a;

    public TextTranslationActivity$a(TextTranslationActivity textTranslationActivity) {
        this.a = textTranslationActivity;
    }

    public static /* synthetic */ void a(TextTranslationActivity$a textTranslationActivity$a, CharSequence charSequence) {
        textTranslationActivity$a.b(charSequence);
    }

    public final /* synthetic */ void b(CharSequence charSequence) {
        TextTranslationActivity.V0(this.a).setVisibility((charSequence == null || charSequence.length() == 0) ? 8 : 0);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.a.runOnUiThread(new cy4(this, charSequence));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
