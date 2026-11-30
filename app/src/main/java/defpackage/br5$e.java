package defpackage;

import com.iflytek.sparkchain.utils.constants.ErrorCode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum br5$e {
    SuccessCode(0),
    ShowUnknowCode(555570),
    ShowNoShowCode(555571),
    InfoUnknowCode(555572),
    InfoNotContainCode(555573),
    AgreeUnknowCode(555574),
    AgreeNotAgreeCode(555575),
    InvaildUserKeyCode(10001),
    IllegalArgument(ErrorCode.ERROR_NO_NETWORK);

    private final int j;

    br5$e(int i) {
        this.j = i;
    }

    public final int a() {
        return this.j;
    }
}
