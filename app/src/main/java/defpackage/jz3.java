package defpackage;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jz3 extends jq {
    public jz3(pz4 pz4Var, long j, long j2) {
        super(new jq$b(), new jz3$b(pz4Var, null), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static /* synthetic */ int j(byte[] bArr, int i) {
        return k(bArr, i);
    }

    public static int k(byte[] bArr, int i) {
        return (bArr[i + 3] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i] & Command.INFO_MAX_PACKET_SIZE) << 24) | ((bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) << 8);
    }
}
