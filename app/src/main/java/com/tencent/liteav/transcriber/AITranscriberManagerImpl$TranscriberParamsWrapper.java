package com.tencent.liteav.transcriber;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AITranscriberManagerImpl$TranscriberParamsWrapper {
    private AITranscriberManager$TranscriberParams a;

    public AITranscriberManagerImpl$TranscriberParamsWrapper(AITranscriberManager$TranscriberParams aITranscriberManager$TranscriberParams) {
        this.a = aITranscriberManager$TranscriberParams;
    }

    public String getSourceLanguage() {
        return this.a.sourceLanguage;
    }

    public String getTranscriberRobotId() {
        return this.a.transcriberRobotId;
    }

    public String[] getTranslationLanguages() {
        List<String> list = this.a.translationLanguages;
        if (list == null) {
            return null;
        }
        return (String[]) list.toArray(new String[0]);
    }

    public String[] getUserIdsToTranscribe() {
        List<String> list = this.a.userIdsToTranscribe;
        if (list == null) {
            return null;
        }
        return (String[]) list.toArray(new String[0]);
    }
}
