package com.microsoft.cognitiveservices.speech.util;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HttpClient$FutureShim extends FutureTask<Boolean> {
    public HttpClient$FutureShim(Request request) {
        super(request, Boolean.TRUE);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return super.cancel(z);
    }
}
