package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Embedding {
    private Embedding() {
    }

    public static Embedding getInst() {
        return Embedding$b.a();
    }

    public EmbeddingOutput embedding(String str, String str2, String str3) {
        if (str == null) {
            Embedding$EmbeddingOutputImpl embedding$EmbeddingOutputImpl = new Embedding$EmbeddingOutputImpl(this);
            embedding$EmbeddingOutputImpl.setErrCode(18501);
            embedding$EmbeddingOutputImpl.setErrMsg("input is null object");
        }
        return runEmbedding(str, str2, str3);
    }

    public native EmbeddingOutput runEmbedding(String str, String str2, String str3);

    public /* synthetic */ Embedding(Embedding$a embedding$a) {
        this();
    }

    public EmbeddingOutput embedding(String str, String str2) {
        return embedding(str, str2, null);
    }
}
