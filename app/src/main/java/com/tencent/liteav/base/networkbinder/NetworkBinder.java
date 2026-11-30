package com.tencent.liteav.base.networkbinder;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest$Builder;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav")
public class NetworkBinder {
    public static final int CELLULAR = 2;
    public static final int DEFAULT = 0;
    private static final String TAG = "NetworkBinder";
    public static final int WIFI = 1;
    private static boolean isPrint = true;
    private final Handler mHandler;
    private long mNativeNetworkBinderJni;
    private final Object mLocker = new Object();
    private boolean mIsActivatingNetwork = false;
    private boolean mIsNetworkAvailable = false;
    private int mNetworkType = 0;
    private ConnectivityManager$NetworkCallback mNetworkCallback = null;
    private final Runnable mTimeoutRunnable = new NetworkBinder$1(this);

    public NetworkBinder(long j) {
        Handler handler = null;
        try {
            this.mNativeNetworkBinderJni = j;
            handler = new Handler(Looper.getMainLooper());
        } catch (Throwable th) {
            LiteavLog.e(TAG, "NetworkBinder failed.", th);
        }
        this.mHandler = handler;
    }

    public static /* synthetic */ Object access$000(NetworkBinder networkBinder) {
        return networkBinder.mLocker;
    }

    public static /* synthetic */ boolean access$100(NetworkBinder networkBinder) {
        return networkBinder.mIsActivatingNetwork;
    }

    public static /* synthetic */ boolean access$102(NetworkBinder networkBinder, boolean z) {
        networkBinder.mIsActivatingNetwork = z;
        return z;
    }

    public static /* synthetic */ boolean access$200(NetworkBinder networkBinder) {
        return networkBinder.checkNativeValid();
    }

    public static /* synthetic */ long access$300(NetworkBinder networkBinder) {
        return networkBinder.mNativeNetworkBinderJni;
    }

    public static /* synthetic */ void access$400(long j, String str, boolean z) {
        nativeOnNetworkAvailable(j, str, z);
    }

    public static /* synthetic */ boolean access$500(NetworkBinder networkBinder) {
        return networkBinder.mIsNetworkAvailable;
    }

    public static /* synthetic */ boolean access$502(NetworkBinder networkBinder, boolean z) {
        networkBinder.mIsNetworkAvailable = z;
        return z;
    }

    public static /* synthetic */ void access$600(NetworkBinder networkBinder) {
        networkBinder.deactivateNetworkAdapter();
    }

    public static /* synthetic */ void access$700(NetworkBinder networkBinder) {
        networkBinder.cancleTimeoutRunnable();
    }

    public static boolean bindSocket(String str, int i) {
        if (str != null && !str.isEmpty() && i != -1) {
            try {
                if (!checkSystemVersionValid()) {
                    return false;
                }
                Network networkFindNetwork = findNetwork(str);
                if (networkFindNetwork == null) {
                    LiteavLog.e(TAG, "[BindSocket]:NetworkBinder bindSocket can not find network:".concat(str));
                    return false;
                }
                networkFindNetwork.bindSocket(ParcelFileDescriptor.fromFd(i).getFileDescriptor());
                LiteavLog.i(TAG, "[BindSocket]:NetworkBinder bindSocket succ, name:" + str + " socket:" + i);
                return true;
            } catch (Throwable th) {
                LiteavLog.e(TAG, "[BindSocket]:bindSocket in java encountered an exception, name:" + str + " socket:" + i, th);
            }
        }
        return false;
    }

    private void cancleTimeoutRunnable() {
        if (this.mHandler != null) {
            Log.i(TAG, "[BindSocket]:remove cancel last request network runnable", new Object[0]);
            this.mHandler.removeCallbacks(this.mTimeoutRunnable);
        }
    }

    private boolean checkNativeValid() {
        boolean z;
        synchronized (this.mLocker) {
            z = this.mNativeNetworkBinderJni != -1;
        }
        return z;
    }

