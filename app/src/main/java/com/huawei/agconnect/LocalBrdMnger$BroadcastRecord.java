package com.huawei.agconnect;

import android.content.Intent;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalBrdMnger$BroadcastRecord {
    final Intent intent;
    final ArrayList<LocalBrdMnger$ReceiverRecord> receivers;

    public LocalBrdMnger$BroadcastRecord(Intent intent, ArrayList<LocalBrdMnger$ReceiverRecord> arrayList) {
        this.intent = intent;
        this.receivers = arrayList;
    }
}
