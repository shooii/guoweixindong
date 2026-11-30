package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IBinder$DeathRecipient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorEarReturnClient extends HonorAudioFeaturesKit {
    private static final String ENGINE_CLASS_NAME = "com.hihonor.android.magicx.media.audioengine.HnEarReturnServiceImpl";
    private static final String TAG = "HnAudioEngine.HnEarReturnClient";
    private Context mContext;
    private HonorFeatureKitManager mFeatureKitManager;
    private IHonorEarReturnService mHnEarReturnService;
    private boolean mIsServiceConnected = false;
    private IBinder mService = null;
    private ServiceConnection mConnection = new HonorEarReturnClient$1(this);
    private IBinder$DeathRecipient mDeathRecipient = new HonorEarReturnClient$2(this);

    public HonorEarReturnClient(Context context) {
        this.mFeatureKitManager = null;
        this.mFeatureKitManager = HonorFeatureKitManager.getInstance();
        this.mContext = context;
    }

    public static /* synthetic */ IHonorEarReturnService access$000(HonorEarReturnClient honorEarReturnClient) {
        return honorEarReturnClient.mHnEarReturnService;
    }

    public static /* synthetic */ IHonorEarReturnService access$002(HonorEarReturnClient honorEarReturnClient, IHonorEarReturnService iHonorEarReturnService) {
        honorEarReturnClient.mHnEarReturnService = iHonorEarReturnService;
        return iHonorEarReturnService;
    }

    public static /* synthetic */ boolean access$102(HonorEarReturnClient honorEarReturnClient, boolean z) {
        honorEarReturnClient.mIsServiceConnected = z;
        return z;
    }

    public static /* synthetic */ Context access$200(HonorEarReturnClient honorEarReturnClient) {
        return honorEarReturnClient.mContext;
    }

    public static /* synthetic */ boolean access$300(HonorEarReturnClient honorEarReturnClient, String str) {
        return honorEarReturnClient.serviceInit(str);
    }

    public static /* synthetic */ void access$400(HonorEarReturnClient honorEarReturnClient, IBinder iBinder) {
        honorEarReturnClient.serviceLinkToDeath(iBinder);
    }

    public static /* synthetic */ HonorFeatureKitManager access$500(HonorEarReturnClient honorEarReturnClient) {
        return honorEarReturnClient.mFeatureKitManager;
    }

    public static /* synthetic */ IBinder$DeathRecipient access$600(HonorEarReturnClient honorEarReturnClient) {
        return honorEarReturnClient.mDeathRecipient;
    }

    public static /* synthetic */ IBinder access$700(HonorEarReturnClient honorEarReturnClient) {
        return honorEarReturnClient.mService;
    }

    public static /* synthetic */ IBinder access$702(HonorEarReturnClient honorEarReturnClient, IBinder iBinder) {
        honorEarReturnClient.mService = iBinder;
        return iBinder;
    }

    private void bindService(Context context) {
        HonorLogUtils.info(TAG, "bindService");
        try {
            HonorFeatureKitManager honorFeatureKitManager = this.mFeatureKitManager;
            if (honorFeatureKitManager == null || this.mIsServiceConnected) {
                return;
            }
            honorFeatureKitManager.bindService(context, this.mConnection, ENGINE_CLASS_NAME);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "bindService,RemoteException ex : " + th.getMessage());
        }
    }

    private boolean serviceInit(String str) {
        try {
            IHonorEarReturnService iHonorEarReturnService = this.mHnEarReturnService;
            if (iHonorEarReturnService != null && this.mIsServiceConnected) {
                iHonorEarReturnService.init(str);
            }
            return true;
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "isSupported,RemoteException ex :" + th.getMessage());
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
                HonorLogUtils.error(TAG, "serviceLinkToDeath, RemoteException");
            }
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.HonorAudioFeaturesKit
    public void destroy() {
        try {
            super.destroy();
            HonorLogUtils.info(TAG, "destroy, mIsServiceConnected = " + this.mIsServiceConnected);
            if (this.mIsServiceConnected) {
                this.mIsServiceConnected = false;
                this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
            }
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "bindService,RemoteException ex : " + th.getMessage());
        }
    }

    public int enableEarReturn(boolean z) {
        HonorLogUtils.info(TAG, "enableEarReturn, enable = ".concat(String.valueOf(z)));
        try {
            IHonorEarReturnService iHonorEarReturnService = this.mHnEarReturnService;
            if (iHonorEarReturnService == null || !this.mIsServiceConnected) {
                return -2;
            }
            return iHonorEarReturnService.enableEarReturn(z);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "enableEarReturn,RemoteException ex : " + th.getMessage());
            return -2;
        }
    }

    public int getEarReturnLatency() {
        HonorLogUtils.info(TAG, "getEarReturnLatency");
        try {
            IHonorEarReturnService iHonorEarReturnService = this.mHnEarReturnService;
            if (iHonorEarReturnService == null || !this.mIsServiceConnected) {
                return -1;
            }
            return iHonorEarReturnService.getEarReturnLatency();
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "getEarReturnLatency,RemoteException ex : " + th.getMessage());
            return -1;
        }
    }

    public void initialize(Context context) {
        HonorLogUtils.info(TAG, "initialize");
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
        StringBuilder sb = new StringBuilder("isSupported, type = ");
        HonorAudioClient$ServiceType honorAudioClient$ServiceType = HonorAudioClient$ServiceType.HNAUDIO_SERVICE_EARRETURN;
        sb.append(honorAudioClient$ServiceType.getServiceType());
        HonorLogUtils.info(TAG, sb.toString());
        try {
            IHonorEarReturnService iHonorEarReturnService = this.mHnEarReturnService;
            if (iHonorEarReturnService != null && this.mIsServiceConnected) {
                return iHonorEarReturnService.isSupported(honorAudioClient$ServiceType.getServiceType());
            }
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "isSupported,RemoteException ex : " + th.getMessage());
        }
        return super.isServiceSupported();
    }

    public int setParameter(HonorEarReturnClient$ParameName honorEarReturnClient$ParameName, int i) {
        if (honorEarReturnClient$ParameName == null) {
            return 1807;
        }
        try {
            HonorLogUtils.info(TAG, "parameValue =" + i + ", parame.getParameName() =" + honorEarReturnClient$ParameName.getParameName());
            IHonorEarReturnService iHonorEarReturnService = this.mHnEarReturnService;
            if (iHonorEarReturnService == null || !this.mIsServiceConnected) {
                return -2;
            }
            return iHonorEarReturnService.setParameter(honorEarReturnClient$ParameName.getParameName(), i);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "setParameter,RemoteException ex : " + th.getMessage());
            return -2;
        }
    }
}
