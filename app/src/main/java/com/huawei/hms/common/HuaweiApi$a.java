package com.huawei.hms.common;

import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.api.Api$ApiOptions;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.common.internal.TaskApiCallWrapper;
import com.huawei.hms.support.api.entity.core.CommonCode$ErrorCode;
import com.huawei.hms.support.log.HMSLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$a<OptionsT extends Api$ApiOptions> implements Runnable {
    private final HuaweiApi<OptionsT> a;
    private final TaskApiCallWrapper b;

    public HuaweiApi$a(HuaweiApi<OptionsT> huaweiApi, TaskApiCallWrapper taskApiCallWrapper) {
        this.a = huaweiApi;
        this.b = taskApiCallWrapper;
    }

    private void a(HuaweiApi$RequestHandler huaweiApi$RequestHandler, Throwable th) {
        AnyClient client;
        String string;
        ResponseHeader responseHeader;
        TaskCompletionSource taskCompletionSource;
        TaskApiCall taskApiCall = null;
        try {
            client = huaweiApi$RequestHandler.getClient();
            try {
                responseHeader = new ResponseHeader(1, CommonCode$ErrorCode.INTERNAL_ERROR, th.getMessage());
                try {
                    string = new JSONObject().toString();
                    try {
                        taskCompletionSource = this.b.getTaskCompletionSource();
                        try {
                            taskApiCall = this.b.getTaskApiCall();
                        } catch (Throwable th2) {
                            th = th2;
                            HMSLog.e("HuaweiApi", "<notifyCpException> " + th.getMessage());
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        taskCompletionSource = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    string = null;
                    taskCompletionSource = null;
                }
            } catch (Throwable th5) {
                th = th5;
                string = null;
                responseHeader = null;
                taskCompletionSource = null;
                HMSLog.e("HuaweiApi", "<notifyCpException> " + th.getMessage());
                if (client != null) {
                }
                HMSLog.e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
            }
        } catch (Throwable th6) {
            th = th6;
            client = null;
        }
        if (client != null || responseHeader == null || string == null || taskCompletionSource == null || taskApiCall == null) {
            HMSLog.e("HuaweiApi", "<notifyCpException> isNotify is false, Can not notify CP.");
        } else {
            taskApiCall.onResponse(client, responseHeader, string, taskCompletionSource);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApi$RequestHandler huaweiApi$RequestHandler = new HuaweiApi$RequestHandler(this.a);
        try {
            huaweiApi$RequestHandler.a(this.b);
        } catch (Throwable th) {
            HMSLog.e("HuaweiApi", "sendRequest has exception", th);
            a(huaweiApi$RequestHandler, th);
        }
    }
}
