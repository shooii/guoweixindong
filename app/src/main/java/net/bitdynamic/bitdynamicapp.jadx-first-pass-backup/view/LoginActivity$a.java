package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity$a implements TextWatcher {
    public final /* synthetic */ LoginActivity a;

    public LoginActivity$a(LoginActivity loginActivity) {
        this.a = loginActivity;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String strReplaceAll = editable.toString().replaceAll(" ", "");
        LoginActivity.h1(this.a, (TextUtils.isEmpty(strReplaceAll) || TextUtils.isEmpty(LoginActivity.c1(this.a).getText().toString().replaceAll(" ", ""))) ? false : true);
        if (LoginActivity.d1(this.a)) {
            return;
        }
        int selectionStart = LoginActivity.b1(this.a).getSelectionStart();
        if (strReplaceAll.length() > 7) {
            String str = strReplaceAll.substring(0, 3) + " " + strReplaceAll.substring(3, 7) + " " + strReplaceAll.substring(7);
            if (editable.toString().equals(str)) {
                return;
            }
            LoginActivity.b1(this.a).removeTextChangedListener(this);
            LoginActivity.b1(this.a).setText(str);
            LoginActivity.b1(this.a).setSelection(Math.min(selectionStart + 1, str.length()));
            LoginActivity.b1(this.a).addTextChangedListener(this);
            return;
        }
        if (strReplaceAll.length() <= 3) {
            if (strReplaceAll.length() != 3 || selectionStart <= strReplaceAll.length()) {
                return;
            }
            LoginActivity.b1(this.a).removeTextChangedListener(this);
            LoginActivity.b1(this.a).setText(strReplaceAll);
            LoginActivity.b1(this.a).setSelection(selectionStart - 1);
            LoginActivity.b1(this.a).addTextChangedListener(this);
            return;
        }
        String str2 = strReplaceAll.substring(0, 3) + " " + strReplaceAll.substring(3);
        if (editable.toString().equals(str2)) {
            return;
        }
        LoginActivity.b1(this.a).removeTextChangedListener(this);
        LoginActivity.b1(this.a).setText(str2);
        LoginActivity.b1(this.a).setSelection(Math.min(selectionStart + 1, str2.length()));
        LoginActivity.b1(this.a).addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
