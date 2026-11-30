package com.tencent.liteav.audio2.route;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import com.tencent.liteav.base.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AudioDeviceProperty$1 extends AudioDeviceCallback {
    final /* synthetic */ AudioDeviceProperty a;

    public AudioDeviceProperty$1(AudioDeviceProperty audioDeviceProperty) {
        this.a = audioDeviceProperty;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        if (audioDeviceInfoArr.length == 0) {
            return;
        }
        Log.i("AudioDeviceProperty", "add device size " + audioDeviceInfoArr.length, new Object[0]);
        AudioDeviceProperty.access$002(this.a, true);
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            Log.i("AudioDeviceProperty", "added device type is " + audioDeviceInfo.getType() + " sink: " + audioDeviceInfo.isSink() + " product name: " + ((Object) audioDeviceInfo.getProductName()), new Object[0]);
            if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 26) {
                AudioDeviceProperty.access$200(AudioDeviceProperty.access$100(this.a), true);
            } else if (audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 12 || audioDeviceInfo.getType() == 22) {
                AudioDeviceProperty.access$300(AudioDeviceProperty.access$100(this.a), audioDeviceInfo.getProductName().toString(), this.a.isUsbHeadsetAvailable());
            } else if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4) {
                AudioDeviceProperty.access$400(AudioDeviceProperty.access$100(this.a), true);
            }
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        if (audioDeviceInfoArr.length == 0) {
            return;
        }
        Log.i("AudioDeviceProperty", "remove device size " + audioDeviceInfoArr.length, new Object[0]);
        int length = audioDeviceInfoArr.length;
        for (int i = 0; i < length; i++) {
            AudioDeviceInfo audioDeviceInfo = audioDeviceInfoArr[i];
            Log.i("AudioDeviceProperty", "removed device type is " + audioDeviceInfo.getType() + " sink: " + audioDeviceInfo.isSink() + " product name: " + ((Object) audioDeviceInfo.getProductName()), new Object[0]);
            if ((audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) && !this.a.isBluetoothHeadsetConnected()) {
                AudioDeviceProperty.access$200(AudioDeviceProperty.access$100(this.a), false);
            } else if (audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 12 || audioDeviceInfo.getType() == 22) {
                AudioDeviceProperty.access$300(AudioDeviceProperty.access$100(this.a), audioDeviceInfo.getProductName().toString(), this.a.isUsbHeadsetAvailable());
            } else if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4) {
                AudioDeviceProperty.access$400(AudioDeviceProperty.access$100(this.a), false);
            }
        }
    }
}
