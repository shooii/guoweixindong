package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity$b implements TextWatcher {
    public final /* synthetic */ LoginActivity a;

    public LoginActivity$b(LoginActivity loginActivity) {
        this.a = loginActivity;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        LoginActivity.h1(this.a, (TextUtils.isEmpty(charSequence.toString().replaceAll(" ", "")) || TextUtils.isEmpty(LoginActivity.b1(this.a).getText().toString().replaceAll(" ", ""))) ? false : true);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
