package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.bx4.b;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$h implements bx4.b {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$h(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    @Override // defpackage.bx4.b
    public void a(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        InterpretationMainActivity interpretationMainActivity = this.a;
        if (zIsEmpty) {
            InterpretationMainActivity.z1(interpretationMainActivity, null, false);
            return;
        }
        InterpretationMainActivity.z1(interpretationMainActivity, str2, false);
        DialogueModel dialogueModelN1 = InterpretationMainActivity.n1(this.a);
        InterpretationMainActivity.v1(this.a, null);
        InterpretationMainActivity.C1(this.a, dialogueModelN1, str2);
    }

    @Override // defpackage.bx4.b
    public void b(String str, String str2) {
        InterpretationMainActivity.z1(this.a, str2, true);
    }

    @Override // defpackage.bx4.b
    public void onError(int i, String str) {
    }
}
