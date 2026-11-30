package com.tencent.liteav.audio2.route;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::audio")
public class AudioDeviceProperty implements a$a {
    private static final String TAG = "AudioDeviceProperty";
    private AudioDeviceCallback mAudioDeviceCallback;
    private a mAudioEventBroadcastReceiver;
    private final AudioManager mAudioManager;
    private b mBluetoothHeadsetListener;
    private final Context mContext;
    private long mNativeAudioDeviceProperty;
    private boolean mAudioDeviceCallbackAvailable = false;
    private boolean mUseBluetoothSco = false;

    public AudioDeviceProperty(long j) {
        this.mNativeAudioDeviceProperty = j;
        Context applicationContext = ContextUtils.getApplicationContext();
        this.mContext = applicationContext;
        this.mAudioManager = (AudioManager) applicationContext.getSystemService("audio");
    }

    public static /* synthetic */ boolean access$002(AudioDeviceProperty audioDeviceProperty, boolean z) {
        audioDeviceProperty.mAudioDeviceCallbackAvailable = z;
        return z;
    }

    public static /* synthetic */ long access$100(AudioDeviceProperty audioDeviceProperty) {
        return audioDeviceProperty.mNativeAudioDeviceProperty;
    }

    public static /* synthetic */ void access$200(long j, boolean z) {
        nativeNotifyBluetoothConnectionChangedFromJava(j, z);
    }

    public static /* synthetic */ void access$300(long j, String str, boolean z) {
        nativeNotifyUsbConnectionChangedFromJava(j, str, z);
    }

    public static /* synthetic */ void access$400(long j, boolean z) {
        nativeNotifyWiredHeadsetConnectionChangedFromJava(j, z);
    }

    private void buildAudioDeviceCallback() {
        if (this.mAudioDeviceCallback != null) {
            return;
        }
        this.mAudioDeviceCallback = new AudioDeviceProperty$1(this);
    }

