package defpackage;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum h77 implements wd6 {
    FORMAT_UNKNOWN(0),
    FORMAT_CODE_128(1),
    FORMAT_CODE_39(2),
    FORMAT_CODE_93(4),
    FORMAT_CODABAR(8),
    FORMAT_DATA_MATRIX(16),
    FORMAT_EAN_13(32),
    FORMAT_EAN_8(64),
    FORMAT_ITF(bc.d),
    FORMAT_QR_CODE(bc.e),
    FORMAT_UPC_A(512),
    FORMAT_UPC_E(Encrypter.BUFFER_SIZE),
    FORMAT_PDF417(2048),
    FORMAT_AZTEC(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD);

    private final int zzp;

    h77(int i) {
        this.zzp = i;
    }

    @Override // defpackage.wd6
    public final int zza() {
        return this.zzp;
    }
}
