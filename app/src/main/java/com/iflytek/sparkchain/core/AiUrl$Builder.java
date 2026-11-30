package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiUrl$Builder {
    String url;
    boolean ssl = false;
    int port = 0;

    public AiUrl build() {
        return new AiUrl(this, null);
    }

    public AiUrl$Builder port(int i) {
        this.port = i;
        return this;
    }

    public AiUrl$Builder ssl(boolean z) {
        this.ssl = z;
        return this;
    }

    public AiUrl$Builder url(String str) {
        this.url = str;
        return this;
    }
}
