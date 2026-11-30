package com.bluetrum.devicemanager.common;

import androidx.lifecycle.l;
import com.bluetrum.devicemanager.models.DevicePower;
import com.bluetrum.devicemanager.models.DeviceProfile;
import com.bluetrum.devicemanager.models.RemoteEqSetting;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceInfoRepository extends hb5 {
    public static DeviceInfoRepository i;
    public final f33 a = new f33();
    public final f33 b = new f33();
    public final f33 c = new f33();
    public final f33 d = new f33();
    public final f33 e = new f33();
    public final f33 f = new f33();
    public final f33 g = new f33();
    public final f33 h = new f33();

    private DeviceInfoRepository() {
    }

    public static synchronized DeviceInfoRepository getInstance() {
        DeviceInfoRepository deviceInfoRepository = i;
        if (deviceInfoRepository != null) {
            return deviceInfoRepository;
        }
        DeviceInfoRepository deviceInfoRepository2 = new DeviceInfoRepository();
        i = deviceInfoRepository2;
        return deviceInfoRepository2;
    }

    public l getDeviceName() {
        return this.c;
    }

    public l getDevicePower() {
        return this.b;
    }

    public l getDeviceProfile() {
        return this.h;
    }

    public l getEqSetting() {
        return this.f;
    }

    public l getKeyMap() {
        return this.g;
    }

    public l getLinkState() {
        return this.a;
    }

    public l getModelUrl() {
        return this.d;
    }

    public l getWorkMode() {
        return this.e;
    }

    public void reset() {
        this.b.l((Object) null);
        this.c.l((Object) null);
        this.d.l((Object) null);
        this.e.l((Object) null);
        this.f.l((Object) null);
        this.g.l((Object) null);
        this.h.l((Object) null);
        this.a.l(Boolean.FALSE);
    }

    public void updateDeviceName(String str) {
        this.c.l(str);
    }

    public void updateDevicePower(DevicePower devicePower) {
        this.b.l(devicePower);
    }

    public void updateDeviceProfile(DeviceProfile deviceProfile) {
        this.h.l(deviceProfile);
    }

    public void updateEqSetting(RemoteEqSetting remoteEqSetting) {
        this.f.l(remoteEqSetting);
    }

    public void updateKeyMap(Map<Integer, Integer> map) {
        this.g.l(map);
    }

    public void updateLinkState(Boolean bool) {
        this.a.l(bool);
    }

    public void updateModelUrl(String str) {
        this.d.l(str);
    }

    public void updateWorkMode(Integer num) {
        this.e.l(num);
    }
}
