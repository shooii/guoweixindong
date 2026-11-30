package com.bluetrum.devicemanager.eventbus;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BluetoothConnectEvent {
    public int a = 0;
    public String b;
    public String c;

    public String getAddress() {
        return this.b;
    }

    public String getName() {
        return this.c;
    }

    public int getType() {
        return this.a;
    }

    public void setAddress(String str) {
        this.b = str;
    }

    public void setName(String str) {
        this.c = str;
    }

    public void setType(int i) {
        this.a = i;
    }
}