    private static boolean checkSystemVersionValid() {
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 23) {
            return true;
        }
        if (isPrint) {
            LiteavLog.e(TAG, "[BindSocket]:The android version is too low and does not support network binding");
            isPrint = false;
        }
        return false;
    }

    private ConnectivityManager$NetworkCallback createNetworkCallback() {
        ConnectivityManager connectivityManager;
        synchronized (this.mLocker) {
            try {
                ConnectivityManager$NetworkCallback connectivityManager$NetworkCallback = this.mNetworkCallback;
                if (connectivityManager$NetworkCallback != null) {
                    return connectivityManager$NetworkCallback;
                }
                if (!checkSystemVersionValid() || (connectivityManager = getConnectivityManager()) == null) {
                    return null;
                }
                NetworkBinder$2 networkBinder$2 = new NetworkBinder$2(this, connectivityManager);
                synchronized (this.mLocker) {
                    this.mNetworkCallback = networkBinder$2;
                }
                return networkBinder$2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void deactivateNetworkAdapter() {
        ConnectivityManager connectivityManager;
        try {
            if (checkSystemVersionValid() && (connectivityManager = getConnectivityManager()) != null) {
                synchronized (this.mLocker) {
                    try {
                        if (this.mNetworkCallback != null) {
                            Log.i(TAG, "[BindSocket]:deactivat network adapter", new Object[0]);
                            connectivityManager.unregisterNetworkCallback(this.mNetworkCallback);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Exception unused) {
            LiteavLog.e(TAG, "[BindSocket]:deactivateNetworkAdapter in java encountered an exception");
        }
    }

    public static Network findNetwork(String str) {
        ConnectivityManager connectivityManager;
        if (!checkSystemVersionValid() || (connectivityManager = getConnectivityManager()) == null) {
            return null;
        }
        for (Network network : connectivityManager.getAllNetworks()) {
            LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
            if (linkProperties != null && linkProperties.getInterfaceName().equals(str)) {
                return network;
            }
        }
        return null;
    }

    private static ConnectivityManager getConnectivityManager() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return (ConnectivityManager) applicationContext.getSystemService("connectivity");
    }

    private static native void nativeOnNetworkAvailable(long j, String str, boolean z);

    public boolean activateNetworkAdapter(int i) {
        if (i != 1 && i != 2) {
            return false;
        }
        try {
            synchronized (this.mLocker) {
                try {
                    if (this.mIsActivatingNetwork) {
                        LiteavLog.e(TAG, "[BindSocket]:mIsActivatingNetwork is true");
                        return false;
                    }
                    this.mIsActivatingNetwork = true;
                    this.mIsNetworkAvailable = false;
                    if (this.mNetworkType != i) {
                        deactivateNetworkAdapter();
                    }
                    this.mNetworkType = i;
                    if (doActivateNetworkAdapter(i)) {
                        synchronized (this.mLocker) {
                            try {
                                Handler handler = this.mHandler;
                                if (handler != null) {
                                    handler.postDelayed(this.mTimeoutRunnable, 2000L);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return true;
                    }
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception unused) {
            LiteavLog.e(TAG, "[BindSocket]:activateNetworkAdapter in java encountered an exception, networkType:".concat(String.valueOf(i)));
        }
    }

    public void destroy() {
        try {
            synchronized (this.mLocker) {
                this.mIsActivatingNetwork = false;
                this.mIsNetworkAvailable = false;
                deactivateNetworkAdapter();
                cancleTimeoutRunnable();
                this.mNativeNetworkBinderJni = -1L;
            }
        } catch (Throwable th) {
            LiteavLog.e(TAG, "destroy failed.", th);
        }
    }

    public boolean doActivateNetworkAdapter(int i) {
        int i2;
        ConnectivityManager connectivityManager;
        ConnectivityManager$NetworkCallback connectivityManager$NetworkCallbackCreateNetworkCallback;
        if (i != 1) {
            if (i == 2) {
                i2 = 0;
            }
            return false;
        }
        i2 = 1;
        try {
            if (!checkSystemVersionValid() || (connectivityManager = getConnectivityManager()) == null || (connectivityManager$NetworkCallbackCreateNetworkCallback = createNetworkCallback()) == null) {
                return false;
            }
            connectivityManager.requestNetwork(new NetworkRequest$Builder().addCapability(12).addTransportType(i2).build(), connectivityManager$NetworkCallbackCreateNetworkCallback);
            return true;
        } catch (Exception unused) {
            LiteavLog.e(TAG, "[BindSocket]:requestNetwork in java encountered an exception, networkType:".concat(String.valueOf(i)));
        }
    }

    public void resumeDefaultNetworkAdapter() {
        try {
            this.mNetworkType = 0;
            deactivateNetworkAdapter();
        } catch (Throwable th) {
            LiteavLog.e(TAG, "resumeDefaultNetworkAdapter failed.", th);
        }
    }
}
