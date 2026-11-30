package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import android.os.Parcelable;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bh$1 implements Runnable {
    final /* synthetic */ bh a;

    public bh$1(bh bhVar) {
        this.a = bhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.obj = bh.a(this.a);
        messageObtainMessage.arg1 = 5;
        try {
            try {
                bh bhVar = this.a;
                ArrayList<? extends Parcelable> arrayListA = bh.a(bhVar, bh.b(bhVar));
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("result", arrayListA);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.what = 1000;
            } catch (AMapException e) {
                messageObtainMessage.what = e.getErrorCode();
            }
        } finally {
            bh.c(this.a).sendMessage(messageObtainMessage);
        }
    }
}
