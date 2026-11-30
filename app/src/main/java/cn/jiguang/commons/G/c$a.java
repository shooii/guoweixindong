package cn.jiguang.commons.G;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile$ServiceListener;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a implements BluetoothProfile$ServiceListener {
    final /* synthetic */ c a;

    public c$a(c cVar) {
        this.a = cVar;
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        String str;
        if (i == 1) {
            c.c(this.a).set((BluetoothHeadset) bluetoothProfile);
            str = "headset profile connected";
        } else {
            if (i != 2) {
                return;
            }
            c.a(this.a).set((BluetoothA2dp) bluetoothProfile);
            str = "A2DP profile connected";
        }
        cn.jiguang.commons.w.a.a("BluetoothProfileManager", str);
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceDisconnected(int i) {
        String str;
        if (i == 1) {
            c.c(this.a).set(null);
            str = "headset profile disconnected";
        } else {
            if (i != 2) {
                return;
            }
            c.a(this.a).set(null);
            str = "A2DP profile disconnected";
        }
        cn.jiguang.commons.w.a.a("BluetoothProfileManager", str);
    }
}
