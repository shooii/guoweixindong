package com.huawei.agconnect.core.a;

import com.huawei.agconnect.AGCInitFinishManager;
import com.huawei.agconnect.AGCInitFinishManager$AGCInitFinishCallback;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a extends AGCInitFinishManager {
    private static final List<AGCInitFinishManager$AGCInitFinishCallback> a = new CopyOnWriteArrayList();

    public static void a() {
        Iterator<AGCInitFinishManager$AGCInitFinishCallback> it = a.iterator();
        while (it.hasNext()) {
            it.next().onFinish();
        }
    }

    @Override // com.huawei.agconnect.AGCInitFinishManager
    public void addAGCInitFinishCallback(AGCInitFinishManager$AGCInitFinishCallback aGCInitFinishManager$AGCInitFinishCallback) {
        if (aGCInitFinishManager$AGCInitFinishCallback != null) {
            a.add(aGCInitFinishManager$AGCInitFinishCallback);
        }
    }
}
