package com.huawei.hms.common;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.Api$ApiOptions;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.BaseHmsClient$ConnectionCallbacks;
import com.huawei.hms.common.internal.BaseHmsClient$OnConnectionFailedListener;
import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.common.internal.HmsClient;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.common.internal.ResolveClientBean;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.common.internal.TaskApiCallWrapper;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.IAIDLInvoke$Stub;
import com.huawei.hms.support.api.entity.core.CommonCode$ErrorCode;
import com.huawei.hms.support.api.entity.core.CommonCode$Resolution;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsInnerClient;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.Util;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$RequestHandler<OptionsT extends Api$ApiOptions> implements BaseHmsClient$ConnectionCallbacks, BaseHmsClient$OnConnectionFailedListener {
    private final AnyClient b;
    private final HuaweiApi<OptionsT> d;
    private ResolveClientBean e;
    public final Queue<HuaweiApi$TaskApiCallbackWrapper> callbackWaitQueue = new LinkedList();
    private final Queue<HuaweiApi$TaskApiCallbackWrapper> a = new LinkedList();
    private ConnectionResult c = null;

    public HuaweiApi$RequestHandler(HuaweiApi<OptionsT> huaweiApi) {
        this.d = huaweiApi;
        this.b = huaweiApi.getClient(RequestManager.getHandler().getLooper(), this);
    }

    private void b(ConnectionResult connectionResult) {
        this.c = connectionResult;
        Iterator<HuaweiApi$TaskApiCallbackWrapper> it = this.callbackWaitQueue.iterator();
        boolean z = true;
        while (it.hasNext()) {
            TaskApiCallWrapper taskApiCallWrapperA = it.next().a();
            ResponseHeader responseHeader = new ResponseHeader(1, CommonCode$ErrorCode.CLIENT_API_INVALID, "Connection Failed:" + a(connectionResult) + "(" + connectionResult.getErrorCode() + ")");
            responseHeader.setTransactionId(taskApiCallWrapperA.getTaskApiCall().getTransactionId());
            HiAnalyticsInnerClient.reportEntryExit(this.d.getContext(), responseHeader, String.valueOf(this.d.getKitSdkVersion()));
            if (this.c.getResolution() != null && z) {
                responseHeader.setParcelable(this.c.getResolution());
                if (Util.isAvailableLibExist(this.d.getContext()) && this.c.getErrorCode() == 26) {
                    responseHeader.setResolution(CommonCode$Resolution.HAS_RESOLUTION);
                }
                z = false;
            }
            int errorCode = this.c.getErrorCode();
            if (errorCode == 30 || errorCode == 31) {
                responseHeader.setErrorCode(errorCode);
            }
            taskApiCallWrapperA.getTaskApiCall().onResponse(this.b, responseHeader, null, taskApiCallWrapperA.getTaskCompletionSource());
        }
        this.callbackWaitQueue.clear();
        this.a.clear();
        this.c = null;
        this.b.disconnect();
    }

    private void c() {
        HMSLog.i("HuaweiApi", "wait queue size = " + this.callbackWaitQueue.size());
        HMSLog.i("HuaweiApi", "run queue size = " + this.a.size());
        Iterator<HuaweiApi$TaskApiCallbackWrapper> it = this.callbackWaitQueue.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        Iterator<HuaweiApi$TaskApiCallbackWrapper> it2 = this.a.iterator();
        while (it2.hasNext()) {
            a(it2.next());
        }
        this.callbackWaitQueue.clear();
        this.a.clear();
        this.c = null;
        this.b.disconnect();
    }

    public static /* synthetic */ Queue d(HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        return huaweiApi$RequestHandler.a;
    }

    public static /* synthetic */ void e(HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        huaweiApi$RequestHandler.b();
    }

    public void a(TaskApiCallWrapper taskApiCallWrapper) {
        HMSLog.i("HuaweiApi", "sendRequest");
        HuaweiApi$TaskApiCallbackWrapper huaweiApi$TaskApiCallbackWrapperB = b(taskApiCallWrapper);
        if (HMSPackageManager.getInstance(this.d.getContext()).isUpdateHmsForThirdPartyDevice()) {
            this.b.disconnect();
        }
        int hmsVersionCode = HMSPackageManager.getInstance(HuaweiApi.a(this.d)).getHmsVersionCode();
        if (hmsVersionCode < 40000000 && hmsVersionCode > 0 && this.b.isConnected() && !HuaweiApi.b(this.d) && ((BaseHmsClient) this.b).getAdapter().getServiceAction().equals("com.huawei.hms.core.aidlservice")) {
            int requestHmsVersionCode = this.b.getRequestHmsVersionCode();
            if (requestHmsVersionCode <= taskApiCallWrapper.getTaskApiCall().getMinApkVersion()) {
                requestHmsVersionCode = taskApiCallWrapper.getTaskApiCall().getMinApkVersion();
            }
            if (requestHmsVersionCode > hmsVersionCode) {
                this.b.disconnect();
            }
        }
        if (this.b.isConnected()) {
            HMSLog.i("HuaweiApi", "isConnected:true.");
            BinderAdapter adapter = ((BaseHmsClient) this.b).getAdapter();
            adapter.updateDelayTask();
            ((HmsClient) this.b).setService(IAIDLInvoke$Stub.asInterface(adapter.getServiceBinder()));
            postMessage(huaweiApi$TaskApiCallbackWrapperB);
            return;
        }
        HMSLog.i("HuaweiApi", "isConnected:false.");
        this.callbackWaitQueue.add(huaweiApi$TaskApiCallbackWrapperB);
        ConnectionResult connectionResult = this.c;
        if (connectionResult != null && connectionResult.getErrorCode() != 0) {
            HMSLog.i("HuaweiApi", "onConnectionFailed, ErrorCode:" + this.c.getErrorCode());
            onConnectionFailed(this.c);
            return;
        }
        RequestManager.addRequestToQueue(this);
        Object obj = this.b;
        if (obj instanceof BaseHmsClient) {
            ((BaseHmsClient) obj).setInternalRequest(this);
        }
        a(taskApiCallWrapper.getTaskApiCall().getMinApkVersion(), huaweiApi$TaskApiCallbackWrapperB);
    }

    public AnyClient getClient() {
        return this.b;
    }

    @Override // com.huawei.hms.common.internal.BaseHmsClient$ConnectionCallbacks
    public void onConnected() {
        HMSLog.i("HuaweiApi", "onConnected");
        BindResolveClients.getInstance().unRegister(this.e);
        this.e = null;
        RequestManager.getHandler().post(new HuaweiApi$RequestHandler$4(this));
    }

    @Override // com.huawei.hms.common.internal.BaseHmsClient$OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult connectionResult) {
        HMSLog.i("HuaweiApi", "onConnectionFailed");
        BindResolveClients.getInstance().unRegister(this.e);
        this.e = null;
        RequestManager.getHandler().post(new HuaweiApi$RequestHandler$3(this, connectionResult));
    }

    @Override // com.huawei.hms.common.internal.BaseHmsClient$ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        HMSLog.i("HuaweiApi", "onConnectionSuspended");
        BindResolveClients.getInstance().unRegister(this.e);
        this.e = null;
        RequestManager.getHandler().post(new HuaweiApi$RequestHandler$5(this));
    }

    public void postMessage(HuaweiApi$TaskApiCallbackWrapper huaweiApi$TaskApiCallbackWrapper) {
        RequestManager.addToConnectedReqMap(huaweiApi$TaskApiCallbackWrapper.a().getTaskApiCall().getTransactionId(), this);
        this.a.add(huaweiApi$TaskApiCallbackWrapper);
        String uri = huaweiApi$TaskApiCallbackWrapper.a().getTaskApiCall().getUri();
        Context contextC = HuaweiApi.c(this.d);
        HuaweiApi<OptionsT> huaweiApi = this.d;
        String packageName = (contextC == null ? huaweiApi.getContext() : HuaweiApi.c(huaweiApi)).getPackageName();
        if (HuaweiApi.c(this.d) != null) {
            HuaweiApi<OptionsT> huaweiApi2 = this.d;
            HuaweiApi.a(huaweiApi2, HuaweiApi.c(huaweiApi2));
        }
        RequestHeader requestHeader = new RequestHeader();
        requestHeader.setSrvName(uri.split("\\.")[0]);
        requestHeader.setApiName(uri);
        requestHeader.setAppID(this.d.getAppID() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.d.getSubAppID());
        requestHeader.setPkgName(packageName);
        requestHeader.setSessionId(this.b.getSessionId());
        TaskApiCall taskApiCall = huaweiApi$TaskApiCallbackWrapper.a().getTaskApiCall();
        requestHeader.setTransactionId(a(taskApiCall.getTransactionId(), uri));
        requestHeader.setParcelable(taskApiCall.getParcelable());
        requestHeader.setKitSdkVersion(this.d.getKitSdkVersion());
        requestHeader.setApiLevel(Math.max(this.d.getApiLevel(), taskApiCall.getApiLevel()));
        this.b.post(requestHeader, taskApiCall.getRequestJson(), new HuaweiApi$RequestHandler$2(this, huaweiApi$TaskApiCallbackWrapper, requestHeader));
    }

    public static /* synthetic */ AnyClient c(HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        return huaweiApi$RequestHandler.b;
    }

    private HuaweiApi$TaskApiCallbackWrapper b(TaskApiCallWrapper taskApiCallWrapper) {
        return new HuaweiApi$TaskApiCallbackWrapper(taskApiCallWrapper, new HuaweiApi$RequestHandler$1(this, taskApiCallWrapper));
    }

    public static /* synthetic */ void b(HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        huaweiApi$RequestHandler.c();
    }

    private void b() {
        this.c = null;
        this.a.clear();
        Iterator<HuaweiApi$TaskApiCallbackWrapper> it = this.callbackWaitQueue.iterator();
        while (it.hasNext()) {
            postMessage(it.next());
        }
        this.callbackWaitQueue.clear();
    }

    public static /* synthetic */ void a(HuaweiApi$RequestHandler huaweiApi$RequestHandler, ConnectionResult connectionResult) {
        huaweiApi$RequestHandler.b(connectionResult);
    }

    public static /* synthetic */ HuaweiApi a(HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        return huaweiApi$RequestHandler.d;
    }

    private String a(String str, String str2) {
        return TextUtils.isEmpty(str) ? TransactionIdCreater.getId(this.d.getAppID(), str2) : str;
    }

    public synchronized void a(int i, HuaweiApi$TaskApiCallbackWrapper huaweiApi$TaskApiCallbackWrapper) {
        if (this.b.isConnected()) {
            HMSLog.d("HuaweiApi", "client is connected");
            return;
        }
        if (this.b.isConnecting()) {
            HMSLog.d("HuaweiApi", "client is isConnecting");
            return;
        }
        if (this.d.getActivity() != null) {
            if (this.e == null) {
                this.e = new ResolveClientBean(this.b, i);
            }
            if (BindResolveClients.getInstance().isClientRegistered(this.e)) {
                HMSLog.i("HuaweiApi", "mResolveClientBean has already register, return!");
                return;
            }
            BindResolveClients.getInstance().register(this.e);
        }
        this.b.connect(i);
    }

    public void a() {
        this.b.disconnect();
    }

    private void a(HuaweiApi$TaskApiCallbackWrapper huaweiApi$TaskApiCallbackWrapper) {
        TaskApiCallWrapper taskApiCallWrapperA = huaweiApi$TaskApiCallbackWrapper.a();
        ResponseHeader responseHeader = new ResponseHeader(1, CommonCode$ErrorCode.CLIENT_API_INVALID, "Connection Suspended");
        responseHeader.setTransactionId(taskApiCallWrapperA.getTaskApiCall().getTransactionId());
        taskApiCallWrapperA.getTaskApiCall().onResponse(this.b, responseHeader, null, taskApiCallWrapperA.getTaskCompletionSource());
    }

    private String a(ConnectionResult connectionResult) {
        if (Util.isAvailableLibExist(this.d.getContext())) {
            int errorCode = connectionResult.getErrorCode();
            if (errorCode == -1) {
                return "get update result, but has other error codes";
            }
            if (errorCode == 3) {
                return "HuaWei Mobile Service is disabled";
            }
            if (errorCode == 8) {
                return "internal error";
            }
            if (errorCode == 10) {
                return "application configuration error, please developer check configuration";
            }
            if (errorCode == 13) {
                return "update cancelled";
            }
            if (errorCode != 21) {
                switch (errorCode) {
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        return "failed to get update result";
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        return "update failed, because no activity incoming, can't pop update page";
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        return "there is already an update popup at the front desk, but it hasn't been clicked or it is not effective for a while";
                    default:
                        return "unknown errorReason";
                }
            }
            return "device is too old to be support";
        }
        int errorCode2 = connectionResult.getErrorCode();
        if (errorCode2 == -1) {
            return "get update result, but has other error codes";
        }
        if (errorCode2 != 8) {
            return errorCode2 != 10 ? "unknown errorReason" : "application configuration error, please developer check configuration";
        }
        return "internal error";
    }
}
