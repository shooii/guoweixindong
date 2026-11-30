package com.huawei.hms.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.api.BindingFailedResolution;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BinderAdapter implements ServiceConnection {
    private final Context a;
    private final String b;
    private final String c;
    private BinderAdapter$BinderCallBack d;
    private IBinder e;
    private final Object f = new Object();
    private boolean g = false;
    private Handler h = null;
    private Handler i = null;

    public BinderAdapter(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    private void a() {
        if (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
            e();
        }
        Intent intent = new Intent(this.b);
        try {
            intent.setPackage(this.c);
        } catch (IllegalArgumentException unused) {
            HMSLog.e("BinderAdapter", "IllegalArgumentException when bindCoreService intent.setPackage");
            e();
        }
        synchronized (this.f) {
            try {
                if (this.a.bindService(intent, this, 1)) {
                    g();
                } else {
                    this.g = true;
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b() {
        BinderAdapter$BinderCallBack binderAdapter$BinderCallBackF = f();
        if (binderAdapter$BinderCallBackF != null) {
            binderAdapter$BinderCallBackF.onBinderFailed(-1);
        }
    }

    private void c() {
        synchronized (this.f) {
            try {
                Handler handler = this.h;
                if (handler != null) {
                    handler.removeMessages(getConnTimeOut());
                    this.h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d() {
        Handler handler = new Handler(Looper.getMainLooper(), new BinderAdapter$2(this));
        this.i = handler;
        handler.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 1800000L);
    }

    private void e() {
        HMSLog.e("BinderAdapter", "In connect, bind core service fail");
        try {
            ComponentName componentName = new ComponentName(this.a.getApplicationInfo().packageName, "com.huawei.hms.activity.BridgeActivity");
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.putExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_NAME, BindingFailedResolution.class.getName());
            BinderAdapter$BinderCallBack binderAdapter$BinderCallBackF = f();
            if (binderAdapter$BinderCallBackF != null) {
                binderAdapter$BinderCallBackF.onBinderFailed(-1, intent);
            }
        } catch (RuntimeException e) {
            HMSLog.e("BinderAdapter", "getBindFailPendingIntent failed " + e.getMessage());
        }
    }

    private BinderAdapter$BinderCallBack f() {
        return this.d;
    }

    private void g() {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeMessages(getConnTimeOut());
        } else {
            this.h = new Handler(Looper.getMainLooper(), new BinderAdapter$1(this));
        }
        this.h.sendEmptyMessageDelayed(getConnTimeOut(), 10000L);
    }

    private void h() {
        HMSLog.d("BinderAdapter", "removeDelayDisconnectTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.i;
                if (handler != null) {
                    handler.removeMessages(getMsgDelayDisconnect());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void binder(BinderAdapter$BinderCallBack binderAdapter$BinderCallBack) {
        if (binderAdapter$BinderCallBack == null) {
            return;
        }
        this.d = binderAdapter$BinderCallBack;
        a();
    }

    public int getConnTimeOut() {
        return 0;
    }

    public int getMsgDelayDisconnect() {
        return 0;
    }

    public String getServiceAction() {
        return this.b;
    }

    public IBinder getServiceBinder() {
        return this.e;
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        HMSLog.e("BinderAdapter", "Enter onNullBinding, than unBind.");
        if (this.g) {
            this.g = false;
            return;
        }
        unBind();
        c();
        BinderAdapter$BinderCallBack binderAdapter$BinderCallBackF = f();
        if (binderAdapter$BinderCallBackF != null) {
            binderAdapter$BinderCallBackF.onNullBinding(componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("BinderAdapter", "BinderAdapter Enter onServiceConnected.");
        this.e = iBinder;
        c();
        BinderAdapter$BinderCallBack binderAdapter$BinderCallBackF = f();
        if (binderAdapter$BinderCallBackF != null) {
            binderAdapter$BinderCallBackF.onServiceConnected(componentName, iBinder);
        }
        d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("BinderAdapter", "Enter onServiceDisconnected.");
        BinderAdapter$BinderCallBack binderAdapter$BinderCallBackF = f();
        if (binderAdapter$BinderCallBackF != null) {
            binderAdapter$BinderCallBackF.onServiceDisconnected(componentName);
        }
        h();
    }

    public void unBind() {
        Util.unBindServiceCatchException(this.a, this);
    }

    public void updateDelayTask() {
        HMSLog.d("BinderAdapter", "updateDelayTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.i;
                if (handler != null) {
                    handler.removeMessages(getMsgDelayDisconnect());
                    this.i.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 1800000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ BinderAdapter$BinderCallBack b(BinderAdapter binderAdapter) {
        return binderAdapter.f();
    }

    public static /* synthetic */ void a(BinderAdapter binderAdapter) {
        binderAdapter.b();
    }
}
