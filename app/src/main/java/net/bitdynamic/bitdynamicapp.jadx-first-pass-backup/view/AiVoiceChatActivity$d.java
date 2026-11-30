package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.gj2;
import defpackage.rz2.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiVoiceChatActivity$d implements rz2.a {
    public final /* synthetic */ AiVoiceChatActivity a;

    public AiVoiceChatActivity$d(AiVoiceChatActivity aiVoiceChatActivity) {
        this.a = aiVoiceChatActivity;
    }

    @Override // defpackage.rz2.a
    public void c(String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        AiVoiceChatActivity.s1(this.a, gj2.h.getName(), str);
    }

    @Override // defpackage.rz2.a
    public void b(String str) {
    }
}
