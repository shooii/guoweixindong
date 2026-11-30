package com.huawei.hms.common.internal;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.common.HuaweiApi$RequestHandler;
import com.huawei.hms.core.aidl.IAIDLInvoke$Stub;
import com.huawei.hms.support.log.HMSLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RequestManager implements Handler$Callback {
    public static final int NOTIFY_CONNECT_FAILED = 10012;
    public static final int NOTIFY_CONNECT_SUCCESS = 10011;
    public static final int NOTIFY_CONNECT_SUSPENDED = 10013;
    private static volatile RequestManager b;
    private static Handler c;
    private static final Object a = new Object();
    private static Queue<HuaweiApi$RequestHandler> d = new ConcurrentLinkedQueue();
    private static Map<String, HuaweiApi$RequestHandler> e = new LinkedHashMap();

    private RequestManager(Looper looper) {
        c = new Handler(looper, this);
    }

    private void a(Message message) {
        HMSLog.i("RequestManager", "NOTIFY_CONNECT_FAILED.");
        try {
            BaseHmsClient$ConnectionResultWrapper baseHmsClient$ConnectionResultWrapper = (BaseHmsClient$ConnectionResultWrapper) message.obj;
            HuaweiApi$RequestHandler request = baseHmsClient$ConnectionResultWrapper.getRequest();
            d.remove(request);
            request.onConnectionFailed(baseHmsClient$ConnectionResultWrapper.getConnectionResult());
        } catch (RuntimeException e2) {
            HMSLog.e("RequestManager", "<handleConnectFailed> handle Failed" + e2.getMessage());
        }
    }

    public static void addRequestToQueue(HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        d.add(huaweiApi$RequestHandler);
    }

    public static void addToConnectedReqMap(String str, HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        if (c == null) {
            return;
        }
        HMSLog.i("RequestManager", "addToConnectedReqMap");
        c.post(new RequestManager$1(str, huaweiApi$RequestHandler));
    }

    private void b() {
        while (!d.isEmpty()) {
            HuaweiApi$RequestHandler huaweiApi$RequestHandlerPoll = d.poll();
            if (huaweiApi$RequestHandlerPoll != null) {
                Object client = huaweiApi$RequestHandlerPoll.getClient();
                if (client instanceof BaseHmsClient) {
                    BaseHmsClient baseHmsClient = (BaseHmsClient) client;
                    baseHmsClient.setService(IAIDLInvoke$Stub.asInterface(baseHmsClient.getAdapter().getServiceBinder()));
                    huaweiApi$RequestHandlerPoll.onConnected();
                }
            }
        }
    }

    private void c() {
        HMSLog.i("RequestManager", "NOTIFY_CONNECT_SUSPENDED.");
        while (!d.isEmpty()) {
            d.poll().onConnectionSuspended(1);
        }
        d();
    }

    private void d() {
        HMSLog.i("RequestManager", "notifyRunningRequestConnectSuspend, connectedReqMap.size(): " + e.size());
        Iterator<Map$Entry<String, HuaweiApi$RequestHandler>> it = e.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().onConnectionSuspended(1);
            } catch (RuntimeException e2) {
                HMSLog.e("RequestManager", "NOTIFY_CONNECT_SUSPENDED Exception: " + e2.getMessage());
            }
            it.remove();
        }
    }

    public static Handler getHandler() {
        return c;
    }

    public static RequestManager getInstance() {
        synchronized (a) {
            try {
                if (b == null) {
                    HandlerThread handlerThread = new HandlerThread("RequestManager");
                    handlerThread.start();
                    b = new RequestManager(handlerThread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    public static void removeReqByTransId(String str) {
        if (c == null) {
            return;
        }
        HMSLog.i("RequestManager", "removeReqByTransId");
        c.post(new RequestManager$2(str));
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message == null) {
            return false;
        }
        HMSLog.i("RequestManager", "RequestManager handleMessage.");
        switch (message.what) {
            case NOTIFY_CONNECT_SUCCESS /* 10011 */:
                b();
                return true;
            case NOTIFY_CONNECT_FAILED /* 10012 */:
                a(message);
                return true;
            case NOTIFY_CONNECT_SUSPENDED /* 10013 */:
                c();
                return true;
            default:
                HMSLog.i("RequestManager", "handleMessage unknown msg:" + message.what);
                return false;
        }
    }

    public static /* synthetic */ Map a() {
        return e;
    }
}
