package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class u21$a implements gs2 {
    public final is a;

    public u21$a(is isVar) {
        this.a = isVar;
    }

    @Override // defpackage.gs2
    public CharSequence a() {
        is isVar = this.a;
        if (!(isVar instanceof jp3)) {
            return null;
        }
        CharSequence charSequenceI = ((jp3) isVar).i();
        if (charSequenceI.length() == 0) {
            return null;
        }
        return charSequenceI;
    }

    @Override // defpackage.gs2
    public is b() {
        return this.a;
    }
}
