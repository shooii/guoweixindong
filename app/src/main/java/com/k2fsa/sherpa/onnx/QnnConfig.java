package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class QnnConfig {
    private String backendLib;
    private String contextBinary;
    private String systemLib;

    public /* synthetic */ QnnConfig(String str, String str2, String str3, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ QnnConfig copy$default(QnnConfig qnnConfig, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qnnConfig.backendLib;
        }
        if ((i & 2) != 0) {
            str2 = qnnConfig.contextBinary;
        }
        if ((i & 4) != 0) {
            str3 = qnnConfig.systemLib;
        }
        return qnnConfig.copy(str, str2, str3);
    }

    public final String component1() {
        return this.backendLib;
    }

    public final String component2() {
        return this.contextBinary;
    }

    public final String component3() {
        return this.systemLib;
    }

    public final QnnConfig copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new QnnConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QnnConfig)) {
            return false;
        }
        QnnConfig qnnConfig = (QnnConfig) obj;
        return nc2.a(this.backendLib, qnnConfig.backendLib) && nc2.a(this.contextBinary, qnnConfig.contextBinary) && nc2.a(this.systemLib, qnnConfig.systemLib);
    }

    public final String getBackendLib() {
        return this.backendLib;
    }

    public final String getContextBinary() {
        return this.contextBinary;
    }

    public final String getSystemLib() {
        return this.systemLib;
    }

    public int hashCode() {
        return (((this.backendLib.hashCode() * 31) + this.contextBinary.hashCode()) * 31) + this.systemLib.hashCode();
    }

    public final void setBackendLib(String str) {
        str.getClass();
        this.backendLib = str;
    }

    public final void setContextBinary(String str) {
        str.getClass();
        this.contextBinary = str;
    }

    public final void setSystemLib(String str) {
        str.getClass();
        this.systemLib = str;
    }

    public String toString() {
        return "QnnConfig(backendLib=" + this.backendLib + ", contextBinary=" + this.contextBinary + ", systemLib=" + this.systemLib + ')';
    }

    public QnnConfig(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.backendLib = str;
        this.contextBinary = str2;
        this.systemLib = str3;
    }

    public QnnConfig() {
        this(null, null, null, 7, null);
    }
}
