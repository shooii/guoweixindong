package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IBinder$DeathRecipient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAudioPlayClient extends HonorAudioFeaturesKit {
    private static final String ENGINE_CLASS_NAME = "com.hihonor.android.magicx.media.audioengine.HnAudioPlayServiceImpl";
    private static final String TAG = "HnAudioEngine.HnAudioPlayClient";
    private Context mContext;
    private HonorFeatureKitManager mFeatureKitManager;
    private IHonorAudioPlayService mHnAudioPlayService;
    private boolean mIsServiceConnected = false;
    private IBinder mService = null;
    private ServiceConnection mConnection = new HonorAudioPlayClient$1(this);
    private IBinder$DeathRecipient mDeathRecipient = new HonorAudioPlayClient$2(this);

    public HonorAudioPlayClient(Context context) {
        this.mFeatureKitManager = null;
        this.mFeatureKitManager = HonorFeatureKitManager.getInstance();
        this.mContext = context;
    }

    public static /* synthetic */ IHonorAudioPlayService access$000(HonorAudioPlayClient honorAudioPlayClient) {
        return honorAudioPlayClient.mHnAudioPlayService;
    }

    public static /* synthetic */ IHonorAudioPlayService access$002(HonorAudioPlayClient honorAudioPlayClient, IHonorAudioPlayService iHonorAudioPlayService) {
        honorAudioPlayClient.mHnAudioPlayService = iHonorAudioPlayService;
        return iHonorAudioPlayService;
    }

    public static /* synthetic */ boolean access$102(HonorAudioPlayClient honorAudioPlayClient, boolean z) {
        honorAudioPlayClient.mIsServiceConnected = z;
        return z;
    }

    public static /* synthetic */ Context access$200(HonorAudioPlayClient honorAudioPlayClient) {
        return honorAudioPlayClient.mContext;
    }

    public static /* synthetic */ void access$300(HonorAudioPlayClient honorAudioPlayClient, String str) {
        honorAudioPlayClient.serviceInit(str);
    }

    public static /* synthetic */ void access$400(HonorAudioPlayClient honorAudioPlayClient, IBinder iBinder) {
        honorAudioPlayClient.serviceLinkToDeath(iBinder);
    }

    public static /* synthetic */ HonorFeatureKitManager access$500(HonorAudioPlayClient honorAudioPlayClient) {
        return honorAudioPlayClient.mFeatureKitManager;
    }

    public static /* synthetic */ IBinder$DeathRecipient access$600(HonorAudioPlayClient honorAudioPlayClient) {
        return honorAudioPlayClient.mDeathRecipient;
    }

    public static /* synthetic */ IBinder access$700(HonorAudioPlayClient honorAudioPlayClient) {
        return honorAudioPlayClient.mService;
    }

    public static /* synthetic */ IBinder access$702(HonorAudioPlayClient honorAudioPlayClient, IBinder iBinder) {
        honorAudioPlayClient.mService = iBinder;
        return iBinder;
    }

    private void bindService(Context context) {
        HonorLogUtils.info(TAG, "bindService");
        HonorFeatureKitManager honorFeatureKitManager = this.mFeatureKitManager;
        if (honorFeatureKitManager == null || this.mIsServiceConnected) {
            return;
        }
        honorFeatureKitManager.bindService(context, this.mConnection, ENGINE_CLASS_NAME);
    }

    private void serviceInit(String str) {
        HonorLogUtils.info(TAG, "HnAudioPlayClient serviceInit");
        try {
            IHonorAudioPlayService iHonorAudioPlayService = this.mHnAudioPlayService;
            if (iHonorAudioPlayService == null || !this.mIsServiceConnected) {
                return;
            }
            iHonorAudioPlayService.init(str);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "HnAudioPlayClient isSupported,RemoteException ex :" + th.getMessage());
        }
    }

    private void serviceLinkToDeath(IBinder iBinder) {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (Throwable unused) {
                this.mFeatureKitManager.onCallBack(3003);
                HonorLogUtils.error(TAG, "serviceLinkToDeath, RemoteException");
            }
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.HonorAudioFeaturesKit
    public void destroy() {
        super.destroy();
        HonorLogUtils.info(TAG, "destroy, mIsServiceConnected = " + this.mIsServiceConnected);
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    public void enableHighSampleRatePlay(boolean z) {
        if (HonorFeatureKitManager.mMinVersion < 1000001) {
            HonorLogUtils.error(TAG, "not support high sample rate play service. The mix version is " + HonorFeatureKitManager.mMinVersion);
            this.mFeatureKitManager.onCallBack(3002);
            return;
        }
        HonorLogUtils.info(TAG, "enableHighSampleRatePlay, enable = ".concat(String.valueOf(z)));
        try {
            IHonorAudioPlayService iHonorAudioPlayService = this.mHnAudioPlayService;
            if (iHonorAudioPlayService == null || !this.mIsServiceConnected) {
                return;
            }
            iHonorAudioPlayService.enableHighSampleRatePlay(z);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "enableHighSampleRatePlay,RemoteException ex : " + th.getMessage());
        }
    }

    public void initialize(Context context) {
        if (context == null) {
            HonorLogUtils.info(TAG, "initialize, context is null");
        } else if (HonorFeatureKitManager.isAudioKitSupport(context)) {
            bindService(context);
        } else {
            this.mFeatureKitManager.onCallBack(2);
            HonorLogUtils.info(TAG, "initialize, not install AudioEngine");
        }
    }
}
