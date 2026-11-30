package com.tencent.liteav.audio2.route;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import com.huawei.hms.android.SystemUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a extends BroadcastReceiver {
    final Context a;
    private final a$a b;

    public a(Context context, a$a a_a) {
        this.a = context;
        this.b = a_a;
    }

    private static String a(int i) {
        switch (i) {
            case 10:
                return "STATE_OFF";
            case 11:
                return "STATE_TURNING_ON";
            case 12:
                return "STATE_ON";
            case 13:
                return "STATE_TURNING_OFF";
            default:
                return SystemUtils.UNKNOWN;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String productName;
        String str;
        if (intent == null || context == null) {
            Log.e("AudioEventBroadcastReceiver", "Receive intent or context is null", new Object[0]);
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        switch (action) {
            case "android.hardware.usb.action.USB_DEVICE_ATTACHED":
            case "android.hardware.usb.action.USB_DEVICE_DETACHED":
                UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                if (usbDevice != null) {
                    if (LiteavSystemInfo.getSystemOSVersionInt() >= 21) {
                        productName = usbDevice.getProductName();
                        Log.i("AudioEventBroadcastReceiver", "Usb device attached " + productName + " manufacture " + usbDevice.getManufacturerName(), new Object[0]);
                    } else {
                        productName = "";
                    }
                    if (!AudioDeviceProperty.isUsbHeadsetDevice(usbDevice)) {
                        Log.i("AudioEventBroadcastReceiver", "The attached usb device doesn't seem to support audio, ignore it", new Object[0]);
                    } else if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(intent.getAction())) {
                        this.b.onUsbConnectionChanged(productName, true);
                    } else if (!"android.hardware.usb.action.USB_DEVICE_DETACHED".equals(intent.getAction())) {
                        Log.i("AudioEventBroadcastReceiver", "Unknown action, ignore it " + intent.getAction(), new Object[0]);
                    } else {
                        this.b.onUsbConnectionChanged(productName, false);
                    }
                    break;
                }
                break;
            case "android.media.VOLUME_CHANGED_ACTION":
                a$a a_a = this.b;
                if (a_a != null) {
                    a_a.onSystemVolumeChanged();
                    break;
                }
                break;
            case "android.intent.action.HEADSET_PLUG":
                int iA = a(intent, "state", -1);
                Log.i("AudioEventBroadcastReceiver", "Receive ACTION_HEADSET_PLUG, EXTRA_STATE:".concat(String.valueOf(iA)), new Object[0]);
                if (iA == -1) {
                    Log.e("AudioEventBroadcastReceiver", "Unknown headset state, ignore...", new Object[0]);
                    break;
                } else {
                    this.b.onWiredHeadsetConnectionChanged(iA != 0);
                    break;
                }
                break;
            case "android.bluetooth.adapter.action.STATE_CHANGED":
                int iA2 = a(intent, "android.bluetooth.adapter.extra.STATE", 0);
                Log.i("AudioEventBroadcastReceiver", "Receive ACTION_STATE_CHANGED, EXTRA_STATE:" + a(iA2) + " EXTRA_PREVIOUS_STATE: " + a(a(intent, "android.bluetooth.adapter.extra.PREVIOUS_STATE", 0)), new Object[0]);
                if (iA2 == 10) {
                    this.b.onBluetoothConnectionChanged(false);
                    break;
                }
                break;
            case "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED":
                int iA3 = a(intent, "android.bluetooth.profile.extra.STATE", 10);
                if (iA3 == 12) {
                    Log.i("AudioEventBroadcastReceiver", "Receive bluetooth audio state changed to STATE_AUDIO_CONNECTED", new Object[0]);
                    this.b.onBluetoothScoConnected(true);
                    break;
                } else {
                    if (iA3 == 10) {
                        Log.i("AudioEventBroadcastReceiver", "Receive bluetooth audio state changed to STATE_AUDIO_DISCONNECTED", new Object[0]);
                        this.b.onBluetoothScoConnected(false);
                    }
                    break;
                }
                break;
            case "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED":
                int iA4 = a(intent, "android.bluetooth.profile.extra.STATE", -1);
                if (iA4 == 0) {
                    str = "STATE_DISCONNECTED";
                } else if (iA4 == 1) {
                    str = "STATE_CONNECTING";
                } else if (iA4 != 2) {
                    str = iA4 != 3 ? SystemUtils.UNKNOWN : "STATE_DISCONNECTING";
                } else {
                    str = "STATE_CONNECTED";
                }
                Log.i("AudioEventBroadcastReceiver", "Receive bluetooth headset connection state changed: %s", str);
                if (iA4 == 0) {
                    this.b.onBluetoothConnectionChanged(false);
                    break;
                } else if (iA4 == 2) {
                    this.b.onBluetoothConnectionChanged(true);
                    break;
                }
                break;
            default:
                Log.w("AudioEventBroadcastReceiver", "Ignore unknown Action:".concat(action), new Object[0]);
                break;
        }
    }

    private static int a(Intent intent, String str, int i) {
        try {
            return intent.getIntExtra(str, i);
        } catch (Exception e) {
            Log.e("AudioEventBroadcastReceiver", "getIntentIntExtra ".concat(String.valueOf(e)), new Object[0]);
            return i;
        }
    }
}
