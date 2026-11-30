package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class cp4$a implements he4 {
    public final /* synthetic */ CharSequence a;

    public cp4$a(CharSequence charSequence) {
        this.a = charSequence;
    }

    @Override // defpackage.he4
    public Iterator iterator() {
        return new bl2(this.a);
    }
}
