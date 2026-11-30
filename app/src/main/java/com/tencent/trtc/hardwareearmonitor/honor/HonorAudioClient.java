package com.tencent.trtc.hardwareearmonitor.honor;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IBinder$DeathRecipient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HonorAudioClient {
    private static final List<Integer> DEFAULT_FEATURE_LIST = new ArrayList(0);
    private static final int DEFAULT_VALUE = 0;
    private static final String ENGINE_CLASS_NAME = "com.hihonor.android.magicx.media.audioengine.HnAudioServiceImpl";
    private static final String ENGINE_PACKAGE_NAME = "com.hihonor.android.magicx.media.audioengine";
    private static final String TAG = "HnAudioEngine.HnAudioClient";
    private Context mContext;
    private HonorFeatureKitManager mFeatureKitManager;
    private IHonorAudioService mIHnAudioService = null;
    private boolean mIsServiceConnected = false;
    private IBinder mService = null;
    private List<Integer> mSupportedServiceList = new ArrayList();
    private ServiceConnection mConnection = new HonorAudioClient$1(this);
    private IBinder$DeathRecipient mDeathRecipient = new HonorAudioClient$2(this);

    public HonorAudioClient(Context context, IHonorAudioServiceCallback iHonorAudioServiceCallback) {
        HonorFeatureKitManager honorFeatureKitManager = HonorFeatureKitManager.getInstance();
        this.mFeatureKitManager = honorFeatureKitManager;
        this.mContext = null;
        honorFeatureKitManager.setCallBack(iHonorAudioServiceCallback);
        this.mContext = context;
    }

    public static /* synthetic */ IHonorAudioService access$000(HonorAudioClient honorAudioClient) {
        return honorAudioClient.mIHnAudioService;
    }

    public static /* synthetic */ IHonorAudioService access$002(HonorAudioClient honorAudioClient, IHonorAudioService iHonorAudioService) {
        honorAudioClient.mIHnAudioService = iHonorAudioService;
        return iHonorAudioService;
    }

    public static /* synthetic */ boolean access$102(HonorAudioClient honorAudioClient, boolean z) {
        honorAudioClient.mIsServiceConnected = z;
        return z;
    }

    public static /* synthetic */ HonorFeatureKitManager access$200(HonorAudioClient honorAudioClient) {
        return honorAudioClient.mFeatureKitManager;
    }

    public static /* synthetic */ Context access$300(HonorAudioClient honorAudioClient) {
        return honorAudioClient.mContext;
    }

    public static /* synthetic */ void access$400(HonorAudioClient honorAudioClient, String str, String str2) {
        honorAudioClient.serviceInit(str, str2);
    }

    public static /* synthetic */ void access$500(HonorAudioClient honorAudioClient, IBinder iBinder) {
        honorAudioClient.serviceLinkToDeath(iBinder);
    }

    public static /* synthetic */ IBinder$DeathRecipient access$600(HonorAudioClient honorAudioClient) {
        return honorAudioClient.mDeathRecipient;
    }

    public static /* synthetic */ IBinder access$700(HonorAudioClient honorAudioClient) {
        return honorAudioClient.mService;
    }

    public static /* synthetic */ IBinder access$702(HonorAudioClient honorAudioClient, IBinder iBinder) {
        honorAudioClient.mService = iBinder;
        return iBinder;
    }

    private void bindService(Context context) {
        HonorLogUtils.info(TAG, "bindService, mIsServiceConnected = " + this.mIsServiceConnected);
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

    private void filterUnsupportedService(int i) {
        if (i == 1) {
            if (HonorFeatureKitManager.mMinVersion >= 1000000) {
                this.mSupportedServiceList.add(Integer.valueOf(i));
            }
        } else if (i == 2) {
            if (HonorFeatureKitManager.mMinVersion >= 1000000) {
                this.mSupportedServiceList.add(Integer.valueOf(i));
            }
        } else if (i == 3) {
            if (HonorFeatureKitManager.mMinVersion >= 1000001) {
                this.mSupportedServiceList.add(Integer.valueOf(i));
            }
        } else if (i == 4 && HonorFeatureKitManager.mMinVersion >= 1000001) {
            this.mSupportedServiceList.add(Integer.valueOf(i));
        }
    }

    public static boolean isDeviceSupported(Context context) {
        return HonorFeatureKitManager.isAudioKitSupport(context);
    }

    private void serviceInit(String str, String str2) {
        HonorLogUtils.info(TAG, "serviceInit");
        try {
            IHonorAudioService iHonorAudioService = this.mIHnAudioService;
            if (iHonorAudioService == null || !this.mIsServiceConnected) {
                return;
            }
            iHonorAudioService.init(str, str2);
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "isFeatureSupported,RemoteException ex :" + th.getMessage());
        }
    }

    private void serviceLinkToDeath(IBinder iBinder) {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (Throwable unused) {
                this.mFeatureKitManager.onCallBack(5);
                HonorLogUtils.error(TAG, "serviceLinkToDeath, RemoteException");
            }
        }
    }

    public <T extends HonorAudioFeaturesKit> T createService(HonorAudioClient$ServiceType honorAudioClient$ServiceType) {
        if (this.mFeatureKitManager != null && honorAudioClient$ServiceType != null && this.mSupportedServiceList.contains(Integer.valueOf(honorAudioClient$ServiceType.getServiceType()))) {
            return (T) this.mFeatureKitManager.createFeatureKit(honorAudioClient$ServiceType.getServiceType(), this.mContext);
        }
        HonorLogUtils.error(TAG, "createService fail");
        return null;
    }

    public void destroy() {
        HonorLogUtils.info(TAG, "destroy, mIsServiceConnected = " + this.mIsServiceConnected);
        try {
            if (this.mIsServiceConnected) {
                this.mIsServiceConnected = false;
                this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
            }
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "unbindService,RemoteException ex : " + th.getMessage());
        }
    }

    public List<Integer> getSupportedServices() {
        try {
            IHonorAudioService iHonorAudioService = this.mIHnAudioService;
            if (iHonorAudioService != null && this.mIsServiceConnected) {
                List supportedServices = iHonorAudioService.getSupportedServices();
                if (supportedServices == null) {
                    HonorLogUtils.error(TAG, "list is null");
                    return DEFAULT_FEATURE_LIST;
                }
                this.mSupportedServiceList.clear();
                Iterator it = supportedServices.iterator();
                while (it.hasNext()) {
                    filterUnsupportedService(((Integer) it.next()).intValue());
                }
                HonorLogUtils.info(TAG, "getSupportedServices " + Arrays.toString(supportedServices.toArray()));
                return this.mSupportedServiceList;
            }
        } catch (Throwable unused) {
            HonorLogUtils.error(TAG, "getSupportedServices, createFeature,wait bind service fail");
        }
        HonorLogUtils.info(TAG, "getSupportedServices, service not bind");
        return DEFAULT_FEATURE_LIST;
    }

    public void initialize() {
        HonorLogUtils.info(TAG, "initialize");
        Context context = this.mContext;
        if (context == null) {
            HonorLogUtils.info(TAG, "mContext is null");
            this.mFeatureKitManager.onCallBack(7);
        } else if (HonorFeatureKitManager.isAudioKitSupport(context)) {
            bindService(this.mContext);
        } else {
            HonorLogUtils.info(TAG, "not install AudioKitEngine");
            this.mFeatureKitManager.onCallBack(2);
        }
    }

    public boolean isServiceSupported(HonorAudioClient$ServiceType honorAudioClient$ServiceType) {
        if (honorAudioClient$ServiceType == null) {
            return false;
        }
        HonorLogUtils.info(TAG, "isServiceSupported, type = " + honorAudioClient$ServiceType.getServiceType());
        try {
            if (this.mIHnAudioService != null && this.mIsServiceConnected && this.mSupportedServiceList.contains(Integer.valueOf(honorAudioClient$ServiceType.getServiceType()))) {
                return this.mIHnAudioService.isServiceSupported(honorAudioClient$ServiceType.getServiceType());
            }
            return false;
        } catch (Throwable th) {
            HonorLogUtils.error(TAG, "isServiceSupported,RemoteException ex : " + th.getMessage());
            return false;
        }
    }
}
