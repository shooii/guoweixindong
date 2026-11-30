package com.tencent.trtc.hardwareearmonitor.daisy;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IBinder$DeathRecipient;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DaisyAudioKaraokeFeatureKit extends DaisyAudioFeaturesKit {
    private static final String ENGINE_CLASS_NAME = "com.huawei.multimedia.audioengine.HwAudioKaraokeFeatureService";
    private static final String TAG = "DaisyAudioKit.DaisyAudioKaraokeFeatureKit";
    private Context mContext;
    private DaisyFeatureKitManager mFeatureKitManager;
    private IDaisyAudioKaraokeFeature mIHwAudioKaraokeFeatureAidl;
    private boolean mIsServiceConnected = false;
    private IBinder mService = null;
    private ServiceConnection mConnection = new DaisyAudioKaraokeFeatureKit$1(this);
    private IBinder$DeathRecipient mDeathRecipient = new DaisyAudioKaraokeFeatureKit$2(this);

    public DaisyAudioKaraokeFeatureKit(Context context) {
        this.mFeatureKitManager = null;
        this.mFeatureKitManager = DaisyFeatureKitManager.getInstance();
        this.mContext = context;
    }

    public static /* synthetic */ IDaisyAudioKaraokeFeature access$000(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit) {
        return daisyAudioKaraokeFeatureKit.mIHwAudioKaraokeFeatureAidl;
    }

    public static /* synthetic */ IDaisyAudioKaraokeFeature access$002(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit, IDaisyAudioKaraokeFeature iDaisyAudioKaraokeFeature) {
        daisyAudioKaraokeFeatureKit.mIHwAudioKaraokeFeatureAidl = iDaisyAudioKaraokeFeature;
        return iDaisyAudioKaraokeFeature;
    }

    public static /* synthetic */ boolean access$102(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit, boolean z) {
        daisyAudioKaraokeFeatureKit.mIsServiceConnected = z;
        return z;
    }

    public static /* synthetic */ Context access$200(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit) {
        return daisyAudioKaraokeFeatureKit.mContext;
    }

    public static /* synthetic */ boolean access$300(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit, String str) {
        return daisyAudioKaraokeFeatureKit.serviceInit(str);
    }

    public static /* synthetic */ DaisyFeatureKitManager access$400(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit) {
        return daisyAudioKaraokeFeatureKit.mFeatureKitManager;
    }

    public static /* synthetic */ void access$500(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit, IBinder iBinder) {
        daisyAudioKaraokeFeatureKit.serviceLinkToDeath(iBinder);
    }

    public static /* synthetic */ IBinder$DeathRecipient access$600(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit) {
        return daisyAudioKaraokeFeatureKit.mDeathRecipient;
    }

    public static /* synthetic */ IBinder access$700(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit) {
        return daisyAudioKaraokeFeatureKit.mService;
    }

    public static /* synthetic */ IBinder access$702(DaisyAudioKaraokeFeatureKit daisyAudioKaraokeFeatureKit, IBinder iBinder) {
        daisyAudioKaraokeFeatureKit.mService = iBinder;
        return iBinder;
    }

    private void bindService(Context context) {
        try {
            DaisyFeatureKitManager daisyFeatureKitManager = this.mFeatureKitManager;
            if (daisyFeatureKitManager == null || this.mIsServiceConnected) {
                return;
            }
            daisyFeatureKitManager.bindService(context, this.mConnection, ENGINE_CLASS_NAME);
        } catch (Throwable th) {
            LiteavLog.e(TAG, "bindService,RemoteException ex : %s", th.getMessage());
        }
    }

    private boolean serviceInit(String str) {
        try {
            IDaisyAudioKaraokeFeature iDaisyAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iDaisyAudioKaraokeFeature != null && this.mIsServiceConnected) {
                iDaisyAudioKaraokeFeature.init(str);
            }
            return true;
        } catch (Throwable th) {
            LiteavLog.e(TAG, "isFeatureSupported,RemoteException ex : %s", th.getMessage());
            return false;
        }
    }

    private void serviceLinkToDeath(IBinder iBinder) {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (Throwable unused) {
                this.mFeatureKitManager.onCallBack(1002);
                LiteavLog.e(TAG, "serviceLinkToDeath, RemoteException");
            }
        }
    }

    public void destroy() {
        try {
            if (this.mIsServiceConnected) {
                this.mIsServiceConnected = false;
                this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
            }
        } catch (Throwable th) {
            LiteavLog.e(TAG, "unbindService,RemoteException ex : %s", th.getMessage());
        }
    }

    public int enableKaraokeFeature(boolean z) {
        try {
            IDaisyAudioKaraokeFeature iDaisyAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iDaisyAudioKaraokeFeature == null || !this.mIsServiceConnected) {
                return -2;
            }
            return iDaisyAudioKaraokeFeature.enableKaraokeFeature(z);
        } catch (Throwable th) {
            LiteavLog.e(TAG, "enableKaraokeFeature,RemoteException ex : %s", th.getMessage());
            return -2;
        }
    }

    public int getKaraokeLatency() {
        try {
            IDaisyAudioKaraokeFeature iDaisyAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iDaisyAudioKaraokeFeature == null || !this.mIsServiceConnected) {
                return -1;
            }
            return iDaisyAudioKaraokeFeature.getKaraokeLatency();
        } catch (Throwable th) {
            LiteavLog.e(TAG, "getKaraokeLatency,RemoteException ex : %s", th.getMessage());
            return -1;
        }
    }

    public void initialize(Context context) {
        if (context == null) {
            return;
        }
        if (DaisyFeatureKitManager.isAudioKitSupport(context)) {
            bindService(context);
        } else {
            this.mFeatureKitManager.onCallBack(2);
        }
    }

    public boolean isKaraokeFeatureSupport() {
        try {
            IDaisyAudioKaraokeFeature iDaisyAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iDaisyAudioKaraokeFeature == null || !this.mIsServiceConnected) {
                return false;
            }
            return iDaisyAudioKaraokeFeature.isKaraokeFeatureSupport();
        } catch (Throwable th) {
            LiteavLog.e(TAG, "isFeatureSupported,RemoteException ex : %s", th.getMessage());
            return false;
        }
    }

    public int setParameter(DaisyAudioKaraokeFeatureKit$ParameName daisyAudioKaraokeFeatureKit$ParameName, int i) {
        if (daisyAudioKaraokeFeatureKit$ParameName == null) {
            return 1807;
        }
        try {
            IDaisyAudioKaraokeFeature iDaisyAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iDaisyAudioKaraokeFeature == null || !this.mIsServiceConnected) {
                return -2;
            }
            return iDaisyAudioKaraokeFeature.setParameter(daisyAudioKaraokeFeatureKit$ParameName.getParameName(), i);
        } catch (Throwable th) {
            LiteavLog.e(TAG, "setParameter,RemoteException ex : %s", th.getMessage());
            return -2;
        }
    }
}
