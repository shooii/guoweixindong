package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.rz2$a;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$b implements rz2$a {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$b(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    @Override // defpackage.rz2$a
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        InterpretationMainActivity.z1(this.a, str, true);
    }

    @Override // defpackage.rz2$a
    public void c(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        InterpretationMainActivity interpretationMainActivity = this.a;
        if (zIsEmpty) {
            InterpretationMainActivity.z1(interpretationMainActivity, null, false);
            return;
        }
        InterpretationMainActivity.z1(interpretationMainActivity, str, false);
        DialogueModel dialogueModelN1 = InterpretationMainActivity.n1(this.a);
        InterpretationMainActivity.v1(this.a, null);
        InterpretationMainActivity.C1(this.a, dialogueModelN1, str);
    }
}
