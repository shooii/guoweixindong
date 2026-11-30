package androidx.room;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MultiInstanceInvalidationService$b extends b$a {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public MultiInstanceInvalidationService$b(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
    }

    @Override // androidx.room.b
    public void i(int i, String[] strArr) {
        synchronized (this.a.c) {
            try {
                String str = (String) this.a.b.get(Integer.valueOf(i));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = this.a.c.beginBroadcast();
                int i2 = 0;
                while (true) {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
                    if (i2 >= iBeginBroadcast) {
                        multiInstanceInvalidationService.c.finishBroadcast();
                        return;
                    }
                    try {
                        Integer num = (Integer) multiInstanceInvalidationService.c.getBroadcastCookie(i2);
                        int iIntValue = num.intValue();
                        String str2 = (String) this.a.b.get(num);
                        if (i != iIntValue && str.equals(str2)) {
                            try {
                                ((a) this.a.c.getBroadcastItem(i2)).d(strArr);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i2++;
                    } catch (Throwable th) {
                        this.a.c.finishBroadcast();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.room.b
    public int k(a aVar, String str) {
        if (str == null) {
            return 0;
        }
        synchronized (this.a.c) {
            try {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
                int i = multiInstanceInvalidationService.a + 1;
                multiInstanceInvalidationService.a = i;
                boolean zRegister = multiInstanceInvalidationService.c.register(aVar, Integer.valueOf(i));
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.a;
                if (zRegister) {
                    multiInstanceInvalidationService2.b.put(Integer.valueOf(i), str);
                    return i;
                }
                multiInstanceInvalidationService2.a--;
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.room.b
    public void x(a aVar, int i) {
        synchronized (this.a.c) {
            this.a.c.unregister(aVar);
            this.a.b.remove(Integer.valueOf(i));
        }
    }
}
