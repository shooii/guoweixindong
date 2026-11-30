package androidx.emoji2.text;

import androidx.lifecycle.g;
import defpackage.uk2;
import defpackage.vt0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class EmojiCompatInitializer$a implements vt0 {
    public final /* synthetic */ g a;
    public final /* synthetic */ EmojiCompatInitializer b;

    public EmojiCompatInitializer$a(EmojiCompatInitializer emojiCompatInitializer, g gVar) {
        this.b = emojiCompatInitializer;
        this.a = gVar;
    }

    @Override // defpackage.vt0
    public void onResume(uk2 uk2Var) {
        this.b.e();
        this.a.c(this);
    }
}
