package com.huawei.hms.adapter;

import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface BinderAdapter$BinderCallBack {
    void onBinderFailed(int i);

    void onBinderFailed(int i, Intent intent);

    void onNullBinding(ComponentName componentName);

    void onServiceConnected(ComponentName componentName, IBinder iBinder);

    void onServiceDisconnected(ComponentName componentName);

    void onTimedDisconnected();
}
