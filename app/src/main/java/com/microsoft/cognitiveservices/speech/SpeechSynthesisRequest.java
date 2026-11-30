package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import defpackage.lj5;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesisRequest implements AutoCloseable {
    private SpeechSynthesisRequest$SpeechSynthesisInputStream inputStream;
    private PropertyCollection properties;
    private SafeHandle requestHandle;

    public SpeechSynthesisRequest(SpeechSynthesisRequest$SpeechSynthesisRequestInputType speechSynthesisRequest$SpeechSynthesisRequestInputType) {
        this.requestHandle = null;
        if (speechSynthesisRequest$SpeechSynthesisRequestInputType != SpeechSynthesisRequest$SpeechSynthesisRequestInputType.TextStream) {
            zu.a("Only text streaming is supported in this version.");
            throw null;
        }
        SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.SynthesisRequest);
        this.requestHandle = safeHandle;
        Contracts.throwIfFail(createRequest(safeHandle));
        this.inputStream = new SpeechSynthesisRequest$SpeechSynthesisInputStream(this, this);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.requestHandle, intRef));
        this.properties = new PropertyCollection(intRef);
    }

    private final native long createRequest(SafeHandle safeHandle);

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    private final native void releaseRequest(SafeHandle safeHandle);

    private final native long requestFinish(SafeHandle safeHandle);

    private final native long requestSendTextPiece(SafeHandle safeHandle, String str);

    @Override // java.lang.AutoCloseable
    public void close() {
        SpeechSynthesisRequest$SpeechSynthesisInputStream speechSynthesisRequest$SpeechSynthesisInputStream = this.inputStream;
        if (speechSynthesisRequest$SpeechSynthesisInputStream != null) {
            speechSynthesisRequest$SpeechSynthesisInputStream.close();
            this.inputStream = null;
        }
        PropertyCollection propertyCollection = this.properties;
        if (propertyCollection != null) {
            propertyCollection.close();
            this.properties = null;
        }
        SafeHandle safeHandle = this.requestHandle;
        if (safeHandle != null) {
            releaseRequest(safeHandle);
            this.requestHandle = null;
        }
    }

    public void finishInput() {
        Contracts.throwIfFail(requestFinish(this.requestHandle));
    }

    public SpeechSynthesisRequest$SpeechSynthesisInputStream getInputStream() {
        return this.inputStream;
    }

    public SafeHandle getRequestHandle() {
        return this.requestHandle;
    }

    public void sendTextPiece(String str) {
        if (str != null) {
            Contracts.throwIfFail(requestSendTextPiece(this.requestHandle, str));
        } else {
            lj5.a("text cannot be null");
        }
    }

    public void setPitch(String str) {
        this.properties.setProperty(PropertyId.SpeechSynthesisRequest_Pitch, str);
    }

    public void setRate(String str) {
        this.properties.setProperty(PropertyId.SpeechSynthesisRequest_Rate, str);
    }

    public void setStyle(String str) {
        this.properties.setProperty(PropertyId.SpeechSynthesisRequest_Style, str);
    }

    public void setTemperature(double d) {
        this.properties.setProperty(PropertyId.SpeechSynthesisRequest_Temperature, String.valueOf(d));
    }

    public void setVolume(String str) {
        this.properties.setProperty(PropertyId.SpeechSynthesisRequest_Volume, str);
    }
}
