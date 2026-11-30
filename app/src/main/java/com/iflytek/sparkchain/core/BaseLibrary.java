package com.iflytek.sparkchain.core;

import android.app.Activity;
import android.content.Context;
import com.iflytek.sparkchain.media.PcmPlayerHelper;
import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.SimplePlayerHelper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class BaseLibrary {
    public Context getContext() {
        return Auth.c().a();
    }

    public String getDeviceId() {
        return Auth.c().b();
    }

    public void init(Context context, BaseLibrary$Params baseLibrary$Params) {
        Auth.c().a(context);
        Auth.c().b(context, baseLibrary$Params);
    }

    @Deprecated
    public void initEntry(Activity activity, BaseLibrary$Params baseLibrary$Params) {
        Auth.c().a(activity);
        Auth.c().a(activity.getApplicationContext(), baseLibrary$Params);
    }

    public abstract void registerListener(AiResponseListener aiResponseListener);

    public void unInit() {
        RecorderHelper.getInst().stop();
        PcmPlayerHelper.getInst().release();
        SimplePlayerHelper.getInst().release();
        Auth.c().a((Context) null);
        Auth.c().release();
    }

    public void init(Activity activity, BaseLibrary$Params baseLibrary$Params) {
        init(activity.getBaseContext(), baseLibrary$Params);
    }

    @Deprecated
    public void initEntry(Context context, BaseLibrary$Params baseLibrary$Params) {
        init(context, baseLibrary$Params);
    }
}