    private boolean isCommunicationDeviceConnected(Set<Integer> set) {
        try {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) AudioManager.class.getMethod("getCommunicationDevice", null).invoke(this.mAudioManager, null);
            if (audioDeviceInfo == null) {
                return false;
            }
            return set.contains(Integer.valueOf(audioDeviceInfo.getType()));
        } catch (Throwable th) {
            Log.i(TAG, "get communication device failed. ".concat(String.valueOf(th)), new Object[0]);
            return false;
        }
    }

    private boolean isSpeakerphoneOnLegacy() {
        try {
            return this.mAudioManager.isSpeakerphoneOn();
        } catch (Throwable th) {
            Log.i(TAG, "isSpeakerphoneOn exception " + th.getMessage(), new Object[0]);
            return false;
        }
    }

    public static boolean isUsbHeadsetDevice(UsbDevice usbDevice) {
        if (usbDevice == null) {
            return false;
        }
        for (int i = 0; i < usbDevice.getInterfaceCount(); i++) {
            try {
                if (usbDevice.getInterface(i).getInterfaceClass() == 1) {
                    return true;
                }
            } catch (Throwable th) {
                Log.e(TAG, "Get interface exception " + th.getMessage(), new Object[0]);
            }
        }
        return false;
    }

    private boolean isWiredHeadsetOnLegacy() {
        return !isSpeakerphoneOnLegacy();
    }

    private static native void nativeNotifyBluetoothConnectionChangedFromJava(long j, boolean z);

    private static native void nativeNotifyBluetoothScoConnectedFromJava(long j, boolean z);

    private static native void nativeNotifySystemVolumeChangedFromJava(long j);

    private static native void nativeNotifyUsbConnectionChangedFromJava(long j, String str, boolean z);

    private static native void nativeNotifyWiredHeadsetConnectionChangedFromJava(long j, boolean z);

    private void registerAudioDeviceCallback() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            return;
        }
        if (this.mAudioDeviceCallback == null) {
            buildAudioDeviceCallback();
        }
        AudioDeviceCallback audioDeviceCallback = this.mAudioDeviceCallback;
        if (audioDeviceCallback == null) {
            return;
        }
        try {
            this.mAudioManager.registerAudioDeviceCallback(audioDeviceCallback, null);
            Log.i(TAG, "register audio device callback", new Object[0]);
        } catch (Throwable th) {
            Log.e(TAG, "registerAudioDeviceCallback exception " + th.getMessage(), new Object[0]);
        }
    }

    private void setCommunicationDevice(AudioDeviceInfo audioDeviceInfo) {
        try {
            boolean zBooleanValue = ((Boolean) AudioManager.class.getMethod("setCommunicationDevice", AudioDeviceInfo.class).invoke(this.mAudioManager, audioDeviceInfo)).booleanValue();
            if (!zBooleanValue) {
                AudioManager.class.getMethod("clearCommunicationDevice", null).invoke(this.mAudioManager, null);
            }
            Log.i(TAG, "setCommunicationDevice: " + zBooleanValue + ", type: " + audioDeviceInfo.getType() + ", product name: " + ((Object) audioDeviceInfo.getProductName()), new Object[0]);
        } catch (Throwable th) {
            Log.i(TAG, "set communication device failed. ".concat(String.valueOf(th)), new Object[0]);
        }
    }

    private void setEarphoneOnLegacy() {
        try {
            this.mAudioManager.setSpeakerphoneOn(false);
            Log.i(TAG, "setEarphoneOn ", new Object[0]);
        } catch (Throwable th) {
            Log.i(TAG, "setEarphoneOn exception " + th.getMessage(), new Object[0]);
        }
    }

    private void setSpeakerphoneOnLegacy() {
        try {
            this.mAudioManager.setSpeakerphoneOn(true);
            Log.i(TAG, "setSpeakerphoneOn", new Object[0]);
        } catch (Throwable th) {
            Log.i(TAG, "setSpeakerphoneOn exception " + th.getMessage(), new Object[0]);
        }
    }

    private void setWiredHeadsetOnLegacy() {
        try {
            this.mAudioManager.setWiredHeadsetOn(true);
            Log.i(TAG, "setWiredHeadsetOn ", new Object[0]);
        } catch (Throwable th) {
            Log.i(TAG, "setWiredHeadsetOn exception " + th.getMessage(), new Object[0]);
        }
    }

    private void unregisterAudioDeviceCallback() {
        AudioDeviceCallback audioDeviceCallback;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 23 && (audioDeviceCallback = this.mAudioDeviceCallback) != null) {
            try {
                this.mAudioManager.unregisterAudioDeviceCallback(audioDeviceCallback);
                Log.i(TAG, "unregister audio device callback", new Object[0]);
            } catch (Throwable th) {
                Log.e(TAG, "unregisterAudioDeviceCallback exception " + th.getMessage(), new Object[0]);
            }
        }
    }

    public AudioDeviceProperty$UsbAudioDeviceInfo GetUsbAudioDeviceInfo(String str) {
        AudioDeviceProperty$UsbAudioDeviceInfo audioDeviceProperty$UsbAudioDeviceInfo = new AudioDeviceProperty$UsbAudioDeviceInfo();
        try {
            UsbManager usbManager = (UsbManager) this.mContext.getSystemService("usb");
            if (usbManager != null && LiteavSystemInfo.getSystemOSVersionInt() >= 21) {
                for (UsbDevice usbDevice : usbManager.getDeviceList().values()) {
                    if (!str.contains(usbDevice.getProductName()) && !isUsbHeadsetDevice(usbDevice)) {
                    }
                    audioDeviceProperty$UsbAudioDeviceInfo.a = usbDevice.getProductName();
                    audioDeviceProperty$UsbAudioDeviceInfo.b = String.valueOf(usbDevice.getVendorId()) + usbDevice.getProductId();
                }
            }
            return audioDeviceProperty$UsbAudioDeviceInfo;
        } catch (Throwable th) {
            Log.i(TAG, "getDeviceList exception " + th.getMessage(), new Object[0]);
            return audioDeviceProperty$UsbAudioDeviceInfo;
        }
    }

    public boolean checkBluetoothPermission() {
        return b.a(this.mContext);
    }

    public void connectBluetooth() {
        try {
            if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
                this.mUseBluetoothSco = true;
                this.mAudioManager.startBluetoothSco();
                Log.i(TAG, "startBluetoothSco", new Object[0]);
            } else {
                HashSet hashSet = new HashSet();
                hashSet.add(7);
                hashSet.add(26);
                setCommunicationDevice(hashSet);
                this.mUseBluetoothSco = true;
                this.mAudioManager.startBluetoothSco();
            }
        } catch (Throwable th) {
            Log.i(TAG, "startBluetooth exception " + th.getMessage(), new Object[0]);
        }
    }

    public void disconnectBluetooth() {
        try {
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 35 && !this.mUseBluetoothSco) {
                AudioManager.class.getMethod("clearCommunicationDevice", null).invoke(this.mAudioManager, null);
                Log.i(TAG, "clearCommunicationDevice", new Object[0]);
                return;
            }
            this.mUseBluetoothSco = false;
            this.mAudioManager.stopBluetoothSco();
            Log.i(TAG, "stopBluetoothSco", new Object[0]);
        } catch (Throwable th) {
            Log.i(TAG, "stopBluetooth exception " + th.getMessage(), new Object[0]);
        }
    }

    public int getMode() {
        try {
            return this.mAudioManager.getMode();
        } catch (Throwable th) {
            Log.i(TAG, "Get mode exception " + th.getMessage(), new Object[0]);
            return 0;
        }
    }

    public int getSystemVolume() {
        try {
            int i = this.mAudioManager.getMode() == 0 ? 3 : 0;
            int streamMaxVolume = this.mAudioManager.getStreamMaxVolume(i);
            if (streamMaxVolume <= 0) {
                return -1;
            }
            return (int) ((this.mAudioManager.getStreamVolume(i) / streamMaxVolume) * 100.0f);
        } catch (Throwable th) {
            Log.e(TAG, "getStreamVolume exception " + th.getMessage(), new Object[0]);
            return -1;
        }
    }

    public boolean isBluetoothConnected() {
        try {
            if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
                Intent intentRegisterReceiver = ContextUtils.getApplicationContext().registerReceiver(null, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
                return intentRegisterReceiver != null && intentRegisterReceiver.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0) == 1;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(7);
            hashSet.add(26);
            return isCommunicationDeviceConnected(hashSet);
        } catch (Throwable th) {
            Log.i(TAG, "isBluetoothConnected exception " + th.getMessage(), new Object[0]);
            return false;
        }
    }

    public boolean isBluetoothHeadsetConnected() {
        b bVar = this.mBluetoothHeadsetListener;
        if (bVar != null) {
            return bVar.a();
        }
        Log.e(TAG, "mBluetoothHeadsetListener is null", new Object[0]);
        return false;
    }

    public boolean isBluetoothOn() {
        try {
            if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
                return this.mAudioManager.isBluetoothScoOn();
            }
            HashSet hashSet = new HashSet();
            hashSet.add(7);
            hashSet.add(26);
            return isCommunicationDeviceConnected(hashSet);
        } catch (Throwable th) {
            Log.i(TAG, "isBluetoothOn exception " + th.getMessage(), new Object[0]);
            return false;
        }
    }

    public boolean isBluetoothScoAvailable() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (AudioDeviceInfo audioDeviceInfo : this.mAudioManager.getDevices(2)) {
                arrayList.add(Integer.valueOf(audioDeviceInfo.getType()));
            }
        } catch (Throwable th) {
            Log.i(TAG, "isBluetoothScoAvailable exception " + th.getMessage(), new Object[0]);
        }
        return arrayList.isEmpty() || !arrayList.contains(8) || arrayList.contains(7);
    }

    public boolean isEarphoneOn() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
            return !isSpeakerphoneOnLegacy();
        }
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return isCommunicationDeviceConnected(hashSet);
    }

    public boolean isSpeakerphoneOn() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
            return isSpeakerphoneOnLegacy();
        }
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return isCommunicationDeviceConnected(hashSet);
    }

    public boolean isUsbHeadsetAvailable() {
        try {
            UsbManager usbManager = (UsbManager) this.mContext.getSystemService("usb");
            if (usbManager == null) {
                return false;
            }
            Iterator<UsbDevice> it = usbManager.getDeviceList().values().iterator();
            while (it.hasNext()) {
                if (isUsbHeadsetDevice(it.next())) {
                    return true;
                }
            }
        } catch (Throwable th) {
            Log.i(TAG, "getDeviceList exception " + th.getMessage(), new Object[0]);
        }
        return false;
    }

    public boolean isWiredHeadsetAvailable() {
        try {
            return this.mAudioManager.isWiredHeadsetOn();
        } catch (Throwable th) {
            Log.i(TAG, "isWiredHeadsetAvailable exception " + th.getMessage(), new Object[0]);
            return false;
        }
    }

    public boolean isWiredHeadsetOn() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
            return isWiredHeadsetOnLegacy();
        }
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        hashSet.add(22);
        hashSet.add(11);
        hashSet.add(4);
        return isCommunicationDeviceConnected(hashSet);
    }

    @Override // com.tencent.liteav.audio2.route.a$a
    public void onBluetoothConnectionChanged(boolean z) {
        if (z || !isBluetoothHeadsetConnected()) {
            nativeNotifyBluetoothConnectionChangedFromJava(this.mNativeAudioDeviceProperty, z);
        }
    }

    @Override // com.tencent.liteav.audio2.route.a$a
    public void onBluetoothScoConnected(boolean z) {
        nativeNotifyBluetoothScoConnectedFromJava(this.mNativeAudioDeviceProperty, z);
    }

    @Override // com.tencent.liteav.audio2.route.a$a
    public void onSystemVolumeChanged() {
        nativeNotifySystemVolumeChangedFromJava(this.mNativeAudioDeviceProperty);
    }

    @Override // com.tencent.liteav.audio2.route.a$a
    public void onUsbConnectionChanged(String str, boolean z) {
        if (this.mAudioDeviceCallbackAvailable) {
            return;
        }
        nativeNotifyUsbConnectionChangedFromJava(this.mNativeAudioDeviceProperty, str, z);
    }

    @Override // com.tencent.liteav.audio2.route.a$a
    public void onWiredHeadsetConnectionChanged(boolean z) {
        if (this.mAudioDeviceCallbackAvailable) {
            return;
        }
        nativeNotifyWiredHeadsetConnectionChangedFromJava(this.mNativeAudioDeviceProperty, z);
    }

    public void setBluetoothOn(boolean z) {
        try {
            if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
                this.mAudioManager.setBluetoothScoOn(z);
                Log.i(TAG, "setBluetoothScoOn ".concat(String.valueOf(z)), new Object[0]);
            }
        } catch (Throwable th) {
            Log.i(TAG, "setBluetoothOn exception " + th.getMessage(), new Object[0]);
        }
    }

    public void setEarphoneOn() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
            setEarphoneOnLegacy();
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        setCommunicationDevice(hashSet);
    }

    public void setSpeakerphoneOn() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
            setSpeakerphoneOnLegacy();
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        setCommunicationDevice(hashSet);
    }

    public void setVoip(boolean z) {
        int i = z ? 3 : 0;
        try {
            this.mAudioManager.setMode(i);
            Log.i(TAG, "setMode ".concat(String.valueOf(i)), new Object[0]);
        } catch (Throwable th) {
            Log.i(TAG, "Set mode exception " + th.getMessage(), new Object[0]);
        }
    }

    public void setWiredHeadsetOn() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 35) {
            setWiredHeadsetOnLegacy();
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        hashSet.add(4);
        hashSet.add(22);
        hashSet.add(11);
        setCommunicationDevice(hashSet);
    }

    public void start() {
        registerAudioDeviceCallback();
        a aVar = new a(this.mContext, this);
        this.mAudioEventBroadcastReceiver = aVar;
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            aVar.a.registerReceiver(aVar, intentFilter);
        } catch (Throwable unused) {
            Log.e("AudioEventBroadcastReceiver", "register broadcast exception", new Object[0]);
        }
        this.mBluetoothHeadsetListener = new b(this.mContext);
    }

    public void stop() {
        Context context;
        a aVar = this.mAudioEventBroadcastReceiver;
        if (aVar != null && (context = aVar.a) != null) {
            try {
                context.unregisterReceiver(aVar);
            } catch (Exception unused) {
            }
        }
        this.mAudioEventBroadcastReceiver = null;
        b bVar = this.mBluetoothHeadsetListener;
        if (bVar != null) {
            synchronized (bVar.c) {
                try {
                    if (bVar.a != null && bVar.b != null) {
                        bVar.b();
                        bVar.b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.mBluetoothHeadsetListener = null;
        unregisterAudioDeviceCallback();
    }

    private void setCommunicationDevice(Set<Integer> set) {
        try {
            List<AudioDeviceInfo> list = (List) AudioManager.class.getMethod("getAvailableCommunicationDevices", null).invoke(this.mAudioManager, null);
            if (list != null && !list.isEmpty()) {
                for (AudioDeviceInfo audioDeviceInfo : list) {
                    if (set.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                        setCommunicationDevice(audioDeviceInfo);
                        return;
                    }
                }
                Log.w(TAG, "not found available communication devices for " + set.toString(), new Object[0]);
            }
        } catch (Throwable th) {
            Log.i(TAG, "set communication device exception ".concat(String.valueOf(th)), new Object[0]);
        }
    }
}
