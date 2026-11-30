package com.tencent.liteav.audio2;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build$VERSION;
import android.telephony.TelephonyManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.ThreadUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::audio")
public class AndroidInterruptedStateListener implements d$a, e$b {
    private static final int RECORDING_CONFIGS_LIMIT = 10;
    public static final String TAG = "AndroidInterruptedStateListener";
    private static d mRecordingCallback = new d();
    private final long mNativeRecordingConfigListener;
    private volatile boolean mNeedNotify = false;
    private Object mObject = new Object();
    private e mPhoneStateManager;

    public AndroidInterruptedStateListener(long j) {
        this.mNativeRecordingConfigListener = j;
        Log.d(TAG, "new AndroidInterruptedStateListener" + hashCode(), new Object[0]);
    }

    public static /* synthetic */ void lambda$registerAudioRecordingCallback$0(AndroidInterruptedStateListener androidInterruptedStateListener) {
        e eVar = androidInterruptedStateListener.mPhoneStateManager;
        if (eVar == null) {
            eVar = new e(androidInterruptedStateListener);
            androidInterruptedStateListener.mPhoneStateManager = eVar;
        }
        if (e.b()) {
            try {
                TelephonyManager telephonyManager = eVar.a;
                if (telephonyManager != null) {
                    telephonyManager.listen(eVar, 32);
                } else {
                    Log.w("PhoneStateManager", "TelephonyManager is null, start listen phone state failed.", new Object[0]);
                }
            } catch (Throwable th) {
                Log.e("PhoneStateManager", "start listen phone state failed, " + th.getMessage(), new Object[0]);
            }
        } else if (Build$VERSION.SDK_INT >= 31) {
            try {
                if (eVar.d == null) {
                    eVar.d = Class.forName("android.media.AudioManager$OnModeChangedListener");
                }
                if (eVar.e == null) {
                    eVar.e = Proxy.newProxyInstance(eVar.d.getClassLoader(), new Class[]{eVar.d}, new e$a(eVar));
                }
                AudioManager.class.getMethod("addOnModeChangedListener", Executor.class, eVar.d).invoke(eVar.b, h.a(eVar), eVar.e);
            } catch (Throwable th2) {
                Log.e("PhoneStateManager", "add mode changed listener failed, " + th2.getMessage(), new Object[0]);
            }
        } else if (e.c != null) {
            Log.i("PhoneStateManager", "register audio playback callback.", new Object[0]);
            e.c.a = eVar;
        }
        eVar.f.a(f.a(eVar));
    }

    public static /* synthetic */ void lambda$unregisterAudioRecordingCallback$1(AndroidInterruptedStateListener androidInterruptedStateListener) {
        e eVar = androidInterruptedStateListener.mPhoneStateManager;
        if (eVar != null) {
            if (e.b()) {
                try {
                    TelephonyManager telephonyManager = eVar.a;
                    if (telephonyManager != null) {
                        telephonyManager.listen(eVar, 0);
                    }
                    eVar.g = 0;
                    return;
                } catch (Throwable th) {
                    Log.e("PhoneStateManager", "stop listen phone state failed, " + th.getMessage(), new Object[0]);
                    return;
                }
            }
            if (Build$VERSION.SDK_INT < 31) {
                e.c();
                return;
            }
            try {
                Class<?> cls = eVar.d;
                if (cls == null || eVar.e == null) {
                    return;
                }
                AudioManager.class.getMethod("removeOnModeChangedListener", cls).invoke(eVar.b, eVar.e);
            } catch (Throwable th2) {
                Log.e("PhoneStateManager", "remove mode changed listener failed, " + th2.getMessage(), new Object[0]);
            }
        }
    }

    private static native void nativeNotifyAudioRecordingConfigChangedFromJava(long j, AndroidInterruptedStateListener$RecordingConfig[] androidInterruptedStateListener$RecordingConfigArr);

    private static native void nativeNotifyInterruptedByPhoneCallFromJava(long j);

    private static native void nativeNotifyResumedByPhoneCallFromJava(long j);

    @Override // com.tencent.liteav.audio2.d$a
    public void OnRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
        if (list == null) {
            return;
        }
        int iMin = Math.min(list.size(), 10);
        AndroidInterruptedStateListener$RecordingConfig[] androidInterruptedStateListener$RecordingConfigArr = new AndroidInterruptedStateListener$RecordingConfig[iMin];
        for (int i = 0; i < iMin; i++) {
            androidInterruptedStateListener$RecordingConfigArr[i] = new AndroidInterruptedStateListener$RecordingConfig();
            AudioRecordingConfiguration audioRecordingConfiguration = list.get(i);
            androidInterruptedStateListener$RecordingConfigArr[i].a = audioRecordingConfiguration.getClientAudioSessionId();
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 29) {
                androidInterruptedStateListener$RecordingConfigArr[i].b = audioRecordingConfiguration.isClientSilenced();
            } else {
                androidInterruptedStateListener$RecordingConfigArr[i].b = false;
            }
        }
        synchronized (this.mObject) {
            try {
                if (this.mNeedNotify) {
                    nativeNotifyAudioRecordingConfigChangedFromJava(this.mNativeRecordingConfigListener, androidInterruptedStateListener$RecordingConfigArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int[] getActiveRecordingSessionIdArray() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 24) {
            return new int[0];
        }
        AudioManager audioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
        if (audioManager == null) {
            return new int[0];
        }
        try {
            List<AudioRecordingConfiguration> activeRecordingConfigurations = audioManager.getActiveRecordingConfigurations();
            ArrayList arrayList = new ArrayList();
            for (AudioRecordingConfiguration audioRecordingConfiguration : activeRecordingConfigurations) {
                if (audioRecordingConfiguration != null) {
                    arrayList.add(Integer.valueOf(audioRecordingConfiguration.getClientAudioSessionId()));
                }
            }
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Integer) arrayList.get(i)).intValue();
            }
            return iArr;
        } catch (Throwable th) {
            Log.i(TAG, "fail to get recording configurations " + th.getMessage(), new Object[0]);
            return new int[0];
        }
    }

    @Override // com.tencent.liteav.audio2.e$b
    public void onInterruptedByPhoneCall() {
        synchronized (this.mObject) {
            try {
                if (this.mNeedNotify) {
                    nativeNotifyInterruptedByPhoneCallFromJava(this.mNativeRecordingConfigListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.liteav.audio2.e$b
    public void onResumedByPhoneCall() {
        synchronized (this.mObject) {
            try {
                if (this.mNeedNotify) {
                    nativeNotifyResumedByPhoneCallFromJava(this.mNativeRecordingConfigListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void registerAudioRecordingCallback() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 24) {
            return;
        }
        d dVar = mRecordingCallback;
        if (dVar != null) {
            dVar.a = this;
        }
        ThreadUtils.getUiThreadHandler().post(a.a(this));
        this.mNeedNotify = true;
    }

    public void unregisterAudioRecordingCallback() {
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 24 && mRecordingCallback != null) {
            synchronized (this.mObject) {
                this.mNeedNotify = false;
                mRecordingCallback.a = null;
                ThreadUtils.getUiThreadHandler().post(b.a(this));
            }
        }
    }
}
