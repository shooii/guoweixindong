package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import defpackage.s05;
import defpackage.uk5;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer implements AutoCloseable {
    protected static final String AUTH_TOKEN_ERROR_PROPERTY = "service.auth.token.lasterror";
    protected static final String AUTH_TOKEN_EXPIRY_PROPERTY = "service.auth.token.expirems";
    protected static final String AUTH_TOKEN_REFRESH_INTERVAL_MS_PROPERTY = "service.auth.token.refreshintervalms";
    public final EventHandlerImpl<SpeechSynthesisBookmarkEventArgs> BookmarkReached;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> SynthesisCanceled;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> SynthesisCompleted;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> SynthesisStarted;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> Synthesizing;
    public final EventHandlerImpl<SpeechSynthesisVisemeEventArgs> VisemeReceived;
    public final EventHandlerImpl<SpeechSynthesisWordBoundaryEventArgs> WordBoundary;
    private int activeAsyncSynthesisCounter;
    private AudioConfig audioOutputKeepAlive;
    private boolean disposed;
    private AtomicInteger eventCounter;
    private PropertyCollection propertyHandle;
    private SafeHandle synthHandle;
    private final Object synthesizerLock;
    private final s05 tokenCredential;
    private final EventHandlerImpl<SessionEventArgs> tokenRequested;
    private static final String[] TOKEN_REQUEST_SCOPES = {"https://cognitiveservices.azure.com/.default"};
    private static Set<SpeechSynthesizer> s_speechSynthesizerObjects = Collections.synchronizedSet(new HashSet());
    private static Integer disposeWaitingTime = 100;

    public SpeechSynthesizer(SpeechConfig speechConfig, AutoDetectSourceLanguageConfig autoDetectSourceLanguageConfig, AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.tokenRequested = new EventHandlerImpl<>(atomicInteger);
        this.SynthesisStarted = new EventHandlerImpl<>(this.eventCounter);
        this.Synthesizing = new EventHandlerImpl<>(this.eventCounter);
        this.SynthesisCompleted = new EventHandlerImpl<>(this.eventCounter);
        this.SynthesisCanceled = new EventHandlerImpl<>(this.eventCounter);
        this.WordBoundary = new EventHandlerImpl<>(this.eventCounter);
        this.VisemeReceived = new EventHandlerImpl<>(this.eventCounter);
        this.BookmarkReached = new EventHandlerImpl<>(this.eventCounter);
        this.synthHandle = null;
        this.disposed = false;
        this.synthesizerLock = new Object();
        this.activeAsyncSynthesisCounter = 0;
        this.audioOutputKeepAlive = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        Contracts.throwIfNull(autoDetectSourceLanguageConfig, "autoDetectSourceLangConfig");
        SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.Synthesizer);
        this.synthHandle = safeHandle;
        Contracts.throwIfFail(createSpeechSynthesizerFromAutoDetectSourceLangConfig(safeHandle, speechConfig.getImpl(), autoDetectSourceLanguageConfig.getImpl(), audioConfig != null ? audioConfig.getImpl() : null));
        Contracts.throwIfNull(this.synthHandle.getValue(), "synthHandle");
        this.audioOutputKeepAlive = audioConfig;
        speechConfig.getTokenCredential();
        initialize();
    }

    public static /* synthetic */ SafeHandle access$000(SpeechSynthesizer speechSynthesizer) {
        return speechSynthesizer.synthHandle;
    }

    public static /* synthetic */ long access$100(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle, String str, IntRef intRef) {
        return speechSynthesizer.speakText(safeHandle, str, intRef);
    }

    public static /* synthetic */ Set access$1000() {
        return s_speechSynthesizerObjects;
    }

    public static /* synthetic */ long access$1100(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.synthesisStartedSetCallback(safeHandle);
    }

    public static /* synthetic */ long access$1200(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.synthesizingSetCallback(safeHandle);
    }

    public static /* synthetic */ long access$1300(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.synthesisCompletedSetCallback(safeHandle);
    }

    public static /* synthetic */ long access$1400(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.synthesisCanceledSetCallback(safeHandle);
    }

    public static /* synthetic */ long access$1500(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.wordBoundarySetCallback(safeHandle);
    }

    public static /* synthetic */ long access$1600(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.visemeReceivedSetCallback(safeHandle);
    }

    public static /* synthetic */ long access$1700(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.bookmarkReachedSetCallback(safeHandle);
    }

    public static /* synthetic */ long access$1800(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.synthesisTokenRefreshSetCallback(safeHandle);
    }

    public static /* synthetic */ void access$200(SpeechSynthesizer speechSynthesizer, Runnable runnable) {
        speechSynthesizer.doAsyncSynthesisAction(runnable);
    }

    public static /* synthetic */ long access$300(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle, String str, IntRef intRef) {
        return speechSynthesizer.speakSsml(safeHandle, str, intRef);
    }

    public static /* synthetic */ long access$400(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef) {
        return speechSynthesizer.speakRequest(safeHandle, safeHandle2, intRef);
    }

    public static /* synthetic */ long access$500(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle, String str, IntRef intRef) {
        return speechSynthesizer.startSpeakingText(safeHandle, str, intRef);
    }

    public static /* synthetic */ long access$600(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle, String str, IntRef intRef) {
        return speechSynthesizer.startSpeakingSsml(safeHandle, str, intRef);
    }

    public static /* synthetic */ long access$700(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef) {
        return speechSynthesizer.startSpeakingRequest(safeHandle, safeHandle2, intRef);
    }

    public static /* synthetic */ long access$800(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle) {
        return speechSynthesizer.stopSpeaking(safeHandle);
    }

    public static /* synthetic */ long access$900(SpeechSynthesizer speechSynthesizer, SafeHandle safeHandle, String str, IntRef intRef) {
        return speechSynthesizer.getVoices(safeHandle, str, intRef);
    }

    private void bookmarkReachedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SpeechSynthesisBookmarkEventArgs speechSynthesisBookmarkEventArgs = new SpeechSynthesisBookmarkEventArgs(j);
            EventHandlerImpl<SpeechSynthesisBookmarkEventArgs> eventHandlerImpl = this.BookmarkReached;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisBookmarkEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long bookmarkReachedSetCallback(SafeHandle safeHandle);

    private final native long createSpeechSynthesizerFromAutoDetectSourceLangConfig(SafeHandle safeHandle, SafeHandle safeHandle2, SafeHandle safeHandle3, SafeHandle safeHandle4);

    private final native long createSpeechSynthesizerFromConfig(SafeHandle safeHandle, SafeHandle safeHandle2, SafeHandle safeHandle3);

    private void dispose(boolean z) {
        if (!this.disposed && z) {
            PropertyCollection propertyCollection = this.propertyHandle;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.propertyHandle = null;
            }
            SafeHandle safeHandle = this.synthHandle;
            if (safeHandle != null) {
                safeHandle.close();
                this.synthHandle = null;
            }
            this.audioOutputKeepAlive = null;
            s_speechSynthesizerObjects.remove(this);
            AsyncThreadService.shutdown();
            this.disposed = true;
        }
    }

    private void doAsyncSynthesisAction(Runnable runnable) {
        synchronized (this.synthesizerLock) {
            this.activeAsyncSynthesisCounter++;
        }
        if (this.disposed) {
            uk5.a(getClass().getName());
            return;
        }
        try {
            runnable.run();
            synchronized (this.synthesizerLock) {
                this.activeAsyncSynthesisCounter--;
                this.synthesizerLock.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this.synthesizerLock) {
                this.activeAsyncSynthesisCounter--;
                this.synthesizerLock.notifyAll();
                throw th;
            }
        }
    }

    private final native long getPropertyBagFromSynthesizerHandle(SafeHandle safeHandle, IntRef intRef);

    private final native long getVoices(SafeHandle safeHandle, String str, IntRef intRef);

    private void initialize() {
        AsyncThreadService.initialize();
        this.SynthesisStarted.updateNotificationOnConnected(new SpeechSynthesizer$9(this, this));
        this.Synthesizing.updateNotificationOnConnected(new SpeechSynthesizer$10(this, this));
        this.SynthesisCompleted.updateNotificationOnConnected(new SpeechSynthesizer$11(this, this));
        this.SynthesisCanceled.updateNotificationOnConnected(new SpeechSynthesizer$12(this, this));
        this.WordBoundary.updateNotificationOnConnected(new SpeechSynthesizer$13(this, this));
        this.VisemeReceived.updateNotificationOnConnected(new SpeechSynthesizer$14(this, this));
        this.BookmarkReached.updateNotificationOnConnected(new SpeechSynthesizer$15(this, this));
        this.tokenRequested.updateNotificationOnConnected(new SpeechSynthesizer$16(this, this));
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromSynthesizerHandle(this.synthHandle, intRef));
        PropertyCollection propertyCollection = new PropertyCollection(intRef);
        this.propertyHandle = propertyCollection;
        setUpTokenRefreshCallback(propertyCollection);
    }

    private final native long speakRequest(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    private final native long speakSsml(SafeHandle safeHandle, String str, IntRef intRef);

    private final native long speakText(SafeHandle safeHandle, String str, IntRef intRef);

    private final native long startSpeakingRequest(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    private final native long startSpeakingSsml(SafeHandle safeHandle, String str, IntRef intRef);

    private final native long startSpeakingText(SafeHandle safeHandle, String str, IntRef intRef);

    private final native long stopSpeaking(SafeHandle safeHandle);

    private void synthesisCanceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.SynthesisCanceled;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long synthesisCanceledSetCallback(SafeHandle safeHandle);

    private void synthesisCompletedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.SynthesisCompleted;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long synthesisCompletedSetCallback(SafeHandle safeHandle);

    private void synthesisStartedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.SynthesisStarted;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long synthesisStartedSetCallback(SafeHandle safeHandle);

    private void synthesisTokenRefreshEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SessionEventArgs sessionEventArgs = new SessionEventArgs(j, true);
            EventHandlerImpl<SessionEventArgs> eventHandlerImpl = this.tokenRequested;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, sessionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long synthesisTokenRefreshSetCallback(SafeHandle safeHandle);

    private void synthesizingEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.Synthesizing;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long synthesizingSetCallback(SafeHandle safeHandle);

    private void visemeReceivedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SpeechSynthesisVisemeEventArgs speechSynthesisVisemeEventArgs = new SpeechSynthesisVisemeEventArgs(j);
            EventHandlerImpl<SpeechSynthesisVisemeEventArgs> eventHandlerImpl = this.VisemeReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisVisemeEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long visemeReceivedSetCallback(SafeHandle safeHandle);

    private void wordBoundaryEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.disposed) {
                return;
            }
            SpeechSynthesisWordBoundaryEventArgs speechSynthesisWordBoundaryEventArgs = new SpeechSynthesisWordBoundaryEventArgs(j);
            EventHandlerImpl<SpeechSynthesisWordBoundaryEventArgs> eventHandlerImpl = this.WordBoundary;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisWordBoundaryEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long wordBoundarySetCallback(SafeHandle safeHandle);

    public Future<SpeechSynthesisResult> SpeakRequestAsync(SpeechSynthesisRequest speechSynthesisRequest) {
        return AsyncThreadService.submit(new SpeechSynthesizer$3(this, speechSynthesisRequest, this));
    }

    public SpeechSynthesisResult SpeakSsml(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(speakSsml(this.synthHandle, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> SpeakSsmlAsync(String str) {
        return AsyncThreadService.submit(new SpeechSynthesizer$2(this, str, this));
    }

    public SpeechSynthesisResult SpeakText(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(speakText(this.synthHandle, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> SpeakTextAsync(String str) {
        return AsyncThreadService.submit(new SpeechSynthesizer$1(this, str, this));
    }

    public Future<SpeechSynthesisResult> StartSpeakingRequestAsync(SpeechSynthesisRequest speechSynthesisRequest) {
        return AsyncThreadService.submit(new SpeechSynthesizer$6(this, speechSynthesisRequest, this));
    }

    public SpeechSynthesisResult StartSpeakingSsml(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(startSpeakingSsml(this.synthHandle, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> StartSpeakingSsmlAsync(String str) {
        return AsyncThreadService.submit(new SpeechSynthesizer$5(this, str, this));
    }

    public SpeechSynthesisResult StartSpeakingText(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(startSpeakingText(this.synthHandle, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> StartSpeakingTextAsync(String str) {
        return AsyncThreadService.submit(new SpeechSynthesizer$4(this, str, this));
    }

    public Future<Void> StopSpeakingAsync() {
        return AsyncThreadService.submit(new SpeechSynthesizer$7(this, this));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.synthesizerLock) {
            if (this.activeAsyncSynthesisCounter != 0) {
                try {
                    this.synthesizerLock.wait(disposeWaitingTime.intValue());
                } catch (InterruptedException unused) {
                }
            }
            if (this.activeAsyncSynthesisCounter != 0) {
                throw new IllegalStateException("Cannot dispose a synthesizer while async synthesis is running. Await async synthesis to avoid unexpected disposals.");
            }
            dispose(true);
        }
    }

    public String getAuthorizationToken() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public SafeHandle getImpl() {
        return this.synthHandle;
    }

    public PropertyCollection getProperties() {
        return this.propertyHandle;
    }

    public Future<SynthesisVoicesResult> getVoicesAsync(String str) {
        return AsyncThreadService.submit(new SpeechSynthesizer$8(this, str, this));
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, "token");
        this.propertyHandle.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public Future<SynthesisVoicesResult> getVoicesAsync() {
        return getVoicesAsync("");
    }

    public void setUpTokenRefreshCallback(PropertyCollection propertyCollection) {
    }

    public void updateAuthToken(PropertyCollection propertyCollection) {
    }

    public SpeechSynthesizer(EmbeddedSpeechConfig embeddedSpeechConfig, AudioConfig audioConfig) {
        this(embeddedSpeechConfig.config, audioConfig);
    }

    public SpeechSynthesizer(HybridSpeechConfig hybridSpeechConfig) {
        this(hybridSpeechConfig.config);
    }

    public SpeechSynthesizer(HybridSpeechConfig hybridSpeechConfig, AudioConfig audioConfig) {
        this(hybridSpeechConfig.config, audioConfig);
    }

    public SpeechSynthesizer(SpeechConfig speechConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.tokenRequested = new EventHandlerImpl<>(atomicInteger);
        this.SynthesisStarted = new EventHandlerImpl<>(this.eventCounter);
        this.Synthesizing = new EventHandlerImpl<>(this.eventCounter);
        this.SynthesisCompleted = new EventHandlerImpl<>(this.eventCounter);
        this.SynthesisCanceled = new EventHandlerImpl<>(this.eventCounter);
        this.WordBoundary = new EventHandlerImpl<>(this.eventCounter);
        this.VisemeReceived = new EventHandlerImpl<>(this.eventCounter);
        this.BookmarkReached = new EventHandlerImpl<>(this.eventCounter);
        this.synthHandle = null;
        this.disposed = false;
        this.synthesizerLock = new Object();
        this.activeAsyncSynthesisCounter = 0;
        this.audioOutputKeepAlive = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        this.synthHandle = new SafeHandle(0L, SafeHandleType.Synthesizer);
        AudioConfig audioConfigFromDefaultSpeakerOutput = AudioConfig.fromDefaultSpeakerOutput();
        Contracts.throwIfFail(createSpeechSynthesizerFromConfig(this.synthHandle, speechConfig.getImpl(), audioConfigFromDefaultSpeakerOutput.getImpl()));
        Contracts.throwIfNull(this.synthHandle.getValue(), "synthHandle");
        audioConfigFromDefaultSpeakerOutput.close();
        speechConfig.getTokenCredential();
        initialize();
    }

    public SpeechSynthesizer(EmbeddedSpeechConfig embeddedSpeechConfig) {
        this(embeddedSpeechConfig.config);
    }

    public SpeechSynthesizer(SpeechConfig speechConfig, AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.tokenRequested = new EventHandlerImpl<>(atomicInteger);
        this.SynthesisStarted = new EventHandlerImpl<>(this.eventCounter);
        this.Synthesizing = new EventHandlerImpl<>(this.eventCounter);
        this.SynthesisCompleted = new EventHandlerImpl<>(this.eventCounter);
        this.SynthesisCanceled = new EventHandlerImpl<>(this.eventCounter);
        this.WordBoundary = new EventHandlerImpl<>(this.eventCounter);
        this.VisemeReceived = new EventHandlerImpl<>(this.eventCounter);
        this.BookmarkReached = new EventHandlerImpl<>(this.eventCounter);
        this.synthHandle = null;
        this.disposed = false;
        this.synthesizerLock = new Object();
        this.activeAsyncSynthesisCounter = 0;
        this.audioOutputKeepAlive = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.Synthesizer);
        this.synthHandle = safeHandle;
        Contracts.throwIfFail(createSpeechSynthesizerFromConfig(safeHandle, speechConfig.getImpl(), audioConfig != null ? audioConfig.getImpl() : null));
        Contracts.throwIfNull(this.synthHandle.getValue(), "synthHandle");
        this.audioOutputKeepAlive = audioConfig;
        speechConfig.getTokenCredential();
        initialize();
    }
}
