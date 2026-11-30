package com.tencent.trtc.hardwareearmonitor.daisy;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IBinder$DeathRecipient;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DaisyAudioKit {
    private static final List<Integer> DEFAULT_FEATURE_LIST = new ArrayList(0);
    private static final String ENGINE_CLASS_NAME = "com.huawei.multimedia.audioengine.HwAudioEngineService";
    private static final String TAG = "DaisyAudioKit.DaisyAudioKit";
    private Context mContext;
    private DaisyFeatureKitManager mFeatureKitManager;
    private IDaisyAudioEngine mIHwAudioEngine = null;
    private boolean mIsServiceConnected = false;
    private IBinder mService = null;
    private ServiceConnection mConnection = new DaisyAudioKit$1(this);
    private IBinder$DeathRecipient mDeathRecipient = new DaisyAudioKit$2(this);

    public DaisyAudioKit(Context context, IDaisyAudioKitCallback iDaisyAudioKitCallback) {
        this.mContext = null;
        DaisyFeatureKitManager daisyFeatureKitManager = DaisyFeatureKitManager.getInstance();
        this.mFeatureKitManager = daisyFeatureKitManager;
        daisyFeatureKitManager.setCallBack(iDaisyAudioKitCallback);
        this.mContext = context;
    }

    public static /* synthetic */ IDaisyAudioEngine access$000(DaisyAudioKit daisyAudioKit) {
        return daisyAudioKit.mIHwAudioEngine;
    }

    public static /* synthetic */ IDaisyAudioEngine access$002(DaisyAudioKit daisyAudioKit, IDaisyAudioEngine iDaisyAudioEngine) {
        daisyAudioKit.mIHwAudioEngine = iDaisyAudioEngine;
        return iDaisyAudioEngine;
    }

    public static /* synthetic */ boolean access$102(DaisyAudioKit daisyAudioKit, boolean z) {
        daisyAudioKit.mIsServiceConnected = z;
        return z;
    }

    public static /* synthetic */ DaisyFeatureKitManager access$200(DaisyAudioKit daisyAudioKit) {
        return daisyAudioKit.mFeatureKitManager;
    }

    public static /* synthetic */ Context access$300(DaisyAudioKit daisyAudioKit) {
        return daisyAudioKit.mContext;
    }

    public static /* synthetic */ void access$400(DaisyAudioKit daisyAudioKit, String str, String str2) {
        daisyAudioKit.serviceInit(str, str2);
    }

    public static /* synthetic */ void access$500(DaisyAudioKit daisyAudioKit, IBinder iBinder) {
        daisyAudioKit.serviceLinkToDeath(iBinder);
    }

    public static /* synthetic */ IBinder$DeathRecipient access$600(DaisyAudioKit daisyAudioKit) {
        return daisyAudioKit.mDeathRecipient;
    }

    public static /* synthetic */ IBinder access$700(DaisyAudioKit daisyAudioKit) {
        return daisyAudioKit.mService;
    }

    public static /* synthetic */ IBinder access$702(DaisyAudioKit daisyAudioKit, IBinder iBinder) {
        daisyAudioKit.mService = iBinder;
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

    private void serviceInit(String str, String str2) {
        try {
            IDaisyAudioEngine iDaisyAudioEngine = this.mIHwAudioEngine;
            if (iDaisyAudioEngine == null || !this.mIsServiceConnected) {
                return;
            }
            iDaisyAudioEngine.init(str, str2);
        } catch (Throwable th) {
            LiteavLog.e(TAG, "isFeatureSupported,RemoteException ex : %s", th.getMessage());
        }
    }

    private void serviceLinkToDeath(IBinder iBinder) {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (Throwable unused) {
                this.mFeatureKitManager.onCallBack(5);
                LiteavLog.e(TAG, "serviceLinkToDeath, RemoteException");
            }
        }
    }

    public <T extends DaisyAudioFeaturesKit> T createFeature(DaisyAudioKit$FeatureType daisyAudioKit$FeatureType) {
        DaisyFeatureKitManager daisyFeatureKitManager = this.mFeatureKitManager;
        if (daisyFeatureKitManager == null || daisyAudioKit$FeatureType == null) {
            return null;
        }
        return (T) daisyFeatureKitManager.createFeatureKit(daisyAudioKit$FeatureType.getFeatureType(), this.mContext);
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

    public List<Integer> getSupportedFeatures() {
        try {
            IDaisyAudioEngine iDaisyAudioEngine = this.mIHwAudioEngine;
            if (iDaisyAudioEngine != null && this.mIsServiceConnected) {
                return iDaisyAudioEngine.getSupportedFeatures();
            }
        } catch (Throwable unused) {
            LiteavLog.e(TAG, "getSupportedFeatures, createFeature,wait bind service fail");
        }
        return DEFAULT_FEATURE_LIST;
    }

    public void initialize() {
        Context context = this.mContext;
        if (context == null) {
            this.mFeatureKitManager.onCallBack(7);
        } else if (DaisyFeatureKitManager.isAudioKitSupport(context)) {
            bindService(this.mContext);
        } else {
            this.mFeatureKitManager.onCallBack(2);
        }
    }

    public boolean isFeatureSupported(DaisyAudioKit$FeatureType daisyAudioKit$FeatureType) {
        if (daisyAudioKit$FeatureType == null) {
            return false;
        }
        try {
            IDaisyAudioEngine iDaisyAudioEngine = this.mIHwAudioEngine;
            if (iDaisyAudioEngine != null && this.mIsServiceConnected) {
                return iDaisyAudioEngine.isFeatureSupported(daisyAudioKit$FeatureType.getFeatureType());
            }
        } catch (Throwable th) {
            LiteavLog.e(TAG, "isFeatureSupported,RemoteException ex : %s", th.getMessage());
        }
        return false;
    }
}
