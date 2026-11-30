package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class HomophoneReplacerConfig {
    private String dictDir;
    private String lexicon;
    private String ruleFsts;

    public /* synthetic */ HomophoneReplacerConfig(String str, String str2, String str3, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ HomophoneReplacerConfig copy$default(HomophoneReplacerConfig homophoneReplacerConfig, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = homophoneReplacerConfig.dictDir;
        }
        if ((i & 2) != 0) {
            str2 = homophoneReplacerConfig.lexicon;
        }
        if ((i & 4) != 0) {
            str3 = homophoneReplacerConfig.ruleFsts;
        }
        return homophoneReplacerConfig.copy(str, str2, str3);
    }

    public final String component1() {
        return this.dictDir;
    }

    public final String component2() {
        return this.lexicon;
    }

    public final String component3() {
        return this.ruleFsts;
    }

    public final HomophoneReplacerConfig copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new HomophoneReplacerConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomophoneReplacerConfig)) {
            return false;
        }
        HomophoneReplacerConfig homophoneReplacerConfig = (HomophoneReplacerConfig) obj;
        return nc2.a(this.dictDir, homophoneReplacerConfig.dictDir) && nc2.a(this.lexicon, homophoneReplacerConfig.lexicon) && nc2.a(this.ruleFsts, homophoneReplacerConfig.ruleFsts);
    }

    public final String getDictDir() {
        return this.dictDir;
    }

    public final String getLexicon() {
        return this.lexicon;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    public int hashCode() {
        return (((this.dictDir.hashCode() * 31) + this.lexicon.hashCode()) * 31) + this.ruleFsts.hashCode();
    }

    public final void setDictDir(String str) {
        str.getClass();
        this.dictDir = str;
    }

    public final void setLexicon(String str) {
        str.getClass();
        this.lexicon = str;
    }

    public final void setRuleFsts(String str) {
        str.getClass();
        this.ruleFsts = str;
    }

    public String toString() {
        return "HomophoneReplacerConfig(dictDir=" + this.dictDir + ", lexicon=" + this.lexicon + ", ruleFsts=" + this.ruleFsts + ')';
    }

    public HomophoneReplacerConfig(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.dictDir = str;
        this.lexicon = str2;
        this.ruleFsts = str3;
    }

    public HomophoneReplacerConfig() {
        this(null, null, null, 7, null);
    }
}
