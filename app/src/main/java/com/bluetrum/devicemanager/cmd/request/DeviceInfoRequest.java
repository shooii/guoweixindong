package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DeviceInfoRequest extends Request {
    public static final byte[] d = {1, 2, 3, 4, 5, 8, 21, -6};
    public byte[] c;

    public DeviceInfoRequest(byte b) {
        super((byte) 39);
        this.c = new byte[0];
        requireInfo(b);
    }

    public static DeviceInfoRequest defaultInfoRequest() {
        DeviceInfoRequest deviceInfoRequest = new DeviceInfoRequest();
        byte[] bArr = d;
        for (int i = 0; i < 8; i++) {
            deviceInfoRequest.requireInfo(bArr[i]);
        }
        return deviceInfoRequest;
    }

    public byte[] getPayload() {
        return this.c;
    }

    public DeviceInfoRequest requireAllEqSettings() {
        return requireInfo((byte) 21);
    }

    public DeviceInfoRequest requireAncGain() {
        return requireInfo((byte) 17);
    }

    public DeviceInfoRequest requireAncGainNum() {
        return requireInfo((byte) 19);
    }

    public DeviceInfoRequest requireAncMode() {
        return requireInfo((byte) 12);
    }

    public DeviceInfoRequest requireAntiWindNoise() {
        return requireInfo((byte) -16);
    }

    public DeviceInfoRequest requireAutoAnswer() {
        return requireInfo((byte) 11);
    }

    public DeviceInfoRequest requireBassStatus() {
        return requireInfo((byte) 30);
    }

    public DeviceInfoRequest requireBassValue() {
        return requireInfo((byte) 32);
    }

    public DeviceInfoRequest requireBluetoothName() {
        return requireInfo((byte) 3);
    }

    public DeviceInfoRequest requireDeviceCapabilities() {
        return requireInfo((byte) -2);
    }

    public DeviceInfoRequest requireDevicePower() {
        return requireInfo((byte) 1);
    }

    public DeviceInfoRequest requireDeviceProfile() {
        return requireInfo((byte) -6);
    }

    public DeviceInfoRequest requireDeviceVolume() {
        return requireInfo((byte) 6);
    }

    public DeviceInfoRequest requireEqSettings() {
        return requireInfo((byte) 4);
    }

    public DeviceInfoRequest requireFirmwareVersion() {
        return requireInfo((byte) 2);
    }

    public DeviceInfoRequest requireFwChecksum() {
        return requireInfo((byte) 16);
    }

    public DeviceInfoRequest requireInEarStatus() {
        return requireInfo((byte) 9);
    }

    public DeviceInfoRequest requireInfo(byte b) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = this.c;
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        byteArrayOutputStream.write(b);
        byteArrayOutputStream.write(0);
        this.c = byteArrayOutputStream.toByteArray();
        return this;
    }

    public DeviceInfoRequest requireIsTws() {
        return requireInfo(HttpConstants.CR);
    }

    public DeviceInfoRequest requireKeySettings() {
        return requireInfo((byte) 5);
    }

    public DeviceInfoRequest requireLanguageSetting() {
        return requireInfo((byte) 10);
    }

    public DeviceInfoRequest requireLedSwitch() {
        return requireInfo((byte) 15);
    }

    public DeviceInfoRequest requireMainSide() {
        return requireInfo((byte) 22);
    }

    public DeviceInfoRequest requireMaxPacketSize() {
        return requireInfo((byte) -1);
    }

    public DeviceInfoRequest requirePlayState() {
        return requireInfo((byte) 7);
    }

    public DeviceInfoRequest requireProductColor() {
        return requireInfo((byte) 23);
    }

    @Deprecated
    public DeviceInfoRequest requireSoundEffect3d() {
        return requireInfo((byte) 24);
    }

    public DeviceInfoRequest requireSpatialAudioMode() {
        return requireInfo((byte) 24);
    }

    public DeviceInfoRequest requireTransparencyGain() {
        return requireInfo((byte) 18);
    }

    public DeviceInfoRequest requireTransparencyGainNum() {
        return requireInfo((byte) 20);
    }

    public DeviceInfoRequest requireTwsConnected() {
        return requireInfo((byte) 14);
    }

    public DeviceInfoRequest requireWorkMode() {
        return requireInfo((byte) 8);
    }

    public DeviceInfoRequest() {
        super((byte) 39);
        this.c = new byte[0];
    }
}
