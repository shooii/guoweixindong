package com.huawei.hms.utils;

import android.os.AsyncTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HMSBIInitializer$b extends AsyncTask<String, Integer, Void> {
    final /* synthetic */ HMSBIInitializer a;

    private HMSBIInitializer$b(HMSBIInitializer hMSBIInitializer) {
        this.a = hMSBIInitializer;
    }

    public Void a(String... strArr) {
        HMSBIInitializer.a(this.a, strArr[0]);
        return null;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Void doInBackground(String[] strArr) {
        return a(strArr);
    }

    public /* synthetic */ HMSBIInitializer$b(HMSBIInitializer hMSBIInitializer, HMSBIInitializer$a hMSBIInitializer$a) {
        this(hMSBIInitializer);
    }
}
