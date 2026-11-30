package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import defpackage.xm5;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PersonalVoiceSynthesisRequest extends SpeechSynthesisRequest {
    public PersonalVoiceSynthesisRequest(SpeechSynthesisRequest$SpeechSynthesisRequestInputType speechSynthesisRequest$SpeechSynthesisRequestInputType, String str, String str2) {
        super(speechSynthesisRequest$SpeechSynthesisRequestInputType);
        if (speechSynthesisRequest$SpeechSynthesisRequestInputType != SpeechSynthesisRequest$SpeechSynthesisRequestInputType.TextStream) {
            zu.a("Only text streaming is supported for personal voice synthesis.");
            throw null;
        }
        if (str == null || str.isEmpty()) {
            xm5.a("personalVoiceName cannot be null or empty");
            throw null;
        }
        if (str2 == null || str2.isEmpty()) {
            xm5.a("modelName cannot be null or empty");
            throw null;
        }
        Contracts.throwIfFail(setVoice(getRequestHandle(), null, str, str2));
    }

    private final native int setVoice(SafeHandle safeHandle, String str, String str2, String str3);
}
