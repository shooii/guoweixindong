package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ng$c extends Exception {
    public final ng$a inputAudioFormat;

    public ng$c(String str, ng$a ng_a) {
        super(str + " " + ng_a);
        this.inputAudioFormat = ng_a;
    }

    public ng$c(ng$a ng_a) {
        this("Unhandled input format:", ng_a);
    }
}
