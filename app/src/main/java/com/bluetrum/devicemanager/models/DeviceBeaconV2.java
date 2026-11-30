package com.bluetrum.devicemanager.models;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.bluetrum.utils.ParserUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DeviceBeaconV2 extends EarbudsBeacon {
    public static final int BEACON_DATA_LENGTH = 13;

    public DeviceBeaconV2(byte[] bArr) {
        super(bArr);
        byte[] bArr2 = new byte[6];
        this.byteBuffer.get(bArr2);
        for (int i = 0; i < 6; i++) {
            bArr2[i] = (byte) (bArr2[i] ^ (-83));
        }
        this.mBtAddress = BluetoothUtils.getAddressStringFromByte(bArr2);
        byte b = this.byteBuffer.get();
        this.needAuth = ParserUtils.getBitValue(b, 0) == 1;
        this.connectionState = (b >> 2) & 3;
        this.useCustomSppUuid = ParserUtils.getBitValue(b, 4) == 1;
        this.brandId = this.byteBuffer.get() | (this.byteBuffer.get() << 8) | (this.byteBuffer.get() << Command.INFO_FW_CHECKSUM);
    }
}
