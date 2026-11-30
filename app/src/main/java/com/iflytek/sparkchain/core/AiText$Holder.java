package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiText$Holder extends AiDataHolder<AiText$Holder, AiText> {
    private String compress;
    private String encoding;
    private String format;

    private AiText$Holder(String str) {
        super(new AiText(), str);
        this.encoding = AiText.ENCODING_DEFAULT;
        this.compress = AiText.COMPRESS_DEFAULT;
        this.format = AiText.FORMAT_DEFAULT;
    }

    public AiText$Holder compress(String str) {
        this.compress = (String) update(this.compress, str);
        return this;
    }

    public AiText$Holder encoding(String str) {
        this.encoding = (String) update(this.encoding, str);
        return this;
    }

    public AiText$Holder format(String str) {
        this.format = (String) update(this.format, str);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public void paramSync(int i) {
        sync(i, "encoding", this.encoding.getBytes());
        sync(i, "compress", this.compress.getBytes());
        sync(i, "format", this.format.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public c type() {
        return c.TEXT;
    }

    public /* synthetic */ AiText$Holder(String str, AiText$1 aiText$1) {
        this(str);
    }
}
