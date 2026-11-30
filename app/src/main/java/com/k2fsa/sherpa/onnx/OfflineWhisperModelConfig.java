package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineWhisperModelConfig {
    private String decoder;
    private boolean enableSegmentTimestamps;
    private boolean enableTokenTimestamps;
    private String encoder;
    private String language;
    private int tailPaddings;
    private String task;

    public /* synthetic */ OfflineWhisperModelConfig(String str, String str2, String str3, String str4, int i, boolean z, boolean z2, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "en" : str3, (i2 & 8) != 0 ? "transcribe" : str4, (i2 & 16) != 0 ? 1000 : i, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2);
    }

    public static /* synthetic */ OfflineWhisperModelConfig copy$default(OfflineWhisperModelConfig offlineWhisperModelConfig, String str, String str2, String str3, String str4, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offlineWhisperModelConfig.encoder;
        }
        if ((i2 & 2) != 0) {
            str2 = offlineWhisperModelConfig.decoder;
        }
        if ((i2 & 4) != 0) {
            str3 = offlineWhisperModelConfig.language;
        }
        if ((i2 & 8) != 0) {
            str4 = offlineWhisperModelConfig.task;
        }
        if ((i2 & 16) != 0) {
            i = offlineWhisperModelConfig.tailPaddings;
        }
        if ((i2 & 32) != 0) {
            z = offlineWhisperModelConfig.enableTokenTimestamps;
        }
        if ((i2 & 64) != 0) {
            z2 = offlineWhisperModelConfig.enableSegmentTimestamps;
        }
        boolean z3 = z;
        boolean z4 = z2;
        int i3 = i;
        String str5 = str3;
        return offlineWhisperModelConfig.copy(str, str2, str5, str4, i3, z3, z4);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final String component3() {
        return this.language;
    }

    public final String component4() {
        return this.task;
    }

    public final int component5() {
        return this.tailPaddings;
    }

    public final boolean component6() {
        return this.enableTokenTimestamps;
    }

    public final boolean component7() {
        return this.enableSegmentTimestamps;
    }

    public final OfflineWhisperModelConfig copy(String str, String str2, String str3, String str4, int i, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new OfflineWhisperModelConfig(str, str2, str3, str4, i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineWhisperModelConfig)) {
            return false;
        }
        OfflineWhisperModelConfig offlineWhisperModelConfig = (OfflineWhisperModelConfig) obj;
        return nc2.a(this.encoder, offlineWhisperModelConfig.encoder) && nc2.a(this.decoder, offlineWhisperModelConfig.decoder) && nc2.a(this.language, offlineWhisperModelConfig.language) && nc2.a(this.task, offlineWhisperModelConfig.task) && this.tailPaddings == offlineWhisperModelConfig.tailPaddings && this.enableTokenTimestamps == offlineWhisperModelConfig.enableTokenTimestamps && this.enableSegmentTimestamps == offlineWhisperModelConfig.enableSegmentTimestamps;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final boolean getEnableSegmentTimestamps() {
        return this.enableSegmentTimestamps;
    }

    public final boolean getEnableTokenTimestamps() {
        return this.enableTokenTimestamps;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getTailPaddings() {
        return this.tailPaddings;
    }

    public final String getTask() {
        return this.task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.language.hashCode()) * 31) + this.task.hashCode()) * 31) + Integer.hashCode(this.tailPaddings)) * 31;
        boolean z = this.enableTokenTimestamps;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.enableSegmentTimestamps;
        return i + (z2 ? 1 : z2);
    }

    public final void setDecoder(String str) {
        str.getClass();
        this.decoder = str;
    }

    public final void setEnableSegmentTimestamps(boolean z) {
        this.enableSegmentTimestamps = z;
    }

    public final void setEnableTokenTimestamps(boolean z) {
        this.enableTokenTimestamps = z;
    }

    public final void setEncoder(String str) {
        str.getClass();
        this.encoder = str;
    }

    public final void setLanguage(String str) {
        str.getClass();
        this.language = str;
    }

    public final void setTailPaddings(int i) {
        this.tailPaddings = i;
    }

    public final void setTask(String str) {
        str.getClass();
        this.task = str;
    }

    public String toString() {
        return "OfflineWhisperModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", language=" + this.language + ", task=" + this.task + ", tailPaddings=" + this.tailPaddings + ", enableTokenTimestamps=" + this.enableTokenTimestamps + ", enableSegmentTimestamps=" + this.enableSegmentTimestamps + ')';
    }

    public OfflineWhisperModelConfig(String str, String str2, String str3, String str4, int i, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.encoder = str;
        this.decoder = str2;
        this.language = str3;
        this.task = str4;
        this.tailPaddings = i;
        this.enableTokenTimestamps = z;
        this.enableSegmentTimestamps = z2;
    }

    public OfflineWhisperModelConfig() {
        this(null, null, null, null, 0, false, false, 127, null);
    }
}
