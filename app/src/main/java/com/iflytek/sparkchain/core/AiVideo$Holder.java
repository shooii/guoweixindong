package com.iflytek.sparkchain.core;

import java.security.InvalidParameterException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiVideo$Holder extends AiDataHolder<AiVideo$Holder, AiVideo> {
    private String encoding;
    private int frameRate;
    private int height;
    private int width;

    public AiVideo$Holder(String str) {
        super(new AiVideo(), str);
        this.encoding = AiVideo.ENCODING_DEFAULT;
        this.frameRate = -1;
        this.width = -1;
        this.height = -1;
    }

    public AiVideo$Holder encoding(String str) {
        this.encoding = (String) update(this.encoding, str);
        return this;
    }

    public AiVideo$Holder frameRate(int i) {
        this.frameRate = ((Integer) update(Integer.valueOf(this.frameRate), Integer.valueOf(i))).intValue();
        return this;
    }

    public AiVideo$Holder height(int i) {
        this.height = ((Integer) update(Integer.valueOf(this.height), Integer.valueOf(i))).intValue();
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public void paramSync(int i) {
        sync(i, "encoding", this.encoding.getBytes());
        sync(i, "frame_rate", Integer.valueOf(this.frameRate));
        sync(i, "width", Integer.valueOf(this.width));
        sync(i, "height", Integer.valueOf(this.height));
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public c type() {
        return c.VIDEO;
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public AiVideo valid() {
        super.valid();
        if (this.frameRate == -1 || this.width == -1 || this.height == -1) {
            throw new InvalidParameterException();
        }
        return (AiVideo) this.object;
    }

    public AiVideo$Holder width(int i) {
        this.width = ((Integer) update(Integer.valueOf(this.width), Integer.valueOf(i))).intValue();
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiDataHolder
    public /* bridge */ /* synthetic */ a valid() {
        return valid();
    }
}
