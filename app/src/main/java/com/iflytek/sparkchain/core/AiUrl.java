package com.iflytek.sparkchain.core;

import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiUrl {
    boolean ssl;
    String url;

    private AiUrl(AiUrl$Builder aiUrl$Builder) {
        this.url = aiUrl$Builder.url;
        this.ssl = aiUrl$Builder.ssl;
    }

    public static AiUrl$Builder builder() {
        return new AiUrl$Builder();
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSsl() {
        return this.ssl;
    }

    public String toJson(String str) throws MalformedURLException {
        URL url = new URL(this.url);
        StringBuilder sb = new StringBuilder("{\"");
        String str2 = String.format("{\"host\":\"%s\",\"path\":\"%s\",\"ssl\":%s,\"port\":%d}", url.getHost(), url.getPath(), url.getProtocol().equals("https") ? "true" : "false", Integer.valueOf(url.getPort() > 0 ? url.getPort() : url.getDefaultPort()));
        sb.append(str);
        sb.append("\":");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public /* synthetic */ AiUrl(AiUrl$Builder aiUrl$Builder, AiUrl$1 aiUrl$1) {
        this(aiUrl$Builder);
    }
}
