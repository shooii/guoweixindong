package com.huawei.hms.common.internal;

import android.os.Parcelable;
import com.huawei.hms.adapter.BaseAdapter$BaseCallBack;
import com.huawei.hms.support.api.entity.core.CommonCode$ErrorCode;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HmsClient$a implements BaseAdapter$BaseCallBack {
    private final AnyClient$CallBack a;
    private final WeakReference<HmsClient> b;

    public HmsClient$a(HmsClient hmsClient, AnyClient$CallBack anyClient$CallBack) {
        this.a = anyClient$CallBack;
        this.b = new WeakReference<>(hmsClient);
    }

    private void a(String str, String str2, Parcelable parcelable) {
        if (this.a == null) {
            return;
        }
        ResponseHeader responseHeader = new ResponseHeader();
        if (!responseHeader.fromJson(str)) {
            this.a.onCallback(new ResponseHeader(1, CommonCode$ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
            return;
        }
        responseHeader.setParcelable(parcelable);
        HMSLog.i("HmsClient", "receive msg " + responseHeader);
        a(responseHeader.getSessionId());
        this.a.onCallback(responseHeader, str2);
    }

    @Override // com.huawei.hms.adapter.BaseAdapter$BaseCallBack
    public void onComplete(String str, String str2, Parcelable parcelable) {
        if (parcelable == null) {
            a(str, str2);
        } else {
            a(str, str2, parcelable);
        }
    }

    @Override // com.huawei.hms.adapter.BaseAdapter$BaseCallBack
    public void onError(String str) {
        if (this.a == null) {
            return;
        }
        ResponseWrap responseWrap = new ResponseWrap(new ResponseHeader());
        if (!responseWrap.fromJson(str)) {
            this.a.onCallback(new ResponseHeader(1, CommonCode$ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
            return;
        }
        HMSLog.i("HmsClient", "receive msg " + responseWrap);
        ResponseHeader responseHeader = responseWrap.getResponseHeader();
        a(responseHeader.getSessionId());
        this.a.onCallback(responseHeader, responseWrap.getBody());
    }

    private void a(String str, String str2) {
        if (this.a == null) {
            return;
        }
        ResponseHeader responseHeader = new ResponseHeader();
        if (responseHeader.fromJson(str)) {
            HMSLog.i("HmsClient", "receive msg " + responseHeader);
            a(responseHeader.getSessionId());
            this.a.onCallback(responseHeader, str2);
            return;
        }
        this.a.onCallback(new ResponseHeader(1, CommonCode$ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
    }

    private void a(String str) {
        HmsClient hmsClient = this.b.get();
        if (hmsClient != null) {
            hmsClient.updateSessionId(str);
        }
    }
}
