package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cj2 implements Serializable {
    private String enName;
    private String name;
    private String speechCode;
    private String translateCode;

    public cj2(String str, String str2, String str3, String str4) {
        this.name = str;
        this.enName = str2;
        this.speechCode = str3;
        this.translateCode = str4;
    }

    public String getEnName() {
        return this.enName;
    }

    public String getName() {
        return this.name;
    }

    public String getSpeechCode() {
        return this.speechCode;
    }

    public String getTranslateCode() {
        return this.translateCode;
    }

    public String toString() {
        return "LanguageModel{name='" + this.name + "', enName='" + this.enName + "', speechCode='" + this.speechCode + "', translateCode='" + this.translateCode + "'}";
    }
}
