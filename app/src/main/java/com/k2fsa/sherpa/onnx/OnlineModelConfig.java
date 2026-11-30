package com.k2fsa.sherpa.onnx;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineModelConfig {
    private String bpeVocab;
    private boolean debug;
    private String modelType;
    private String modelingUnit;
    private OnlineNeMoCtcModelConfig neMoCtc;
    private int numThreads;
    private OnlineParaformerModelConfig paraformer;
    private String provider;
    private String tokens;
    private OnlineToneCtcModelConfig toneCtc;
    private OnlineTransducerModelConfig transducer;
    private OnlineZipformer2CtcModelConfig zipformer2Ctc;

    public /* synthetic */ OnlineModelConfig(OnlineTransducerModelConfig onlineTransducerModelConfig, OnlineParaformerModelConfig onlineParaformerModelConfig, OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, OnlineToneCtcModelConfig onlineToneCtcModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? new OnlineTransducerModelConfig(null, null, null, null, 15, null) : onlineTransducerModelConfig, (i2 & 2) != 0 ? new OnlineParaformerModelConfig(null, null, 3, null) : onlineParaformerModelConfig, (i2 & 4) != 0 ? new OnlineZipformer2CtcModelConfig(null, 1, null) : onlineZipformer2CtcModelConfig, (i2 & 8) != 0 ? new OnlineNeMoCtcModelConfig(null, 1, null) : onlineNeMoCtcModelConfig, (i2 & 16) != 0 ? new OnlineToneCtcModelConfig(null, 1, null) : onlineToneCtcModelConfig, (i2 & 32) != 0 ? "" : str, (i2 & 64) == 0 ? i : 1, (i2 & bc.d) != 0 ? false : z, (i2 & bc.e) != 0 ? bv.w : str2, (i2 & 512) != 0 ? "" : str3, (i2 & Encrypter.BUFFER_SIZE) != 0 ? "" : str4, (i2 & 2048) != 0 ? "" : str5);
    }

    public static /* synthetic */ OnlineModelConfig copy$default(OnlineModelConfig onlineModelConfig, OnlineTransducerModelConfig onlineTransducerModelConfig, OnlineParaformerModelConfig onlineParaformerModelConfig, OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, OnlineToneCtcModelConfig onlineToneCtcModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            onlineTransducerModelConfig = onlineModelConfig.transducer;
        }
        if ((i2 & 2) != 0) {
            onlineParaformerModelConfig = onlineModelConfig.paraformer;
        }
        if ((i2 & 4) != 0) {
            onlineZipformer2CtcModelConfig = onlineModelConfig.zipformer2Ctc;
        }
        if ((i2 & 8) != 0) {
            onlineNeMoCtcModelConfig = onlineModelConfig.neMoCtc;
        }
        if ((i2 & 16) != 0) {
            onlineToneCtcModelConfig = onlineModelConfig.toneCtc;
        }
        if ((i2 & 32) != 0) {
            str = onlineModelConfig.tokens;
        }
        if ((i2 & 64) != 0) {
            i = onlineModelConfig.numThreads;
        }
        if ((i2 & bc.d) != 0) {
            z = onlineModelConfig.debug;
        }
        if ((i2 & bc.e) != 0) {
            str2 = onlineModelConfig.provider;
        }
        if ((i2 & 512) != 0) {
            str3 = onlineModelConfig.modelType;
        }
        if ((i2 & Encrypter.BUFFER_SIZE) != 0) {
            str4 = onlineModelConfig.modelingUnit;
        }
        if ((i2 & 2048) != 0) {
            str5 = onlineModelConfig.bpeVocab;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        int i3 = i;
        boolean z2 = z;
        OnlineToneCtcModelConfig onlineToneCtcModelConfig2 = onlineToneCtcModelConfig;
        String str10 = str;
        return onlineModelConfig.copy(onlineTransducerModelConfig, onlineParaformerModelConfig, onlineZipformer2CtcModelConfig, onlineNeMoCtcModelConfig, onlineToneCtcModelConfig2, str10, i3, z2, str8, str9, str6, str7);
    }

    public final OnlineTransducerModelConfig component1() {
        return this.transducer;
    }

    public final String component10() {
        return this.modelType;
    }

    public final String component11() {
        return this.modelingUnit;
    }

    public final String component12() {
        return this.bpeVocab;
    }

    public final OnlineParaformerModelConfig component2() {
        return this.paraformer;
    }

    public final OnlineZipformer2CtcModelConfig component3() {
        return this.zipformer2Ctc;
    }

    public final OnlineNeMoCtcModelConfig component4() {
        return this.neMoCtc;
    }

    public final OnlineToneCtcModelConfig component5() {
        return this.toneCtc;
    }

    public final String component6() {
        return this.tokens;
    }

    public final int component7() {
        return this.numThreads;
    }

    public final boolean component8() {
        return this.debug;
    }

    public final String component9() {
        return this.provider;
    }

    public final OnlineModelConfig copy(OnlineTransducerModelConfig onlineTransducerModelConfig, OnlineParaformerModelConfig onlineParaformerModelConfig, OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, OnlineToneCtcModelConfig onlineToneCtcModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5) {
        onlineTransducerModelConfig.getClass();
        onlineParaformerModelConfig.getClass();
        onlineZipformer2CtcModelConfig.getClass();
        onlineNeMoCtcModelConfig.getClass();
        onlineToneCtcModelConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new OnlineModelConfig(onlineTransducerModelConfig, onlineParaformerModelConfig, onlineZipformer2CtcModelConfig, onlineNeMoCtcModelConfig, onlineToneCtcModelConfig, str, i, z, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineModelConfig)) {
            return false;
        }
        OnlineModelConfig onlineModelConfig = (OnlineModelConfig) obj;
        return nc2.a(this.transducer, onlineModelConfig.transducer) && nc2.a(this.paraformer, onlineModelConfig.paraformer) && nc2.a(this.zipformer2Ctc, onlineModelConfig.zipformer2Ctc) && nc2.a(this.neMoCtc, onlineModelConfig.neMoCtc) && nc2.a(this.toneCtc, onlineModelConfig.toneCtc) && nc2.a(this.tokens, onlineModelConfig.tokens) && this.numThreads == onlineModelConfig.numThreads && this.debug == onlineModelConfig.debug && nc2.a(this.provider, onlineModelConfig.provider) && nc2.a(this.modelType, onlineModelConfig.modelType) && nc2.a(this.modelingUnit, onlineModelConfig.modelingUnit) && nc2.a(this.bpeVocab, onlineModelConfig.bpeVocab);
    }

    public final String getBpeVocab() {
        return this.bpeVocab;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final String getModelType() {
        return this.modelType;
    }

    public final String getModelingUnit() {
        return this.modelingUnit;
    }

    public final OnlineNeMoCtcModelConfig getNeMoCtc() {
        return this.neMoCtc;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final OnlineParaformerModelConfig getParaformer() {
        return this.paraformer;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final OnlineToneCtcModelConfig getToneCtc() {
        return this.toneCtc;
    }

    public final OnlineTransducerModelConfig getTransducer() {
        return this.transducer;
    }

    public final OnlineZipformer2CtcModelConfig getZipformer2Ctc() {
        return this.zipformer2Ctc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    public int hashCode() {
        int iHashCode = ((((((((((((this.transducer.hashCode() * 31) + this.paraformer.hashCode()) * 31) + this.zipformer2Ctc.hashCode()) * 31) + this.neMoCtc.hashCode()) * 31) + this.toneCtc.hashCode()) * 31) + this.tokens.hashCode()) * 31) + Integer.hashCode(this.numThreads)) * 31;
        boolean z = this.debug;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((((((iHashCode + r1) * 31) + this.provider.hashCode()) * 31) + this.modelType.hashCode()) * 31) + this.modelingUnit.hashCode()) * 31) + this.bpeVocab.hashCode();
    }

    public final void setBpeVocab(String str) {
        str.getClass();
        this.bpeVocab = str;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setModelType(String str) {
        str.getClass();
        this.modelType = str;
    }

    public final void setModelingUnit(String str) {
        str.getClass();
        this.modelingUnit = str;
    }

    public final void setNeMoCtc(OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig) {
        onlineNeMoCtcModelConfig.getClass();
        this.neMoCtc = onlineNeMoCtcModelConfig;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setParaformer(OnlineParaformerModelConfig onlineParaformerModelConfig) {
        onlineParaformerModelConfig.getClass();
        this.paraformer = onlineParaformerModelConfig;
    }

    public final void setProvider(String str) {
        str.getClass();
        this.provider = str;
    }

    public final void setTokens(String str) {
        str.getClass();
        this.tokens = str;
    }

    public final void setToneCtc(OnlineToneCtcModelConfig onlineToneCtcModelConfig) {
        onlineToneCtcModelConfig.getClass();
        this.toneCtc = onlineToneCtcModelConfig;
    }

    public final void setTransducer(OnlineTransducerModelConfig onlineTransducerModelConfig) {
        onlineTransducerModelConfig.getClass();
        this.transducer = onlineTransducerModelConfig;
    }

    public final void setZipformer2Ctc(OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig) {
        onlineZipformer2CtcModelConfig.getClass();
        this.zipformer2Ctc = onlineZipformer2CtcModelConfig;
    }

    public String toString() {
        return "OnlineModelConfig(transducer=" + this.transducer + ", paraformer=" + this.paraformer + ", zipformer2Ctc=" + this.zipformer2Ctc + ", neMoCtc=" + this.neMoCtc + ", toneCtc=" + this.toneCtc + ", tokens=" + this.tokens + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ", modelType=" + this.modelType + ", modelingUnit=" + this.modelingUnit + ", bpeVocab=" + this.bpeVocab + ')';
    }

    public OnlineModelConfig(OnlineTransducerModelConfig onlineTransducerModelConfig, OnlineParaformerModelConfig onlineParaformerModelConfig, OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, OnlineToneCtcModelConfig onlineToneCtcModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5) {
        onlineTransducerModelConfig.getClass();
        onlineParaformerModelConfig.getClass();
        onlineZipformer2CtcModelConfig.getClass();
        onlineNeMoCtcModelConfig.getClass();
        onlineToneCtcModelConfig.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.transducer = onlineTransducerModelConfig;
        this.paraformer = onlineParaformerModelConfig;
        this.zipformer2Ctc = onlineZipformer2CtcModelConfig;
        this.neMoCtc = onlineNeMoCtcModelConfig;
        this.toneCtc = onlineToneCtcModelConfig;
        this.tokens = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
        this.modelType = str3;
        this.modelingUnit = str4;
        this.bpeVocab = str5;
    }

    public OnlineModelConfig() {
        this(null, null, null, null, null, null, 0, false, null, null, null, null, 4095, null);
    }
}
