package com.huawei.hms.adapter;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.internal.CommonCode$BusInterceptor;
import com.huawei.hms.adapter.internal.CommonCode$MapKey;
import com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.adapter.ui.BaseResolutionAdapter;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.ResponseWrap;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant$Direction;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant$HaKey;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IntentUtil;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.PackageManagerHelper$PackageStates;
import com.huawei.hms.utils.ResolutionFlagUtil;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.sql.Timestamp;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseAdapter {
    private WeakReference<ApiClient> a;
    private WeakReference<Activity> b;
    private BaseAdapter$BaseCallBack c;
    private String d;
    private String e;
    private Parcelable f;
    private BaseAdapter$BaseCallBack g;
    private String h;
    private Context i;
    private RequestHeader j = new RequestHeader();
    private ResponseHeader k = new ResponseHeader();
    private SystemObserver l;

    public BaseAdapter(ApiClient apiClient, Activity activity) {
        this.a = new WeakReference<>(apiClient);
        this.b = new WeakReference<>(activity);
        if (activity == null) {
            HMSLog.w("BaseAdapter", "BaseAdapter constructor activity is null");
            return;
        }
        this.i = activity.getApplicationContext();
        HMSLog.i("BaseAdapter", "In constructor, activityWeakReference is " + this.b + ", activity is " + this.b.get());
    }

    private void a(Activity activity, Parcelable parcelable, CoreBaseResponse coreBaseResponse) {
        HMSLog.i("BaseAdapter", "startResolution");
        RequestHeader requestHeader = this.j;
        if (requestHeader != null) {
            b(this.i, requestHeader);
        }
        if (this.l == null) {
            g();
        }
        SystemManager.getSystemNotifier().registerObserver(this.l);
        a(coreBaseResponse);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, BaseResolutionAdapter.class.getName());
        Bundle bundle = new Bundle();
        bundle.putParcelable("resolution", parcelable);
        intentStartBridgeActivity.putExtras(bundle);
        intentStartBridgeActivity.putExtra(CommonCode$MapKey.TRANSACTION_ID, this.h);
        long time = new Timestamp(System.currentTimeMillis()).getTime();
        intentStartBridgeActivity.putExtra(CommonCode$MapKey.RESOLUTION_FLAG, time);
        ResolutionFlagUtil.getInstance().saveResolutionFlag(this.h, time);
        activity.startActivity(intentStartBridgeActivity);
    }

    private boolean b(Intent intent, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        if (!intent.hasExtra(KpmsConstant.KIT_UPDATE_RESULT)) {
            return false;
        }
        int intExtra = intent.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0);
        HMSLog.i("BaseAdapter", "kit_update_result is " + intExtra);
        if (intExtra == 1) {
            HMSLog.e("BaseAdapter", "kit update success,replay request");
            i();
        } else {
            HMSLog.e("BaseAdapter", "kit update failed");
            baseAdapter$BaseCallBack.onError(a(-10, a(intExtra)).toJson());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0035  */
    private void c(Intent intent, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        long jLongValue;
        String stringExtra = intent.getStringExtra(CommonCode$MapKey.JSON_HEADER);
        String stringExtra2 = intent.getStringExtra(CommonCode$MapKey.JSON_BODY);
        Object infoFromJsonobject = JsonUtil.getInfoFromJsonobject(stringExtra, "status_code");
        Object infoFromJsonobject2 = JsonUtil.getInfoFromJsonobject(stringExtra, "error_code");
        if (intent.hasExtra(CommonCode$MapKey.HMS_FOREGROUND_RES_UI)) {
            Object infoFromJsonobject3 = JsonUtil.getInfoFromJsonobject(intent.getStringExtra(CommonCode$MapKey.HMS_FOREGROUND_RES_UI), "uiDuration");
            if (infoFromJsonobject3 instanceof Long) {
                jLongValue = ((Long) infoFromJsonobject3).longValue();
            } else {
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        if ((infoFromJsonobject instanceof Integer) && (infoFromJsonobject2 instanceof Integer)) {
            int iIntValue = ((Integer) infoFromJsonobject).intValue();
            b(((Integer) infoFromJsonobject2).intValue());
            this.k.setStatusCode(iIntValue);
            a(this.i, this.k, jLongValue);
        } else {
            b(-8);
            a(this.i, this.k, jLongValue);
        }
        baseAdapter$BaseCallBack.onComplete(stringExtra, stringExtra2, null);
    }

    public static /* synthetic */ ResponseHeader d(BaseAdapter baseAdapter) {
        return baseAdapter.k;
    }

    public static /* synthetic */ Context e(BaseAdapter baseAdapter) {
        return baseAdapter.i;
    }

    public static /* synthetic */ Activity f(BaseAdapter baseAdapter) {
        return baseAdapter.c();
    }

    private void g() {
        this.l = new BaseAdapter$2(this);
    }

    private boolean h() {
        return new PackageManagerHelper(this.i).getPackageStates(HMSPackageManager.getInstance(this.i).getHMSPackageName()) == PackageManagerHelper$PackageStates.ENABLED;
    }

    private void i() {
        if (this.d == null || this.g == null) {
            return;
        }
        this.k = null;
        this.k = new ResponseHeader();
        baseRequest(d(), e(), f(), a());
    }

    private void j() {
        if (this.i == null) {
            HMSLog.e("BaseAdapter", "sendBroadcastAfterResolutionHms, context is null");
            return;
        }
        Intent intent = new Intent("com.huawei.hms.core.action.SESSION_INVALID");
        try {
            intent.setPackage(this.i.getPackageName());
            this.i.sendBroadcast(intent);
        } catch (IllegalArgumentException unused) {
            HMSLog.e("BaseAdapter", "IllegalArgumentException when sendBroadcastAfterResolutionHms intent.setPackage");
        }
    }

    public void baseRequest(String str, String str2, Parcelable parcelable, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        a(str, str2, parcelable, baseAdapter$BaseCallBack);
        if (this.a == null) {
            HMSLog.e("BaseAdapter", "client is null");
            baseAdapter$BaseCallBack.onError(b(-2));
            return;
        }
        this.c = baseAdapter$BaseCallBack;
        JsonUtil.jsonToEntity(str, this.j);
        CoreBaseRequest coreBaseRequest = new CoreBaseRequest();
        coreBaseRequest.setJsonObject(str2);
        coreBaseRequest.setJsonHeader(str);
        coreBaseRequest.setParcelable(parcelable);
        String apiName = this.j.getApiName();
        if (TextUtils.isEmpty(apiName)) {
            HMSLog.e("BaseAdapter", "get uri null");
            baseAdapter$BaseCallBack.onError(b(-5));
            return;
        }
        String transactionId = this.j.getTransactionId();
        this.h = transactionId;
        if (TextUtils.isEmpty(transactionId)) {
            HMSLog.e("BaseAdapter", "get transactionId null");
            baseAdapter$BaseCallBack.onError(b(-6));
            return;
        }
        HMSLog.i("BaseAdapter", "in baseRequest + uri is :" + apiName + ", transactionId is : " + this.h);
        a(this.i, this.j);
        a(this.a.get(), apiName, coreBaseRequest).setResultCallback(new BaseAdapter$BaseRequestResultCallback(this));
    }

    private String d() {
        return this.d;
    }

    private String e() {
        return this.e;
    }

    private Parcelable f() {
        return this.f;
    }

    public static /* synthetic */ boolean g(BaseAdapter baseAdapter) {
        return baseAdapter.h();
    }

    public static /* synthetic */ SystemObserver b(BaseAdapter baseAdapter) {
        return baseAdapter.l;
    }

    public static /* synthetic */ boolean b(BaseAdapter baseAdapter, Intent intent, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        return baseAdapter.a(intent, baseAdapter$BaseCallBack);
    }

    private BaseAdapter$BaseCallBack b() {
        BaseAdapter$BaseCallBack baseAdapter$BaseCallBack = this.c;
        if (baseAdapter$BaseCallBack != null) {
            return baseAdapter$BaseCallBack;
        }
        HMSLog.e("BaseAdapter", "callback null");
        return null;
    }

    private void b(Context context, RequestHeader requestHeader) {
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant$Direction.REQUEST);
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, mapFromRequestHeader);
    }

    private String b(int i) {
        c(i);
        return this.k.toJson();
    }

    private void b(String str) {
        this.e = str;
    }

    public BaseAdapter(ApiClient apiClient) {
        this.a = new WeakReference<>(apiClient);
        if (apiClient == null) {
            HMSLog.w("BaseAdapter", "BaseAdapter constructor client is null");
            return;
        }
        this.i = apiClient.getContext().getApplicationContext();
        HMSLog.i("BaseAdapter", "In constructor, WeakReference is " + this.a);
    }

    private void b(BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        this.g = baseAdapter$BaseCallBack;
    }

    public static /* synthetic */ String b(BaseAdapter baseAdapter, int i) {
        return baseAdapter.a(i);
    }

    public static /* synthetic */ String a(BaseAdapter baseAdapter, int i) {
        return baseAdapter.b(i);
    }

    public static /* synthetic */ ResponseWrap a(BaseAdapter baseAdapter, int i, String str) {
        return baseAdapter.a(i, str);
    }

    public static /* synthetic */ void a(BaseAdapter baseAdapter, Context context, ResponseHeader responseHeader, long j) {
        baseAdapter.a(context, responseHeader, j);
    }

    public static /* synthetic */ boolean a(BaseAdapter baseAdapter, Intent intent, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        return baseAdapter.b(intent, baseAdapter$BaseCallBack);
    }

    public static /* synthetic */ void a(BaseAdapter baseAdapter, Context context, ResponseHeader responseHeader) {
        baseAdapter.a(context, responseHeader);
    }

    public static /* synthetic */ void a(BaseAdapter baseAdapter, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack, CoreBaseResponse coreBaseResponse) {
        baseAdapter.a(baseAdapter$BaseCallBack, coreBaseResponse);
    }

    public static /* synthetic */ void a(BaseAdapter baseAdapter, Activity activity, Parcelable parcelable, CoreBaseResponse coreBaseResponse) {
        baseAdapter.a(activity, parcelable, coreBaseResponse);
    }

    public static /* synthetic */ void a(BaseAdapter baseAdapter, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        baseAdapter.a(baseAdapter$BaseCallBack);
    }

    private PendingResult<ResolveResult<CoreBaseResponse>> a(ApiClient apiClient, String str, CoreBaseRequest coreBaseRequest) {
        return new BaseAdapter$a(apiClient, str, coreBaseRequest);
    }

    private void a(BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        HMSPackageManager.getInstance(this.i).resetMultiServiceState();
        baseAdapter$BaseCallBack.onError(a(11, a(11)).toJson());
        j();
    }

    public static /* synthetic */ void c(BaseAdapter baseAdapter, Intent intent, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        baseAdapter.c(intent, baseAdapter$BaseCallBack);
    }

    private Activity c() {
        if (this.b == null) {
            HMSLog.i("BaseAdapter", "activityWeakReference is " + this.b);
            return null;
        }
        ApiClient apiClient = this.a.get();
        if (apiClient == null) {
            HMSLog.i("BaseAdapter", "tmpApi is null");
            return null;
        }
        HMSLog.i("BaseAdapter", "activityWeakReference has " + this.b.get());
        return Util.getActiveActivity(this.b.get(), apiClient.getContext());
    }

    private void a(BaseAdapter$BaseCallBack baseAdapter$BaseCallBack, CoreBaseResponse coreBaseResponse) {
        HMSLog.i("BaseAdapter", "baseCallBack.onComplete");
        PendingIntent pendingIntent = coreBaseResponse.getPendingIntent();
        if (pendingIntent != null) {
            baseAdapter$BaseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), pendingIntent);
            return;
        }
        Intent intentModifyIntentBehaviorsSafe = IntentUtil.modifyIntentBehaviorsSafe(coreBaseResponse.getIntent());
        if (intentModifyIntentBehaviorsSafe != null) {
            baseAdapter$BaseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), intentModifyIntentBehaviorsSafe);
        } else {
            baseAdapter$BaseCallBack.onComplete(coreBaseResponse.getJsonHeader(), coreBaseResponse.getJsonBody(), null);
        }
    }

    private void c(int i) {
        this.k.setTransactionId(this.j.getTransactionId());
        this.k.setAppID(this.j.getAppID());
        this.k.setApiName(this.j.getApiName());
        this.k.setSrvName(this.j.getSrvName());
        this.k.setPkgName(this.j.getPkgName());
        this.k.setStatusCode(1);
        this.k.setErrorCode(i);
        this.k.setErrorReason("Core error");
    }

    public static /* synthetic */ BaseAdapter$BaseCallBack a(BaseAdapter baseAdapter) {
        return baseAdapter.b();
    }

    private void a(CoreBaseResponse coreBaseResponse) {
        HMSLog.i("BaseAdapter", "postResolutionTimeoutHandle");
        ApkResolutionFailedManager.getInstance().postTask(this.h, new BaseAdapter$1(this, coreBaseResponse));
    }

    private void a(Context context, RequestHeader requestHeader) {
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getInstance().getMapFromRequestHeader(requestHeader);
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant$Direction.REQUEST);
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(requestHeader.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, mapFromRequestHeader);
    }

    public static /* synthetic */ String c(BaseAdapter baseAdapter) {
        return baseAdapter.h;
    }

    private void a(Context context, ResponseHeader responseHeader) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant$Direction.RESPONSE);
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.j.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, mapFromRequestHeader);
    }

    private void a(Context context, ResponseHeader responseHeader, long j) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> mapFromRequestHeader = HiAnalyticsUtil.getMapFromRequestHeader(responseHeader);
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant$Direction.RESPONSE);
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_WAITTIME, String.valueOf(j));
        mapFromRequestHeader.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(this.j.getKitSdkVersion())));
        mapFromRequestHeader.put(HiAnalyticsConstant$HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(context, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, mapFromRequestHeader);
    }

    private ResponseWrap a(int i, String str) {
        c(i);
        ResponseWrap responseWrap = new ResponseWrap(this.k);
        responseWrap.setBody(str);
        return responseWrap;
    }

    private String a(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", i);
        } catch (JSONException e) {
            HMSLog.e("BaseAdapter", "buildBodyStr failed: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    private void a(String str) {
        this.d = str;
    }

    private void a(Parcelable parcelable) {
        this.f = parcelable;
    }

    private BaseAdapter$BaseCallBack a() {
        return this.g;
    }

    private void a(String str, String str2, Parcelable parcelable, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        a(str);
        b(str2);
        a(parcelable);
        b(baseAdapter$BaseCallBack);
    }

    private boolean a(Intent intent, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        if (!intent.hasExtra(CommonCode$MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT)) {
            return false;
        }
        int intExtra = intent.getIntExtra(CommonCode$MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, 1001);
        if (intExtra == 1001) {
            HMSLog.i("BaseAdapter", "privacy_statement_confirm_result agreed: " + intExtra + ", replay request");
            i();
            return true;
        }
        HMSLog.i("BaseAdapter", "privacy_statement_confirm_result rejected: " + intExtra);
        baseAdapter$BaseCallBack.onError(a(CommonCode$BusInterceptor.PRIVACY_CNCEL_ERROR_CODE, a(CommonCode$BusInterceptor.PRIVACY_CNCEL_ERROR_CODE)).toJson());
        return true;
    }
}
