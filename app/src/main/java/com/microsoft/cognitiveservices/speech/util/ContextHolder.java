package com.microsoft.cognitiveservices.speech.util;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ContextHolder {
    private static volatile ContextHolder instance;
    private Context appContext;

    private ContextHolder() {
    }

    public static synchronized ContextHolder getInstance() {
        try {
            if (instance == null) {
                instance = new ContextHolder();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public Context getContext() {
        return this.appContext;
    }

    public void setContext(Context context) {
        this.appContext = context != null ? context.getApplicationContext() : null;
    }
}
