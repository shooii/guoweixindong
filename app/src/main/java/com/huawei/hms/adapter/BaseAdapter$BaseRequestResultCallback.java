package com.huawei.hms.adapter;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.internal.CommonCode$MapKey;
import com.huawei.hms.adapter.ui.UpdateAdapter;
import com.huawei.hms.availableupdate.UpdateAdapterMgr;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.entity.core.CommonCode$Resolution;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.Util;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseAdapter$BaseRequestResultCallback implements ResultCallback<ResolveResult<CoreBaseResponse>> {
    private AtomicBoolean a = new AtomicBoolean(true);
    final /* synthetic */ BaseAdapter b;

    public BaseAdapter$BaseRequestResultCallback(BaseAdapter baseAdapter) {
        this.b = baseAdapter;
    }

    private void a(BaseAdapter$BaseCallBack baseAdapter$BaseCallBack, CoreBaseResponse coreBaseResponse) {
        if (BaseAdapter.g(this.b)) {
            HMSLog.i("BaseAdapter", "HMS Core exists, need to refresh bind info");
            BaseAdapter.a(this.b, baseAdapter$BaseCallBack);
            return;
        }
        if (!Util.isAvailableLibExist(BaseAdapter.e(this.b))) {
            HMSLog.i("BaseAdapter", "handleSolutionForHms: no Available lib exist");
            baseAdapter$BaseCallBack.onError(BaseAdapter.a(this.b, -9));
            return;
        }
        Activity activityF = BaseAdapter.f(this.b);
        if (activityF != null && !activityF.isFinishing()) {
            HMSLog.i("BaseAdapter", "start handleSolutionForHMS");
            AvailableAdapter availableAdapter = new AvailableAdapter(ExceptionCode.CRASH_EXCEPTION);
            availableAdapter.setCalledBySolutionInstallHms(true);
            availableAdapter.startResolution(activityF, new BaseAdapter$BaseRequestResultCallback$1(this, baseAdapter$BaseCallBack));
            return;
        }
        HMSLog.e("BaseAdapter", "activity is null");
        try {
            if (BaseAdapter.e(this.b) == null || !AvailableUtil.isInstallerLibExist(BaseAdapter.e(this.b))) {
                HMSLog.i("BaseAdapter", "pass ACTIVITY_NULL error");
                BaseAdapter baseAdapter = this.b;
                baseAdapter$BaseCallBack.onError(BaseAdapter.a(baseAdapter, -3, BaseAdapter.b(baseAdapter, -3)).toJson());
            } else if (UpdateAdapterMgr.INST.needStartUpdateActivity()) {
                HMSLog.i("BaseAdapter", "pass installHMS intent");
                Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(BaseAdapter.e(this.b), UpdateAdapter.class.getName());
                intentStartBridgeActivity.putExtra(CommonCode$MapKey.UPDATE_VERSION, ExceptionCode.CRASH_EXCEPTION);
                intentStartBridgeActivity.putExtra("installHMS", "installHMS");
                coreBaseResponse.setIntent(intentStartBridgeActivity);
                BaseAdapter.a(this.b, baseAdapter$BaseCallBack, coreBaseResponse);
            }
        } catch (RuntimeException unused) {
            HMSLog.e("BaseAdapter", "handleSolutionForHms pass result failed");
        }
    }

    /* JADX INFO: renamed from: onResult, reason: avoid collision after fix types in other method */
    public void onResult2(ResolveResult<CoreBaseResponse> resolveResult) {
        HMSLog.i("BaseAdapter", "BaseRequestResultCallback onResult");
        BaseAdapter$BaseCallBack baseAdapter$BaseCallBackA = BaseAdapter.a(this.b);
        if (baseAdapter$BaseCallBackA == null) {
            HMSLog.e("BaseAdapter", "onResult baseCallBack null");
            return;
        }
        if (resolveResult == null) {
            HMSLog.e("BaseAdapter", "result null");
            baseAdapter$BaseCallBackA.onError(BaseAdapter.a(this.b, -1));
            return;
        }
        CoreBaseResponse value = resolveResult.getValue();
        if (value == null) {
            HMSLog.e("BaseAdapter", "response null");
            baseAdapter$BaseCallBackA.onError(BaseAdapter.a(this.b, -1));
            return;
        }
        if (TextUtils.isEmpty(value.getJsonHeader())) {
            HMSLog.e("BaseAdapter", "jsonHeader null");
            baseAdapter$BaseCallBackA.onError(BaseAdapter.a(this.b, -1));
            return;
        }
        JsonUtil.jsonToEntity(value.getJsonHeader(), BaseAdapter.d(this.b));
        if (this.a.compareAndSet(true, false)) {
            BaseAdapter baseAdapter = this.b;
            BaseAdapter.a(baseAdapter, BaseAdapter.e(baseAdapter), BaseAdapter.d(this.b));
        }
        String resolution = BaseAdapter.d(this.b).getResolution();
        int statusCode = BaseAdapter.d(this.b).getStatusCode();
        HMSLog.i("BaseAdapter", "api is: " + BaseAdapter.d(this.b).getApiName() + ", resolution: " + resolution + ", status_code: " + statusCode);
        a(resolution, baseAdapter$BaseCallBackA, value, statusCode);
    }

    @Override // com.huawei.hms.support.api.client.ResultCallback
    public /* bridge */ /* synthetic */ void onResult(ResolveResult<CoreBaseResponse> resolveResult) {
        onResult2(resolveResult);
    }

    private void a(String str, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack, CoreBaseResponse coreBaseResponse, int i) {
        if (CommonCode$Resolution.HAS_RESOLUTION_FROM_APK.equals(str)) {
            Activity activityF = BaseAdapter.f(this.b);
            HMSLog.i("BaseAdapter", "activity is: " + activityF);
            if (activityF != null && !activityF.isFinishing()) {
                PendingIntent pendingIntent = coreBaseResponse.getPendingIntent();
                if (pendingIntent != null) {
                    boolean zIsAvailableLibExist = Util.isAvailableLibExist(BaseAdapter.e(this.b));
                    BaseAdapter baseAdapter = this.b;
                    if (zIsAvailableLibExist) {
                        BaseAdapter.a(baseAdapter, activityF, pendingIntent, coreBaseResponse);
                        return;
                    } else {
                        baseAdapter$BaseCallBack.onError(BaseAdapter.a(baseAdapter, -9));
                        return;
                    }
                }
                Intent intent = coreBaseResponse.getIntent();
                if (intent != null) {
                    boolean zIsAvailableLibExist2 = Util.isAvailableLibExist(BaseAdapter.e(this.b));
                    BaseAdapter baseAdapter2 = this.b;
                    if (zIsAvailableLibExist2) {
                        BaseAdapter.a(baseAdapter2, activityF, intent, coreBaseResponse);
                        return;
                    } else {
                        baseAdapter$BaseCallBack.onError(BaseAdapter.a(baseAdapter2, -9));
                        return;
                    }
                }
                if (i == 2) {
                    BaseAdapter baseAdapter3 = this.b;
                    baseAdapter$BaseCallBack.onError(BaseAdapter.a(baseAdapter3, BaseAdapter.d(baseAdapter3).getErrorCode()));
                    return;
                } else {
                    HMSLog.e("BaseAdapter", "hasResolution is true but NO_SOLUTION");
                    baseAdapter$BaseCallBack.onError(BaseAdapter.a(this.b, -4));
                    return;
                }
            }
            HMSLog.e("BaseAdapter", "activity null");
            BaseAdapter.a(this.b, baseAdapter$BaseCallBack, coreBaseResponse);
            return;
        }
        if ("installHMS".equals(str)) {
            HMSLog.i("BaseAdapter", "has resolutin: installHMS");
            a(baseAdapter$BaseCallBack, coreBaseResponse);
        } else {
            BaseAdapter.a(this.b, baseAdapter$BaseCallBack, coreBaseResponse);
        }
    }
}
