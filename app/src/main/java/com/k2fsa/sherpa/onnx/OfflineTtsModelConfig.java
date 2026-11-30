package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineTtsModelConfig {
    private boolean debug;
    private OfflineTtsKittenModelConfig kitten;
    private OfflineTtsKokoroModelConfig kokoro;
    private OfflineTtsMatchaModelConfig matcha;
    private int numThreads;
    private OfflineTtsPocketModelConfig pocket;
    private String provider;
    private OfflineTtsSupertonicModelConfig supertonic;
    private OfflineTtsVitsModelConfig vits;
    private OfflineTtsZipVoiceModelConfig zipvoice;

    public /* synthetic */ OfflineTtsModelConfig(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsZipVoiceModelConfig offlineTtsZipVoiceModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, OfflineTtsPocketModelConfig offlineTtsPocketModelConfig, OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig, int i, boolean z, String str, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new OfflineTtsVitsModelConfig(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 255, null) : offlineTtsVitsModelConfig, (i2 & 2) != 0 ? new OfflineTtsMatchaModelConfig(null, null, null, null, null, null, 0.0f, 0.0f, 255, null) : offlineTtsMatchaModelConfig, (i2 & 4) != 0 ? new OfflineTtsKokoroModelConfig(null, null, null, null, null, null, null, 0.0f, 255, null) : offlineTtsKokoroModelConfig, (i2 & 8) != 0 ? new OfflineTtsZipVoiceModelConfig(null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 1023, null) : offlineTtsZipVoiceModelConfig, (i2 & 16) != 0 ? new OfflineTtsKittenModelConfig(null, null, null, null, 0.0f, 31, null) : offlineTtsKittenModelConfig, (i2 & 32) != 0 ? new OfflineTtsPocketModelConfig(null, null, null, null, null, null, null, 0, 255, null) : offlineTtsPocketModelConfig, (i2 & 64) != 0 ? new OfflineTtsSupertonicModelConfig((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (ts0) null) : offlineTtsSupertonicModelConfig, (i2 & bc.d) != 0 ? 1 : i, (i2 & bc.e) != 0 ? false : z, (i2 & 512) != 0 ? bv.w : str);
    }

    public static /* synthetic */ OfflineTtsModelConfig copy$default(OfflineTtsModelConfig offlineTtsModelConfig, OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsZipVoiceModelConfig offlineTtsZipVoiceModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, OfflineTtsPocketModelConfig offlineTtsPocketModelConfig, OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineTtsVitsModelConfig = offlineTtsModelConfig.vits;
        }
        if ((i2 & 2) != 0) {
            offlineTtsMatchaModelConfig = offlineTtsModelConfig.matcha;
        }
        if ((i2 & 4) != 0) {
            offlineTtsKokoroModelConfig = offlineTtsModelConfig.kokoro;
        }
        if ((i2 & 8) != 0) {
            offlineTtsZipVoiceModelConfig = offlineTtsModelConfig.zipvoice;
        }
        if ((i2 & 16) != 0) {
            offlineTtsKittenModelConfig = offlineTtsModelConfig.kitten;
        }
        if ((i2 & 32) != 0) {
            offlineTtsPocketModelConfig = offlineTtsModelConfig.pocket;
        }
        if ((i2 & 64) != 0) {
            offlineTtsSupertonicModelConfig = offlineTtsModelConfig.supertonic;
        }
        if ((i2 & bc.d) != 0) {
            i = offlineTtsModelConfig.numThreads;
        }
        if ((i2 & bc.e) != 0) {
            z = offlineTtsModelConfig.debug;
        }
        if ((i2 & 512) != 0) {
            str = offlineTtsModelConfig.provider;
        }
        boolean z2 = z;
        String str2 = str;
        OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig2 = offlineTtsSupertonicModelConfig;
        int i3 = i;
        OfflineTtsKittenModelConfig offlineTtsKittenModelConfig2 = offlineTtsKittenModelConfig;
        OfflineTtsPocketModelConfig offlineTtsPocketModelConfig2 = offlineTtsPocketModelConfig;
        return offlineTtsModelConfig.copy(offlineTtsVitsModelConfig, offlineTtsMatchaModelConfig, offlineTtsKokoroModelConfig, offlineTtsZipVoiceModelConfig, offlineTtsKittenModelConfig2, offlineTtsPocketModelConfig2, offlineTtsSupertonicModelConfig2, i3, z2, str2);
    }

    public final OfflineTtsVitsModelConfig component1() {
        return this.vits;
    }

    public final String component10() {
        return this.provider;
    }

    public final OfflineTtsMatchaModelConfig component2() {
        return this.matcha;
    }

    public final OfflineTtsKokoroModelConfig component3() {
        return this.kokoro;
    }

    public final OfflineTtsZipVoiceModelConfig component4() {
        return this.zipvoice;
    }

    public final OfflineTtsKittenModelConfig component5() {
        return this.kitten;
    }

    public final OfflineTtsPocketModelConfig component6() {
        return this.pocket;
    }

    public final OfflineTtsSupertonicModelConfig component7() {
        return this.supertonic;
    }

    public final int component8() {
        return this.numThreads;
    }

    public final boolean component9() {
        return this.debug;
    }

    public final OfflineTtsModelConfig copy(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsZipVoiceModelConfig offlineTtsZipVoiceModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, OfflineTtsPocketModelConfig offlineTtsPocketModelConfig, OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig, int i, boolean z, String str) {
        offlineTtsVitsModelConfig.getClass();
        offlineTtsMatchaModelConfig.getClass();
        offlineTtsKokoroModelConfig.getClass();
        offlineTtsZipVoiceModelConfig.getClass();
        offlineTtsKittenModelConfig.getClass();
        offlineTtsPocketModelConfig.getClass();
        offlineTtsSupertonicModelConfig.getClass();
        str.getClass();
        return new OfflineTtsModelConfig(offlineTtsVitsModelConfig, offlineTtsMatchaModelConfig, offlineTtsKokoroModelConfig, offlineTtsZipVoiceModelConfig, offlineTtsKittenModelConfig, offlineTtsPocketModelConfig, offlineTtsSupertonicModelConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsModelConfig)) {
            return false;
        }
        OfflineTtsModelConfig offlineTtsModelConfig = (OfflineTtsModelConfig) obj;
        return nc2.a(this.vits, offlineTtsModelConfig.vits) && nc2.a(this.matcha, offlineTtsModelConfig.matcha) && nc2.a(this.kokoro, offlineTtsModelConfig.kokoro) && nc2.a(this.zipvoice, offlineTtsModelConfig.zipvoice) && nc2.a(this.kitten, offlineTtsModelConfig.kitten) && nc2.a(this.pocket, offlineTtsModelConfig.pocket) && nc2.a(this.supertonic, offlineTtsModelConfig.supertonic) && this.numThreads == offlineTtsModelConfig.numThreads && this.debug == offlineTtsModelConfig.debug && nc2.a(this.provider, offlineTtsModelConfig.provider);
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final OfflineTtsKittenModelConfig getKitten() {
        return this.kitten;
    }

    public final OfflineTtsKokoroModelConfig getKokoro() {
        return this.kokoro;
    }

    public final OfflineTtsMatchaModelConfig getMatcha() {
        return this.matcha;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final OfflineTtsPocketModelConfig getPocket() {
        return this.pocket;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final OfflineTtsSupertonicModelConfig getSupertonic() {
        return this.supertonic;
    }

    public final OfflineTtsVitsModelConfig getVits() {
        return this.vits;
    }

    public final OfflineTtsZipVoiceModelConfig getZipvoice() {
        return this.zipvoice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    public int hashCode() {
        int iHashCode = ((((((((((((((this.vits.hashCode() * 31) + this.matcha.hashCode()) * 31) + this.kokoro.hashCode()) * 31) + this.zipvoice.hashCode()) * 31) + this.kitten.hashCode()) * 31) + this.pocket.hashCode()) * 31) + this.supertonic.hashCode()) * 31) + Integer.hashCode(this.numThreads)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.provider.hashCode();
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setKitten(OfflineTtsKittenModelConfig offlineTtsKittenModelConfig) {
        offlineTtsKittenModelConfig.getClass();
        this.kitten = offlineTtsKittenModelConfig;
    }

    public final void setKokoro(OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig) {
        offlineTtsKokoroModelConfig.getClass();
        this.kokoro = offlineTtsKokoroModelConfig;
    }

    public final void setMatcha(OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig) {
        offlineTtsMatchaModelConfig.getClass();
        this.matcha = offlineTtsMatchaModelConfig;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setPocket(OfflineTtsPocketModelConfig offlineTtsPocketModelConfig) {
        offlineTtsPocketModelConfig.getClass();
        this.pocket = offlineTtsPocketModelConfig;
    }

    public final void setProvider(String str) {
        str.getClass();
        this.provider = str;
    }

    public final void setSupertonic(OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig) {
        offlineTtsSupertonicModelConfig.getClass();
        this.supertonic = offlineTtsSupertonicModelConfig;
    }

    public final void setVits(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig) {
        offlineTtsVitsModelConfig.getClass();
        this.vits = offlineTtsVitsModelConfig;
    }

    public final void setZipvoice(OfflineTtsZipVoiceModelConfig offlineTtsZipVoiceModelConfig) {
        offlineTtsZipVoiceModelConfig.getClass();
        this.zipvoice = offlineTtsZipVoiceModelConfig;
    }

    public String toString() {
        return "OfflineTtsModelConfig(vits=" + this.vits + ", matcha=" + this.matcha + ", kokoro=" + this.kokoro + ", zipvoice=" + this.zipvoice + ", kitten=" + this.kitten + ", pocket=" + this.pocket + ", supertonic=" + this.supertonic + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public OfflineTtsModelConfig(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsZipVoiceModelConfig offlineTtsZipVoiceModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, OfflineTtsPocketModelConfig offlineTtsPocketModelConfig, OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig, int i, boolean z, String str) {
        offlineTtsVitsModelConfig.getClass();
        offlineTtsMatchaModelConfig.getClass();
        offlineTtsKokoroModelConfig.getClass();
        offlineTtsZipVoiceModelConfig.getClass();
        offlineTtsKittenModelConfig.getClass();
        offlineTtsPocketModelConfig.getClass();
        offlineTtsSupertonicModelConfig.getClass();
        str.getClass();
        this.vits = offlineTtsVitsModelConfig;
        this.matcha = offlineTtsMatchaModelConfig;
        this.kokoro = offlineTtsKokoroModelConfig;
        this.zipvoice = offlineTtsZipVoiceModelConfig;
        this.kitten = offlineTtsKittenModelConfig;
        this.pocket = offlineTtsPocketModelConfig;
        this.supertonic = offlineTtsSupertonicModelConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public OfflineTtsModelConfig() {
        this(null, null, null, null, null, null, null, 0, false, null, 1023, null);
    }
}
