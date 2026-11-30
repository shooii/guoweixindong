package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SystemManager$a implements SystemNotifier {
    private final List<SystemObserver> a = new ArrayList();

    @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
    public void notifyNoticeObservers(int i) {
        synchronized (SystemManager.a()) {
            try {
                Iterator<SystemObserver> it = this.a.iterator();
                while (it.hasNext()) {
                    if (it.next().onNoticeResult(i)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
    public void notifyObservers(Intent intent, String str) {
        synchronized (SystemManager.a()) {
            try {
                Iterator<SystemObserver> it = this.a.iterator();
                while (it.hasNext()) {
                    if (it.next().onSolutionResult(intent, str)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
    public void registerObserver(SystemObserver systemObserver) {
        if (systemObserver == null || this.a.contains(systemObserver)) {
            return;
        }
        synchronized (SystemManager.a()) {
            this.a.add(systemObserver);
        }
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
    public void unRegisterObserver(SystemObserver systemObserver) {
        synchronized (SystemManager.a()) {
            this.a.remove(systemObserver);
        }
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
    public void notifyObservers(int i) {
        synchronized (SystemManager.a()) {
            try {
                Iterator<SystemObserver> it = this.a.iterator();
                while (it.hasNext()) {
                    if (it.next().onUpdateResult(i)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
