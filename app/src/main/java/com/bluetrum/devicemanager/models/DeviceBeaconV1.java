package com.bluetrum.devicemanager.models;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DeviceBeaconV1 extends EarbudsBeacon {
    public static final int BEACON_DATA_LENGTH = 13;
    protected static final int POS_CHARGING_STATUS = 7;
    protected int mCaseBatteryLevel;
    protected boolean mCaseCharging;
    protected int mLeftBatteryLevel;
    protected boolean mLeftCharging;
    protected int mRightBatteryLevel;
    protected boolean mRightCharging;

    public DeviceBeaconV1(byte[] bArr) {
        super(bArr);
        byte[] bArr2 = new byte[6];
        this.byteBuffer.get(new byte[4]);
        this.byteBuffer.get(bArr2);
        this.mBtAddress = BluetoothUtils.getAddressStringFromByte(bArr2);
    }

    public int getCaseBatteryLevel() {
        return this.mCaseBatteryLevel;
    }

    public int getLeftBatteryLevel() {
        return this.mLeftBatteryLevel;
    }

    public int getRightBatteryLevel() {
        return this.mRightBatteryLevel;
    }

    public boolean isCaseCharging() {
        return this.mCaseCharging;
    }

    public boolean isLeftChanging() {
        return this.mLeftCharging;
    }

    public boolean isRightChanging() {
        return this.mRightCharging;
    }
}
