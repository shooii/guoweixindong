package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IBinder$DeathRecipient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAdvancedRecordClient extends HonorAudioFeaturesKit {
    private static final String ENGINE_CLASS_NAME = "com.hihonor.android.magicx.media.audioengine.HnAdvancedRecordServiceImpl";
    private static final String TAG = "HnAudioService.HnAdvancedRecordClient";
    private Context mContext;
    private HonorFeatureKitManager mFeatureKitManager;
    private boolean mIsServiceConnected = false;
    private IHonorAdvancedRecordService mHnAdvancedRecordService = null;
    private IBinder mService = null;
    private final IBinder mClientBinder = new Binder();
    private ServiceConnection mConnection = new HonorAdvancedRecordClient$1(this);
    private IBinder$DeathRecipient mDeathRecipient = new HonorAdvancedRecordClient$2(this);

    public HonorAdvancedRecordClient(Context context) {
        this.mFeatureKitManager = null;
        this.mFeatureKitManager = HonorFeatureKitManager.getInstance();
        this.mContext = context;
    }

    public static /* synthetic */ IHonorAdvancedRecordService access$000(HonorAdvancedRecordClient honorAdvancedRecordClient) {
        return honorAdvancedRecordClient.mHnAdvancedRecordService;
    }

    public static /* synthetic */ IHonorAdvancedRecordService access$002(HonorAdvancedRecordClient honorAdvancedRecordClient, IHonorAdvancedRecordService iHonorAdvancedRecordService) {
        honorAdvancedRecordClient.mHnAdvancedRecordService = iHonorAdvancedRecordService;
        return iHonorAdvancedRecordService;
    }

    public static /* synthetic */ boolean access$102(HonorAdvancedRecordClient honorAdvancedRecordClient, boolean z) {
        honorAdvancedRecordClient.mIsServiceConnected = z;
        return z;
    }

    public static /* synthetic */ HonorFeatureKitManager access$200(HonorAdvancedRecordClient honorAdvancedRecordClient) {
        return honorAdvancedRecordClient.mFeatureKitManager;
    }

    public static /* synthetic */ Context access$300(HonorAdvancedRecordClient honorAdvancedRecordClient) {
        return honorAdvancedRecordClient.mContext;
    }

    public static /* synthetic */ void access$400(HonorAdvancedRecordClient honorAdvancedRecordClient, String str) {
        honorAdvancedRecordClient.serviceInit(str);
    }

    public static /* synthetic */ void access$500(HonorAdvancedRecordClient honorAdvancedRecordClient, IBinder iBinder) {
        honorAdvancedRecordClient.serviceLinkToDeath(iBinder);
    }

    public static /* synthetic */ IBinder$DeathRecipient access$600(HonorAdvancedRecordClient honorAdvancedRecordClient) {
        return honorAdvancedRecordClient.mDeathRecipient;
    }

    public static /* synthetic */ IBinder access$700(HonorAdvancedRecordClient honorAdvancedRecordClient) {
        return honorAdvancedRecordClient.mService;
    }

    public static /* synthetic */ IBinder access$702(HonorAdvancedRecordClient honorAdvancedRecordClient, IBinder iBinder) {
        honorAdvancedRecordClient.mService = iBinder;
        return iBinder;
    }

    private void bindService(Context context) {
        HonorLogUtils.info(TAG, "HnAdvancedRecordClient bindService");
        HonorFeatureKitManager honorFeatureKitManager = this.mFeatureKitManager;
        if (honorFeatureKitManager == null || this.mIsServiceConnected) {
            return;
        }
        honorFeatureKitManager.bindService(context, this.mConnection, ENGINE_CLASS_NAME);
    }

    private void serviceInit(String str) {
        HonorLogUtils.info(TAG, "HnAdvancedRecordClient serviceInit");
        try {
            IHonorAdvancedRecordService iHonorAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHonorAdvancedRecordService == null || !this.mIsServiceConnected) {
                return;
            }
            iHonorAdvancedRecordService.init(str);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "HnAdvancedRecordClient isSupported,RemoteException ex :" + th.getMessage());
        }
    }

    private void serviceLinkToDeath(IBinder iBinder) {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (Throwable unused) {
                this.mFeatureKitManager.onCallBack(2002);
                HonorLogUtils.error(TAG, "serviceLinkToDeath, RemoteException");
            }
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.HonorAudioFeaturesKit
    public void destroy() {
        super.destroy();
        HonorLogUtils.info(TAG, "destroy, HnAdvancedRecordClient mIsServiceConnected = " + this.mIsServiceConnected);
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    public boolean disableAdvancedRecord(Context context) {
        HonorLogUtils.info(TAG, "HnAdvancedRecordClient disableAdvancedRecord mIsServiceConnected=" + this.mIsServiceConnected);
        try {
            IHonorAdvancedRecordService iHonorAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHonorAdvancedRecordService == null || !this.mIsServiceConnected) {
                return false;
            }
            return iHonorAdvancedRecordService.disableAdvancedRecord();
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "disableAdvancedRecord failed, RemoteException ex : " + th.getMessage());
            return false;
        }
    }

    public boolean enableAdvancedRecord(Context context) {
        HonorLogUtils.info(TAG, "HnAdvancedRecordClient enableAdvancedRecord");
        try {
            IHonorAdvancedRecordService iHonorAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHonorAdvancedRecordService == null || !this.mIsServiceConnected) {
                return false;
            }
            return iHonorAdvancedRecordService.enableAdvancedRecord();
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "enableAdvancedRecord failed, RemoteException ex : " + th.getMessage());
            return false;
        }
    }

    public int enableRecordDenoise(boolean z, HonorAdvancedRecordClient$DenoiseMode honorAdvancedRecordClient$DenoiseMode, HonorAdvancedRecordClient$DenoiseScene honorAdvancedRecordClient$DenoiseScene, HonorAdvancedRecordClient$DenoiseLevel honorAdvancedRecordClient$DenoiseLevel) {
        if (HonorFeatureKitManager.mMinVersion < 1000001) {
            HonorLogUtils.error(TAG, "enable record denoise fail, mix version is " + HonorFeatureKitManager.mMinVersion);
            return 2004;
        }
        try {
            IHonorAdvancedRecordService iHonorAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHonorAdvancedRecordService == null || !this.mIsServiceConnected) {
                return -2;
            }
            return iHonorAdvancedRecordService.enableRecordDenoise(z, honorAdvancedRecordClient$DenoiseMode.getMode(), honorAdvancedRecordClient$DenoiseScene.getScene(), honorAdvancedRecordClient$DenoiseLevel.getLevel(), this.mClientBinder);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "enableRecordDenoise,RemoteException ex : " + th.getMessage());
            return -2;
        }
    }

    public void initialize(Context context) {
        HonorLogUtils.info(TAG, "HnAdvancedRecordClient initialize");
        if (context == null) {
            HonorLogUtils.info(TAG, "initialize, context is null");
        } else if (HonorFeatureKitManager.isAudioKitSupport(context)) {
            bindService(context);
        } else {
            this.mFeatureKitManager.onCallBack(2);
            HonorLogUtils.info(TAG, "initialize, not install AudioEngine");
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.HonorAudioFeaturesKit
    public boolean isServiceSupported() {
        StringBuilder sb = new StringBuilder("HnAdvancedRecordClient isSupported, type = ");
        HonorAudioClient$ServiceType honorAudioClient$ServiceType = HonorAudioClient$ServiceType.HNAUDIO_SERVICE_ADVANCEDRECORD;
        sb.append(honorAudioClient$ServiceType.getServiceType());
        sb.append(",mIsServiceConnected=");
        sb.append(this.mIsServiceConnected);
        HonorLogUtils.info(TAG, sb.toString());
        try {
            IHonorAdvancedRecordService iHonorAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHonorAdvancedRecordService != null && this.mIsServiceConnected) {
                return iHonorAdvancedRecordService.isSupported(honorAudioClient$ServiceType.getServiceType());
            }
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "isSupported,RemoteException ex : " + th.getMessage());
        }
        return super.isServiceSupported();
    }
}
