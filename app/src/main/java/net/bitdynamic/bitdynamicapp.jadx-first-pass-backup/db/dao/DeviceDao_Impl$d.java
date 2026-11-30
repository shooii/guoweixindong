package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import defpackage.r81;
import net.bitdynamic.bitdynamicapp.model.Device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceDao_Impl$d extends r81 {
    public final /* synthetic */ DeviceDao_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDao_Impl$d(DeviceDao_Impl deviceDao_Impl, v84 v84Var) {
        super(v84Var);
        this.d = deviceDao_Impl;
    }

    @Override // defpackage.r81
    public /* bridge */ /* synthetic */ void bind(gs4 gs4Var, Object obj) {
        c(gs4Var, (Device) obj);
    }

    public void c(gs4 gs4Var, Device device) {
        gs4Var.H(1, device.id);
        String str = device.name;
        if (str == null) {
            gs4Var.M(2);
        } else {
            gs4Var.D(2, str);
        }
        String str2 = device.bleAddress;
        if (str2 == null) {
            gs4Var.M(3);
        } else {
            gs4Var.D(3, str2);
        }
        String str3 = device.address;
        if (str3 == null) {
            gs4Var.M(4);
        } else {
            gs4Var.D(4, str3);
        }
        String str4 = device.iconUrl;
        if (str4 == null) {
            gs4Var.M(5);
        } else {
            gs4Var.D(5, str4);
        }
        String str5 = device.modelUrl;
        if (str5 == null) {
            gs4Var.M(6);
        } else {
            gs4Var.D(6, str5);
        }
        gs4Var.H(7, device.id);
    }

    public String createQuery() {
        return "UPDATE OR ABORT `device` SET `id` = ?,`name` = ?,`ble_address` = ?,`address` = ?,`icon_url` = ?,`model_url` = ? WHERE `id` = ?";
    }
}
