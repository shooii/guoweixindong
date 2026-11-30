package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KeywordRecognizer implements AutoCloseable {
    static Set<KeywordRecognizer> keywordRecognizerObjects = Collections.synchronizedSet(new HashSet());
    private AudioConfig audioInputKeepAlive;
    public final EventHandlerImpl<SpeechRecognitionCanceledEventArgs> canceled;
    private boolean disposed;
    private AtomicInteger eventCounter;
    private PropertyCollection propertyHandle;
    private SafeHandle recoHandle;
    public final EventHandlerImpl<KeywordRecognitionEventArgs> recognized;

    public KeywordRecognizer(AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.recognized = new EventHandlerImpl<>(atomicInteger);
        this.canceled = new EventHandlerImpl<>(this.eventCounter);
        this.recoHandle = null;
        this.audioInputKeepAlive = null;
        this.propertyHandle = null;
        this.disposed = false;
        this.recoHandle = new SafeHandle(0L, SafeHandleType.KeywordRecognizer);
        Contracts.throwIfFail(createKeywordRecognizerFromConfig(this.recoHandle, audioConfig != null ? audioConfig.getImpl() : null));
        this.audioInputKeepAlive = audioConfig;
        initialize();
    }

    public static /* synthetic */ SafeHandle access$000(KeywordRecognizer keywordRecognizer) {
        return keywordRecognizer.recoHandle;
    }

    public static /* synthetic */ long access$100(KeywordRecognizer keywordRecognizer, SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef) {
        return keywordRecognizer.recognizeOnce(safeHandle, safeHandle2, intRef);
    }

    public static /* synthetic */ long access$200(KeywordRecognizer keywordRecognizer, SafeHandle safeHandle) {
        return keywordRecognizer.stopRecognition(safeHandle);
    }

    public static /* synthetic */ long access$300(KeywordRecognizer keywordRecognizer, long j) {
        return keywordRecognizer.recognizedSetCallback(j);
    }

    public static /* synthetic */ long access$400(KeywordRecognizer keywordRecognizer, long j) {
        return keywordRecognizer.canceledSetCallback(j);
    }

    private void canceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            SpeechRecognitionCanceledEventArgs speechRecognitionCanceledEventArgs = new SpeechRecognitionCanceledEventArgs(j, true);
            EventHandlerImpl<SpeechRecognitionCanceledEventArgs> eventHandlerImpl = this.canceled;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechRecognitionCanceledEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long canceledSetCallback(long j);

    private final native long createKeywordRecognizerFromConfig(SafeHandle safeHandle, SafeHandle safeHandle2);

    private void dispose(boolean z) {
        if (!this.disposed && z) {
            PropertyCollection propertyCollection = this.propertyHandle;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.propertyHandle = null;
            }
            SafeHandle safeHandle = this.recoHandle;
            if (safeHandle != null) {
                safeHandle.close();
                this.recoHandle = null;
            }
            this.audioInputKeepAlive = null;
            keywordRecognizerObjects.remove(this);
            AsyncThreadService.shutdown();
            this.disposed = true;
        }
    }

    private final native long getPropertyBagFromRecognizerHandle(SafeHandle safeHandle, IntRef intRef);

    private void initialize() {
        AsyncThreadService.initialize();
        this.recognized.updateNotificationOnConnected(new KeywordRecognizer$3(this, this));
        this.canceled.updateNotificationOnConnected(new KeywordRecognizer$4(this, this));
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromRecognizerHandle(this.recoHandle, intRef));
        this.propertyHandle = new PropertyCollection(intRef);
    }

    private final native long recognizeOnce(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    private void recognizedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            KeywordRecognitionEventArgs keywordRecognitionEventArgs = new KeywordRecognitionEventArgs(j, true);
            EventHandlerImpl<KeywordRecognitionEventArgs> eventHandlerImpl = this.recognized;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, keywordRecognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long recognizedSetCallback(long j);

    private final native long stopRecognition(SafeHandle safeHandle);

    @Override // java.lang.AutoCloseable
    public void close() {
        dispose(true);
    }

    public SafeHandle getImpl() {
        return this.recoHandle;
    }

    public PropertyCollection getProperties() {
        return this.propertyHandle;
    }

    public Future<KeywordRecognitionResult> recognizeOnceAsync(KeywordRecognitionModel keywordRecognitionModel) {
        return AsyncThreadService.submit(new KeywordRecognizer$1(this, keywordRecognitionModel));
    }

    public Future<Void> stopRecognitionAsync() {
        return AsyncThreadService.submit(new KeywordRecognizer$2(this, this));
    }
}
