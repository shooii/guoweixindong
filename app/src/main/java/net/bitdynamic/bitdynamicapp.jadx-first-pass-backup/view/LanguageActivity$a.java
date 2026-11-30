package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.Editable;
import android.text.TextWatcher;
import defpackage.fy1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LanguageActivity$a implements TextWatcher {
    public final /* synthetic */ LanguageActivity a;

    public LanguageActivity$a(LanguageActivity languageActivity) {
        this.a = languageActivity;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String upperCase = charSequence.toString().trim().toUpperCase();
        LanguageActivity.V0(this.a).setVisibility((!upperCase.equals("") || LanguageActivity.Q0(this.a) || fy1.F || LanguageActivity.S0(this.a) || LanguageActivity.T0(this.a) || LanguageActivity.R0(this.a) || LanguageActivity.U0(this.a)) ? 8 : 0);
        LanguageActivity.W0(this.a, upperCase);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
