package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ServerNodeActivity$a implements TextWatcher {
    public final /* synthetic */ ServerNodeActivity a;

    public ServerNodeActivity$a(ServerNodeActivity serverNodeActivity) {
        this.a = serverNodeActivity;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ServerNodeActivity.L0(this.a, charSequence.toString().trim().toUpperCase());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
