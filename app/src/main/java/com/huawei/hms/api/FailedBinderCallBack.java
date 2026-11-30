package com.huawei.hms.api;

import com.huawei.hms.support.log.HMSLog;
import java.sql.Timestamp;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FailedBinderCallBack {
    private static final long AGING_TIME = 10000;
    public static final String CALLER_ID = "callId";
    private static final String TAG = "FailedBinderCallBack";
    private static FailedBinderCallBack instance;
    private static Map<Long, FailedBinderCallBack$BinderCallBack> binderCallBackMap = new ConcurrentHashMap();
    private static final Object LOCK_OBJECT = new Object();

    private FailedBinderCallBack() {
    }

    private void agingCheck() {
        long time = new Timestamp(System.currentTimeMillis()).getTime() - AGING_TIME;
        for (Long l : binderCallBackMap.keySet()) {
            if (time >= l.longValue()) {
                binderCallBackMap.remove(l);
            }
        }
    }

    public static FailedBinderCallBack getInstance() {
        FailedBinderCallBack failedBinderCallBack;
        synchronized (LOCK_OBJECT) {
            try {
                failedBinderCallBack = instance;
                if (failedBinderCallBack == null) {
                    failedBinderCallBack = new FailedBinderCallBack();
                    instance = failedBinderCallBack;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return failedBinderCallBack;
    }

    private void putCallBackInMap(Long l, FailedBinderCallBack$BinderCallBack failedBinderCallBack$BinderCallBack) {
        if (binderCallBackMap == null) {
            HMSLog.e(TAG, "binderCallBackMap is null");
        } else {
            agingCheck();
            binderCallBackMap.put(l, failedBinderCallBack$BinderCallBack);
        }
    }

    public FailedBinderCallBack$BinderCallBack getCallBack(Long l) {
        Map<Long, FailedBinderCallBack$BinderCallBack> map = binderCallBackMap;
        if (map != null) {
            return map.remove(l);
        }
        HMSLog.e(TAG, "binderCallBackMap is null");
        return null;
    }

    public void setCallBack(Long l, FailedBinderCallBack$BinderCallBack failedBinderCallBack$BinderCallBack) {
        putCallBackInMap(l, failedBinderCallBack$BinderCallBack);
    }
}
