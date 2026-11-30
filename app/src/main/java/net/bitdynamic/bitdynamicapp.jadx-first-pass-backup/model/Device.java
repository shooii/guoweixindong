package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import android.bluetooth.BluetoothDevice;
import java.io.Serializable;
import net.bitdynamic.bitdynamicapp.R.mipmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Device implements Serializable {
    private static final long serialVersionUID = 1;
    public String address;
    public String bleAddress;
    public BluetoothDevice bluetoothDevice;
    public int id;
    public String name;
    public int state;
    public String iconUrl = null;
    public int iconSrc = R.mipmap.V;
    public String modelUrl = null;

    public String toString() {
        return "Device{name='" + this.name + "', bleAddress='" + this.bleAddress + "', address='" + this.address + "', state='" + this.state + "', iconSrc=" + this.iconSrc + '}';
    }
}
