package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.e34.b;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$a implements e34.b {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$a(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    @Override // defpackage.e34.b
    public void a(String str, String str2) {
        InterpretationMainActivity.z1(this.a, str, false);
        DialogueModel dialogueModelN1 = InterpretationMainActivity.n1(this.a);
        InterpretationMainActivity.v1(this.a, null);
        InterpretationMainActivity.C1(this.a, dialogueModelN1, str);
    }

    @Override // defpackage.e34.b
    public void b(String str, String str2) {
        InterpretationMainActivity.z1(this.a, str, true);
    }
}
