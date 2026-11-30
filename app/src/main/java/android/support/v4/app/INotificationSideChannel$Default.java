package android.support.v4.app;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class INotificationSideChannel$Default implements INotificationSideChannel {
    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // android.support.v4.app.INotificationSideChannel
    public void cancelAll(String str) throws RemoteException {
    }

    @Override // android.support.v4.app.INotificationSideChannel
    public void cancel(String str, int i, String str2) throws RemoteException {
    }

    @Override // android.support.v4.app.INotificationSideChannel
    public void notify(String str, int i, String str2, Notification notification) throws RemoteException {
    }
}
