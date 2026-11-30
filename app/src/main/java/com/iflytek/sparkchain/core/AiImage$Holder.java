package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiImage$Holder extends AiDataHolder<AiImage$Holder, AiImage> {
    private String encoding;

    private AiImage$Holder(String str) {
        super(new AiImage(), str);
        this.encoding = AiImage.ENCODING_DEFAULT;
    }

    public AiImage$Holder encoding(String str) {
        this.encoding = (String) update(this.encoding, str);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public void paramSync(int i) {
        sync(i, "encoding", this.encoding.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public c type() {
        return c.IMAGE;
    }

    public /* synthetic */ AiImage$Holder(String str, AiImage$1 aiImage$1) {
        this(str);
    }
}
