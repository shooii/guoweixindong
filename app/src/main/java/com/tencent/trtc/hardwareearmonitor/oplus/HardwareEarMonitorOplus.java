package com.tencent.trtc.hardwareearmonitor.oplus;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.Messenger;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.m;
import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::extensions")
public class HardwareEarMonitorOplus {
    private static final int AUTHENTICATE_FAIL = 1002;
    private static final String AUTH_URI = "content://com.oplus.ocs.out.OpenCapabilityThirdProvider/oplus";
    private static final int KARAOKE_MESSAGE_CODE = 3000;
    private static final int KARAOKE_SUCCESS = 1000;
    private static final int ON_BIND_EXCEPTION = 1012;
    private static final int OPEN_CAPABILITY_THIRD_PROVIDER_NOT_FOUND = 1013;
    private static final String TAG = "HardwareEarMonitorOplus";
    private OplusKaraokeServiceAidlInterface mKaraokeServiceInterface;
    private long mNativeHardwareEarMonitorHandle;
    private Intent mServiceIntent;
    private Object mLock = new Object();
    private AudioManager mAudioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
    private Context mContext = ContextUtils.getApplicationContext();
    private HardwareEarMonitorOplus$KaraokeServiceConnection mConnection = new HardwareEarMonitorOplus$KaraokeServiceConnection(this);
    private m mTaskRunner = new m();

    public HardwareEarMonitorOplus(long j) {
        this.mNativeHardwareEarMonitorHandle = j;
    }

    public static /* synthetic */ Object access$000(HardwareEarMonitorOplus hardwareEarMonitorOplus) {
        return hardwareEarMonitorOplus.mLock;
    }

    public static /* synthetic */ long access$100(HardwareEarMonitorOplus hardwareEarMonitorOplus) {
        return hardwareEarMonitorOplus.mNativeHardwareEarMonitorHandle;
    }

    public static /* synthetic */ void access$200(long j, int i) {
        nativeHandleResult(j, i);
    }

    public static /* synthetic */ OplusKaraokeServiceAidlInterface access$300(HardwareEarMonitorOplus hardwareEarMonitorOplus) {
        return hardwareEarMonitorOplus.mKaraokeServiceInterface;
    }

    public static /* synthetic */ OplusKaraokeServiceAidlInterface access$302(HardwareEarMonitorOplus hardwareEarMonitorOplus, OplusKaraokeServiceAidlInterface oplusKaraokeServiceAidlInterface) {
        hardwareEarMonitorOplus.mKaraokeServiceInterface = oplusKaraokeServiceAidlInterface;
        return oplusKaraokeServiceAidlInterface;
    }

    public static HardwareEarMonitorOplus create(long j) {
        return new HardwareEarMonitorOplus(j);
    }

    private static native void nativeHandleResult(long j, int i);

    public void authCheck(String str) {
        Bundle bundleCall;
        Uri uri = Uri.parse(AUTH_URI);
        Messenger messenger = new Messenger(new HardwareEarMonitorOplus$2(this, this.mContext.getMainLooper()));
        Bundle bundle = new Bundle();
        bundle.putBinder("callback", messenger.getBinder());
        try {
            bundleCall = this.mContext.getContentResolver().call(uri, "auth", str, bundle);
        } catch (Throwable th) {
            LiteavLog.e(TAG, "component is not exist or not visible ex:" + th.getMessage());
            notifyResult(OPEN_CAPABILITY_THIRD_PROVIDER_NOT_FOUND);
            bundleCall = null;
        }
        if (bundleCall == null) {
            LiteavLog.e(TAG, "retBundle is null");
            notifyResult(OPEN_CAPABILITY_THIRD_PROVIDER_NOT_FOUND);
        }
    }

    public void bindKaraokeService(String str, String str2, String str3) {
        this.mServiceIntent = new Intent();
        LiteavLog.i(TAG, "bindKaraokeService service package name:" + str + " service name:" + str2 + " android os:" + Build$VERSION.SDK_INT + " oplus os:" + getOplusOSVersionInt());
        this.mServiceIntent.setPackage(str);
        this.mServiceIntent.setAction(str2);
        this.mConnection.setDescName(str3);
        try {
            this.mContext.bindService(this.mServiceIntent, this.mConnection, 1);
        } catch (Throwable th) {
            LiteavLog.i(TAG, "bindKaraokeService ex:" + th.getMessage());
            notifyResult(ON_BIND_EXCEPTION);
        }
    }

    public void destroy() {
        synchronized (this.mLock) {
            this.mNativeHardwareEarMonitorHandle = 0L;
        }
        try {
            this.mContext.unbindService(this.mConnection);
        } catch (Throwable th) {
            LiteavLog.i(TAG, "destroy ex:" + th.getMessage());
        }
        this.mConnection = null;
        this.mKaraokeServiceInterface = null;
    }

    public String getManifestMeta(String str) {
        try {
            return this.mContext.getPackageManager().getApplicationInfo(this.mContext.getPackageName(), bc.d).metaData.getString(str);
        } catch (Throwable th) {
            LiteavLog.i(TAG, "getManifestMeta ex:" + th.getMessage());
            return "";
        }
    }

    public int getOplusOSVersionInt() {
        try {
            Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
            return ((Integer) cls.getDeclaredMethod("getOplusOSVERSION", null).invoke(cls, null)).intValue();
        } catch (Throwable th) {
            LiteavLog.i(TAG, "getOplusOSVersionInt ex:" + th.getMessage());
            return 0;
        }
    }

    public int getUidFromPackage() {
        try {
            return this.mContext.getPackageManager().getPackageUid(this.mContext.getPackageName(), 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public void notifyResult(int i) {
        this.mTaskRunner.a(new HardwareEarMonitorOplus$1(this, i));
    }

    public void setActiveClient(String str) {
        OplusKaraokeServiceAidlInterface oplusKaraokeServiceAidlInterface = this.mKaraokeServiceInterface;
        if (oplusKaraokeServiceAidlInterface != null) {
            try {
                oplusKaraokeServiceAidlInterface.setActiveClient(str);
            } catch (Throwable th) {
                LiteavLog.i(TAG, "setActiveClient ex:" + th.getMessage());
            }
        }
    }

    public boolean setAudioParams(String str) {
        try {
            this.mAudioManager.setParameters(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean systemFeatureSupported(String str) {
        try {
            return this.mContext.getPackageManager().hasSystemFeature(str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
