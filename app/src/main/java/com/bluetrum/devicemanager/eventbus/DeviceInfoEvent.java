package com.bluetrum.devicemanager.eventbus;

import com.bluetrum.devicemanager.models.DevicePower;
import com.bluetrum.devicemanager.models.DeviceProfile;
import com.bluetrum.devicemanager.models.RemoteEqSetting;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceInfoEvent {
    public DevicePower a;
    public DeviceProfile b;
    public String c;
    public int d = -1;
    public String e = null;
    public Map f = null;
    public RemoteEqSetting g = null;
    public int h = -1;

    public String getDeviceName() {
        return this.c;
    }

    public DevicePower getDevicePower() {
        return this.a;
    }

    public DeviceProfile getDeviceProfile() {
        return this.b;
    }

    public RemoteEqSetting getEqSetting() {
        return this.g;
    }

    public Map<Integer, Integer> getKeyMap() {
        return this.f;
    }

    public int getLinkState() {
        return this.d;
    }

    public String getModelUrl() {
        return this.e;
    }

    public int getWorkMode() {
        return this.h;
    }

    public void setDeviceName(String str) {
        this.c = str;
    }

    public void setDevicePower(DevicePower devicePower) {
        this.a = devicePower;
    }

    public void setDeviceProfile(DeviceProfile deviceProfile) {
        this.b = deviceProfile;
    }

    public void setEqSetting(RemoteEqSetting remoteEqSetting) {
        this.g = remoteEqSetting;
    }

    public void setKeyMap(Map<Integer, Integer> map) {
        this.f = map;
    }

    public void setLinkState(int i) {
        this.d = i;
    }

    public void setModelUrl(String str) {
        this.e = str;
    }

    public void setWorkMode(int i) {
        this.h = i;
    }
}
