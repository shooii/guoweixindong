package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.KeywordRecognitionModel;
import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.RecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.SessionEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionCanceledEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionResult;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DialogServiceConnector implements AutoCloseable {
    static Class<?> dialogServiceConnector;
    static Set<DialogServiceConnector> dialogServiceConnectorObjects;
    public EventHandlerImpl<ActivityReceivedEventArgs> activityReceived;
    private AudioConfig audioInputKeepAlive;
    public EventHandlerImpl<SpeechRecognitionCanceledEventArgs> canceled;
    private SafeHandle dialogServiceConnectorHandle;
    private boolean disposed;
    private AtomicInteger eventCounter;
    private PropertyCollection propertyHandle;
    public EventHandlerImpl<SpeechRecognitionEventArgs> recognized;
    public EventHandlerImpl<SpeechRecognitionEventArgs> recognizing;
    public EventHandlerImpl<SessionEventArgs> sessionStarted;
    public EventHandlerImpl<SessionEventArgs> sessionStopped;
    public EventHandlerImpl<RecognitionEventArgs> speechEndDetected;
    public EventHandlerImpl<RecognitionEventArgs> speechStartDetected;
    public EventHandlerImpl<TurnStatusReceivedEventArgs> turnStatusReceived;

    static {
        try {
            Class.forName(DialogServiceConfig.class.getName());
            dialogServiceConnector = DialogServiceConnector.class;
            dialogServiceConnectorObjects = Collections.synchronizedSet(new HashSet());
        } catch (ClassNotFoundException e) {
            d43.a(e);
        }
    }

    public DialogServiceConnector(DialogServiceConfig dialogServiceConfig, AudioConfig audioConfig) {
        long jCreateDialogServiceConnectorFomConfig;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.audioInputKeepAlive = null;
        this.recognizing = new EventHandlerImpl<>(atomicInteger);
        this.recognized = new EventHandlerImpl<>(this.eventCounter);
        this.sessionStarted = new EventHandlerImpl<>(this.eventCounter);
        this.sessionStopped = new EventHandlerImpl<>(this.eventCounter);
        this.speechStartDetected = new EventHandlerImpl<>(this.eventCounter);
        this.speechEndDetected = new EventHandlerImpl<>(this.eventCounter);
        this.canceled = new EventHandlerImpl<>(this.eventCounter);
        this.activityReceived = new EventHandlerImpl<>(this.eventCounter);
        this.turnStatusReceived = new EventHandlerImpl<>(this.eventCounter);
        this.dialogServiceConnectorHandle = null;
        this.disposed = false;
        Contracts.throwIfNull(dialogServiceConfig, "config");
        if (audioConfig == null) {
            SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.DialogServiceConnector);
            this.dialogServiceConnectorHandle = safeHandle;
            jCreateDialogServiceConnectorFomConfig = createDialogServiceConnectorFomConfig(safeHandle, dialogServiceConfig.getImpl(), null);
        } else {
            SafeHandle safeHandle2 = new SafeHandle(0L, SafeHandleType.DialogServiceConnector);
            this.dialogServiceConnectorHandle = safeHandle2;
            jCreateDialogServiceConnectorFomConfig = createDialogServiceConnectorFomConfig(safeHandle2, dialogServiceConfig.getImpl(), audioConfig.getImpl());
        }
        Contracts.throwIfFail(jCreateDialogServiceConnectorFomConfig);
        this.audioInputKeepAlive = audioConfig;
        initialize();
    }

    public static /* synthetic */ SafeHandle access$000(DialogServiceConnector dialogServiceConnector2) {
        return dialogServiceConnector2.dialogServiceConnectorHandle;
    }

    public static /* synthetic */ long access$100(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle) {
        return dialogServiceConnector2.connect(safeHandle);
    }

    public static /* synthetic */ long access$1000(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.recognizedSetCallback(j);
    }

    public static /* synthetic */ long access$1100(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.sessionStartedSetCallback(j);
    }

    public static /* synthetic */ long access$1200(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.sessionStoppedSetCallback(j);
    }

    public static /* synthetic */ long access$1300(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.speechStartDetectedSetCallback(j);
    }

    public static /* synthetic */ long access$1400(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.speechEndDetectedSetCallback(j);
    }

    public static /* synthetic */ long access$1500(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.canceledSetCallback(j);
    }

    public static /* synthetic */ long access$1600(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.activityReceivedSetCallback(j);
    }

    public static /* synthetic */ long access$1700(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.turnStatusReceivedSetCallback(j);
    }

    public static /* synthetic */ long access$200(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle) {
        return dialogServiceConnector2.disconnect(safeHandle);
    }

    public static /* synthetic */ long access$300(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle, StringRef stringRef, String str) {
        return dialogServiceConnector2.sendActivity(safeHandle, stringRef, str);
    }

    public static /* synthetic */ long access$400(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle, IntRef intRef) {
        return dialogServiceConnector2.listenOnce(safeHandle, intRef);
    }

    public static /* synthetic */ long access$500(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle) {
        return dialogServiceConnector2.stopListening(safeHandle);
    }

    public static /* synthetic */ long access$600(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle) {
        return dialogServiceConnector2.startContinuousListening(safeHandle);
    }

    public static /* synthetic */ long access$700(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return dialogServiceConnector2.startKeywordRecognition(safeHandle, safeHandle2);
    }

    public static /* synthetic */ long access$800(DialogServiceConnector dialogServiceConnector2, SafeHandle safeHandle) {
        return dialogServiceConnector2.stopKeywordRecognition(safeHandle);
    }

    public static /* synthetic */ long access$900(DialogServiceConnector dialogServiceConnector2, long j) {
        return dialogServiceConnector2.recognizingSetCallback(j);
    }

    private void activityReceivedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            ActivityReceivedEventArgs activityReceivedEventArgs = new ActivityReceivedEventArgs(j);
            EventHandlerImpl<ActivityReceivedEventArgs> eventHandlerImpl = this.activityReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, activityReceivedEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long activityReceivedSetCallback(long j);

    private void canceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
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

    private final native long connect(SafeHandle safeHandle);

    private static final native long createDialogServiceConnectorFomConfig(SafeHandle safeHandle, SafeHandle safeHandle2, SafeHandle safeHandle3);

    private final native long disconnect(SafeHandle safeHandle);

    private void dispose(boolean z) {
        if (!this.disposed && z) {
            PropertyCollection propertyCollection = this.propertyHandle;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.propertyHandle = null;
            }
            SafeHandle safeHandle = this.dialogServiceConnectorHandle;
            if (safeHandle != null) {
                safeHandle.close();
                this.dialogServiceConnectorHandle = null;
            }
            this.audioInputKeepAlive = null;
            dialogServiceConnectorObjects.remove(this);
            AsyncThreadService.shutdown();
            this.disposed = true;
        }
    }

    private final native long getPropertyBagFromDialogServiceConnectorHandle(SafeHandle safeHandle, IntRef intRef);

    private void initialize() {
        AsyncThreadService.initialize();
        this.recognizing.updateNotificationOnConnected(new DialogServiceConnector$9(this, this));
        this.recognized.updateNotificationOnConnected(new DialogServiceConnector$10(this, this));
        this.sessionStarted.updateNotificationOnConnected(new DialogServiceConnector$11(this, this));
        this.sessionStopped.updateNotificationOnConnected(new DialogServiceConnector$12(this, this));
        this.speechStartDetected.updateNotificationOnConnected(new DialogServiceConnector$13(this, this));
        this.speechEndDetected.updateNotificationOnConnected(new DialogServiceConnector$14(this, this));
        this.canceled.updateNotificationOnConnected(new DialogServiceConnector$15(this, this));
        this.activityReceived.updateNotificationOnConnected(new DialogServiceConnector$16(this, this));
        this.turnStatusReceived.updateNotificationOnConnected(new DialogServiceConnector$17(this, this));
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromDialogServiceConnectorHandle(this.dialogServiceConnectorHandle, intRef));
        this.propertyHandle = new PropertyCollection(intRef);
    }

    private final native long listenOnce(SafeHandle safeHandle, IntRef intRef);

    private void recognizedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            SpeechRecognitionEventArgs speechRecognitionEventArgs = new SpeechRecognitionEventArgs(j, true);
            EventHandlerImpl<SpeechRecognitionEventArgs> eventHandlerImpl = this.recognized;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechRecognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long recognizedSetCallback(long j);

    private void recognizingEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            SpeechRecognitionEventArgs speechRecognitionEventArgs = new SpeechRecognitionEventArgs(j, true);
            EventHandlerImpl<SpeechRecognitionEventArgs> eventHandlerImpl = this.recognizing;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechRecognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long recognizingSetCallback(long j);

    private final native long sendActivity(SafeHandle safeHandle, StringRef stringRef, String str);

    private void sessionStartedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            SessionEventArgs sessionEventArgs = new SessionEventArgs(j, true);
            EventHandlerImpl<SessionEventArgs> eventHandlerImpl = this.sessionStarted;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, sessionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long sessionStartedSetCallback(long j);

    private void sessionStoppedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            SessionEventArgs sessionEventArgs = new SessionEventArgs(j, true);
            EventHandlerImpl<SessionEventArgs> eventHandlerImpl = this.sessionStopped;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, sessionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long sessionStoppedSetCallback(long j);

    private void speechEndDetectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            RecognitionEventArgs recognitionEventArgs = new RecognitionEventArgs(j, true);
            EventHandlerImpl<RecognitionEventArgs> eventHandlerImpl = this.speechEndDetected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, recognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long speechEndDetectedSetCallback(long j);

    private void speechStartDetectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            RecognitionEventArgs recognitionEventArgs = new RecognitionEventArgs(j, true);
            EventHandlerImpl<RecognitionEventArgs> eventHandlerImpl = this.speechStartDetected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, recognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long speechStartDetectedSetCallback(long j);

    private final native long startContinuousListening(SafeHandle safeHandle);

    private final native long startKeywordRecognition(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long stopKeywordRecognition(SafeHandle safeHandle);

    private final native long stopListening(SafeHandle safeHandle);

    private void turnStatusReceivedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.disposed) {
                return;
            }
            TurnStatusReceivedEventArgs turnStatusReceivedEventArgs = new TurnStatusReceivedEventArgs(j);
            EventHandlerImpl<TurnStatusReceivedEventArgs> eventHandlerImpl = this.turnStatusReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, turnStatusReceivedEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long turnStatusReceivedSetCallback(long j);

    @Override // java.lang.AutoCloseable
    public void close() {
        dispose(true);
    }

    public Future<Void> connectAsync() {
        return AsyncThreadService.submit(new DialogServiceConnector$1(this));
    }

    public Future<Void> disconnectAsync() {
        return AsyncThreadService.submit(new DialogServiceConnector$2(this));
    }

    public String getAuthorizationToken() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public SafeHandle getImpl() {
        return this.dialogServiceConnectorHandle;
    }

    public PropertyCollection getProperties() {
        return this.propertyHandle;
    }

    public Future<SpeechRecognitionResult> listenOnceAsync() {
        return AsyncThreadService.submit(new DialogServiceConnector$4(this));
    }

    public Future<String> sendActivityAsync(String str) {
        Contracts.throwIfNull(str, "activity");
        return AsyncThreadService.submit(new DialogServiceConnector$3(this, str));
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, "token");
        this.propertyHandle.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public void setSpeechActivityTemplate(String str) {
        Contracts.throwIfNullOrWhitespace(str, "template");
        this.propertyHandle.setProperty(PropertyId.Conversation_Speech_Activity_Template, str);
    }

    public Future<Void> startContinuousListeningAsync() {
        return AsyncThreadService.submit(new DialogServiceConnector$6(this, this));
    }

    public Future<Void> startKeywordRecognitionAsync(KeywordRecognitionModel keywordRecognitionModel) {
        return AsyncThreadService.submit(new DialogServiceConnector$7(this, keywordRecognitionModel));
    }

    public Future<Void> stopKeywordRecognitionAsync() {
        return AsyncThreadService.submit(new DialogServiceConnector$8(this));
    }

    public Future<Void> stopListeningAsync() {
        return AsyncThreadService.submit(new DialogServiceConnector$5(this, this));
    }

    public DialogServiceConnector(DialogServiceConfig dialogServiceConfig) {
        this(dialogServiceConfig, AudioConfig.fromDefaultMicrophoneInput());
    }
}
