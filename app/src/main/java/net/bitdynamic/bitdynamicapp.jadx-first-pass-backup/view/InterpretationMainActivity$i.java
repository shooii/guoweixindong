package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zl.b;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$i implements zl.b {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$i(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    @Override // defpackage.zl.b
    public void a(String str) {
        if (InterpretationMainActivity.n1(this.a) != null) {
            DialogueModel dialogueModelN1 = InterpretationMainActivity.n1(this.a);
            InterpretationMainActivity.v1(this.a, null);
            InterpretationMainActivity.y1(this.a, dialogueModelN1, str);
        }
    }

    @Override // defpackage.zl.b
    public void b(String str) {
        InterpretationMainActivity.z1(this.a, str, false);
    }
}
