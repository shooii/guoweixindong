package com.huawei.agconnect;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalBrdMnger {
    private static final int MSG_EXEC_PENDING_BROADCASTS = 1;
    private static final Object M_LOCK = new Object();
    private static LocalBrdMnger mInstance;
    private final Context mAppContext;
    private final Handler mHandler;
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> mReceivers = new HashMap<>();
    private final HashMap<String, ArrayList<LocalBrdMnger$ReceiverRecord>> mActions = new HashMap<>();
    private final ArrayList<LocalBrdMnger$BroadcastRecord> mPendingBroadcasts = new ArrayList<>();

    private LocalBrdMnger(Context context) {
        this.mAppContext = context;
        this.mHandler = new LocalBrdMnger$1(this, context.getMainLooper());
    }

    public static /* synthetic */ void access$000(LocalBrdMnger localBrdMnger) {
        localBrdMnger.executePendingBroadcasts();
    }

    private void executePendingBroadcasts() {
        int size;
        LocalBrdMnger$BroadcastRecord[] localBrdMnger$BroadcastRecordArr;
        while (true) {
            synchronized (this.mReceivers) {
                try {
                    size = this.mPendingBroadcasts.size();
                    if (size <= 0) {
                        return;
                    }
                    localBrdMnger$BroadcastRecordArr = new LocalBrdMnger$BroadcastRecord[size];
                    this.mPendingBroadcasts.toArray(localBrdMnger$BroadcastRecordArr);
                    this.mPendingBroadcasts.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                LocalBrdMnger$BroadcastRecord localBrdMnger$BroadcastRecord = localBrdMnger$BroadcastRecordArr[i];
                for (int i2 = 0; i2 < localBrdMnger$BroadcastRecord.receivers.size(); i2++) {
                    localBrdMnger$BroadcastRecord.receivers.get(i2).receiver.onReceive(this.mAppContext, localBrdMnger$BroadcastRecord.intent);
                }
            }
        }
    }

    public static LocalBrdMnger getInstance(Context context) {
        LocalBrdMnger localBrdMnger;
        synchronized (M_LOCK) {
            try {
                localBrdMnger = mInstance;
                if (localBrdMnger == null) {
                    localBrdMnger = new LocalBrdMnger(context.getApplicationContext());
                    mInstance = localBrdMnger;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return localBrdMnger;
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.mReceivers) {
            try {
                LocalBrdMnger$ReceiverRecord localBrdMnger$ReceiverRecord = new LocalBrdMnger$ReceiverRecord(intentFilter, broadcastReceiver);
                ArrayList<IntentFilter> arrayList = this.mReceivers.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.mReceivers.put(broadcastReceiver, arrayList);
                }
                arrayList.add(intentFilter);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList<LocalBrdMnger$ReceiverRecord> arrayList2 = this.mActions.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.mActions.put(action, arrayList2);
                    }
                    arrayList2.add(localBrdMnger$ReceiverRecord);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean sendBroadcast(Intent intent) {
        synchronized (this.mReceivers) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.mAppContext.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                ArrayList<LocalBrdMnger$ReceiverRecord> arrayList = this.mActions.get(intent.getAction());
                if (arrayList != null) {
                    ArrayList arrayList2 = null;
                    for (int i = 0; i < arrayList.size(); i++) {
                        LocalBrdMnger$ReceiverRecord localBrdMnger$ReceiverRecord = arrayList.get(i);
                        if (!localBrdMnger$ReceiverRecord.broadcasting && localBrdMnger$ReceiverRecord.filter.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager") >= 0) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(localBrdMnger$ReceiverRecord);
                            localBrdMnger$ReceiverRecord.broadcasting = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((LocalBrdMnger$ReceiverRecord) arrayList2.get(i2)).broadcasting = false;
                        }
                        this.mPendingBroadcasts.add(new LocalBrdMnger$BroadcastRecord(intent, arrayList2));
                        if (!this.mHandler.hasMessages(1)) {
                            this.mHandler.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.mReceivers) {
            try {
                ArrayList<IntentFilter> arrayListRemove = this.mReceivers.remove(broadcastReceiver);
                if (arrayListRemove != null) {
                    for (int i = 0; i < arrayListRemove.size(); i++) {
                        IntentFilter intentFilter = arrayListRemove.get(i);
                        for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                            String action = intentFilter.getAction(i2);
                            ArrayList<LocalBrdMnger$ReceiverRecord> arrayList = this.mActions.get(action);
                            if (arrayList != null) {
                                int i3 = 0;
                                while (i3 < arrayList.size()) {
                                    if (arrayList.get(i3).receiver == broadcastReceiver) {
                                        arrayList.remove(i3);
                                        i3--;
                                    }
                                    i3++;
                                }
                                if (arrayList.size() <= 0) {
                                    this.mActions.remove(action);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
