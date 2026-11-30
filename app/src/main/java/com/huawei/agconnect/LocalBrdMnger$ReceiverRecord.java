package com.huawei.agconnect;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalBrdMnger$ReceiverRecord {
    boolean broadcasting;
    final IntentFilter filter;
    final BroadcastReceiver receiver;

    public LocalBrdMnger$ReceiverRecord(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.filter = intentFilter;
        this.receiver = broadcastReceiver;
    }

    public String toString() {
        return "Receiver{" + this.receiver + " filter=" + this.filter + "}";
    }
}
