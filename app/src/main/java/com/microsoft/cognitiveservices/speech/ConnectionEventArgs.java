package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ConnectionEventArgs extends SessionEventArgs {
    public ConnectionEventArgs(long j) {
        super(j);
        storeEventData(false);
    }

    private void storeEventData(boolean z) {
        if (z) {
            super.close();
        }
    }

    public ConnectionEventArgs(long j, boolean z) {
        super(j);
        storeEventData(z);
    }
}
