package com.tencent.liteav.transcriber;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AITranscriberManagerImpl$TranscriberListenerWrapper {
    private final List<AITranscriberManager$AITranscriberListener> a = new ArrayList();

    public final boolean a(AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener) {
        boolean z;
        if (aITranscriberManager$AITranscriberListener == null) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.a.contains(aITranscriberManager$AITranscriberListener)) {
                    this.a.add(aITranscriberManager$AITranscriberListener);
                }
                z = this.a.size() > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean b(AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener) {
        boolean z;
        synchronized (this) {
            this.a.remove(aITranscriberManager$AITranscriberListener);
            z = this.a.size() == 0;
        }
        return z;
    }

    public void onRealtimeTranscriberError(String str, String str2, int i, String str3) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener = (AITranscriberManager$AITranscriberListener) obj;
            if (aITranscriberManager$AITranscriberListener != null) {
                aITranscriberManager$AITranscriberListener.onRealtimeTranscriberError(str, str2, i, str3);
            }
        }
    }

    public void onRealtimeTranscriberStarted(String str, String str2) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener = (AITranscriberManager$AITranscriberListener) obj;
            if (aITranscriberManager$AITranscriberListener != null) {
                aITranscriberManager$AITranscriberListener.onRealtimeTranscriberStarted(str, str2);
            }
        }
    }

    public void onRealtimeTranscriberStopped(String str, String str2, int i) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener = (AITranscriberManager$AITranscriberListener) obj;
            if (aITranscriberManager$AITranscriberListener != null) {
                aITranscriberManager$AITranscriberListener.onRealtimeTranscriberStopped(str, str2, i);
            }
        }
    }

    public void onReceiveTranscriberMessage(String str, AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AITranscriberManager$AITranscriberListener aITranscriberManager$AITranscriberListener = (AITranscriberManager$AITranscriberListener) obj;
            if (aITranscriberManager$AITranscriberListener != null) {
                aITranscriberManager$AITranscriberListener.onReceiveTranscriberMessage(str, aITranscriberManager$TranscriberMessage);
            }
        }
    }
}
