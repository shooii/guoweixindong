package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceBindInfo implements Serializable {
    public String deviceAddress;
    public String deviceName;
    public String productImgURL;
    public int productTypeCode;

    public String getDeviceAddress() {
        return this.deviceAddress;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getProductImgURL() {
        return this.productImgURL;
    }

    public int getProductTypeCode() {
        return this.productTypeCode;
    }

    public void setDeviceAddress(String str) {
        this.deviceAddress = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setProductImgURL(String str) {
        this.productImgURL = str;
    }

    public void setProductTypeCode(int i) {
        this.productTypeCode = i;
    }
}
