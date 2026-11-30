package com.huawei.agconnect;

import android.content.Context;
import com.huawei.agconnect.core.a.b;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AGConnectInstance {
    public static AGConnectInstance buildInstance(AGConnectOptions aGConnectOptions) {
        return b.a(aGConnectOptions);
    }

    public static AGConnectInstance getInstance() {
        return b.a();
    }

    public static void initialize(Context context) {
        b.a(context);
    }

    public abstract Context getContext();

    public abstract String getIdentifier();

    public abstract AGConnectOptions getOptions();

    public abstract <T> T getService(Class<? super T> cls);

    public static void initialize(Context context, AGConnectOptionsBuilder aGConnectOptionsBuilder) {
        b.a(context, aGConnectOptionsBuilder);
    }

    public static AGConnectInstance getInstance(String str) {
        return b.a(str);
    }
}
