package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.SessionEventArgs;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import defpackage.uk5;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator implements AutoCloseable {
    static Set<ConversationTranslator> conversationTranslatorObjects = Collections.synchronizedSet(new HashSet());
    private int activeAsyncRecognitionCounter;
    private AudioConfig audioInputKeepAlive;
    public final EventHandlerImpl<ConversationTranslationCanceledEventArgs> canceled;
    public final EventHandlerImpl<ConversationExpirationEventArgs> conversationExpiration;
    private boolean disposed;
    private AtomicInteger eventCounter;
    public final EventHandlerImpl<ConversationParticipantsChangedEventArgs> participantsChanged;
    private PropertyCollection propertyHandle;
    public final EventHandlerImpl<SessionEventArgs> sessionStarted;
    public final EventHandlerImpl<SessionEventArgs> sessionStopped;
    public final EventHandlerImpl<ConversationTranslationEventArgs> textMessageReceived;
    public final EventHandlerImpl<ConversationTranslationEventArgs> transcribed;
    public final EventHandlerImpl<ConversationTranslationEventArgs> transcribing;
    private SafeHandle translatorHandle;
    private final Object translatorLock;

    public ConversationTranslator(AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.canceled = new EventHandlerImpl<>(atomicInteger);
        this.conversationExpiration = new EventHandlerImpl<>(this.eventCounter);
        this.participantsChanged = new EventHandlerImpl<>(this.eventCounter);
        this.sessionStarted = new EventHandlerImpl<>(this.eventCounter);
        this.sessionStopped = new EventHandlerImpl<>(this.eventCounter);
        this.textMessageReceived = new EventHandlerImpl<>(this.eventCounter);
        this.transcribed = new EventHandlerImpl<>(this.eventCounter);
        this.transcribing = new EventHandlerImpl<>(this.eventCounter);
        this.translatorHandle = null;
        this.translatorLock = new Object();
        this.propertyHandle = null;
        this.disposed = false;
        this.activeAsyncRecognitionCounter = 0;
        this.audioInputKeepAlive = null;
        SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.ConversationTranslator);
        this.translatorHandle = safeHandle;
        this.audioInputKeepAlive = audioConfig;
        Contracts.throwIfFail(audioConfig == null ? createConversationTranslatorFromConfig(safeHandle, null) : createConversationTranslatorFromConfig(safeHandle, audioConfig.getImpl()));
        initialize();
    }

    public static /* synthetic */ SafeHandle access$000(ConversationTranslator conversationTranslator) {
        return conversationTranslator.translatorHandle;
    }

    public static /* synthetic */ long access$100(ConversationTranslator conversationTranslator, SafeHandle safeHandle, SafeHandle safeHandle2, String str) {
        return conversationTranslator.joinConversation(safeHandle, safeHandle2, str);
    }

    public static /* synthetic */ long access$1000(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.canceledSetCallback(j);
    }

    public static /* synthetic */ long access$1100(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.conversationExpireSetCallback(j);
    }

    public static /* synthetic */ long access$1200(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.participantsChangedSetCallback(j);
    }

    public static /* synthetic */ long access$1300(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.transcribingSetCallback(j);
    }

    public static /* synthetic */ long access$1400(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.transcribedSetCallback(j);
    }

    public static /* synthetic */ long access$1500(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.textMessageSetCallback(j);
    }

    public static /* synthetic */ void access$200(ConversationTranslator conversationTranslator, Runnable runnable) {
        conversationTranslator.doAsyncRecognitionAction(runnable);
    }

    public static /* synthetic */ long access$300(ConversationTranslator conversationTranslator, SafeHandle safeHandle, String str, String str2, String str3) {
        return conversationTranslator.joinConversationId(safeHandle, str, str2, str3);
    }

    public static /* synthetic */ long access$400(ConversationTranslator conversationTranslator, SafeHandle safeHandle) {
        return conversationTranslator.leaveConversation(safeHandle);
    }

    public static /* synthetic */ long access$500(ConversationTranslator conversationTranslator, SafeHandle safeHandle, String str) {
        return conversationTranslator.sendText(safeHandle, str);
    }

    public static /* synthetic */ long access$600(ConversationTranslator conversationTranslator, SafeHandle safeHandle) {
        return conversationTranslator.startTranscribing(safeHandle);
    }

    public static /* synthetic */ long access$700(ConversationTranslator conversationTranslator, SafeHandle safeHandle) {
        return conversationTranslator.stopTranscribing(safeHandle);
    }

    public static /* synthetic */ long access$800(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.sessionStartedSetCallback(j);
    }

    public static /* synthetic */ long access$900(ConversationTranslator conversationTranslator, long j) {
        return conversationTranslator.sessionStoppedSetCallback(j);
    }

    private void canceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.disposed) {
                return;
            }
            ConversationTranslationCanceledEventArgs conversationTranslationCanceledEventArgs = new ConversationTranslationCanceledEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationCanceledEventArgs> eventHandlerImpl = this.canceled;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationCanceledEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long canceledSetCallback(long j);

    private void conversationExpireEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.disposed) {
                return;
            }
            ConversationExpirationEventArgs conversationExpirationEventArgs = new ConversationExpirationEventArgs(j, true);
            EventHandlerImpl<ConversationExpirationEventArgs> eventHandlerImpl = this.conversationExpiration;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationExpirationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long conversationExpireSetCallback(long j);

    private final native long createConversationTranslatorFromConfig(SafeHandle safeHandle, SafeHandle safeHandle2);

    private void dispose(boolean z) {
        if (!this.disposed && z) {
            PropertyCollection propertyCollection = this.propertyHandle;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.propertyHandle = null;
            }
            SafeHandle safeHandle = this.translatorHandle;
            if (safeHandle != null) {
                safeHandle.close();
                this.translatorHandle = null;
            }
            conversationTranslatorObjects.remove(this);
            this.audioInputKeepAlive = null;
            AsyncThreadService.shutdown();
            this.disposed = true;
        }
    }

    private void doAsyncRecognitionAction(Runnable runnable) {
        synchronized (this.translatorLock) {
            this.activeAsyncRecognitionCounter++;
        }
        if (this.disposed) {
            uk5.a(getClass().getName());
            return;
        }
        try {
            runnable.run();
            synchronized (this.translatorLock) {
                this.activeAsyncRecognitionCounter--;
            }
        } catch (Throwable th) {
            synchronized (this.translatorLock) {
                this.activeAsyncRecognitionCounter--;
                throw th;
            }
        }
    }

    private final native long getPropertyBagFromHandle(SafeHandle safeHandle, IntRef intRef);

    private void initialize() {
        AsyncThreadService.initialize();
        this.sessionStarted.updateNotificationOnConnected(new ConversationTranslator$7(this, this));
        this.sessionStopped.updateNotificationOnConnected(new ConversationTranslator$8(this, this));
        this.canceled.updateNotificationOnConnected(new ConversationTranslator$9(this, this));
        this.conversationExpiration.updateNotificationOnConnected(new ConversationTranslator$10(this, this));
        this.participantsChanged.updateNotificationOnConnected(new ConversationTranslator$11(this, this));
        this.transcribing.updateNotificationOnConnected(new ConversationTranslator$12(this, this));
        this.transcribed.updateNotificationOnConnected(new ConversationTranslator$13(this, this));
        this.textMessageReceived.updateNotificationOnConnected(new ConversationTranslator$14(this, this));
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromHandle(this.translatorHandle, intRef));
        this.propertyHandle = new PropertyCollection(intRef);
    }

    private final native long joinConversation(SafeHandle safeHandle, SafeHandle safeHandle2, String str);

    private final native long joinConversationId(SafeHandle safeHandle, String str, String str2, String str3);

    private final native long leaveConversation(SafeHandle safeHandle);

    private void participantsChangedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.disposed) {
                return;
            }
            ConversationParticipantsChangedEventArgs conversationParticipantsChangedEventArgs = new ConversationParticipantsChangedEventArgs(j, true);
            EventHandlerImpl<ConversationParticipantsChangedEventArgs> eventHandlerImpl = this.participantsChanged;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationParticipantsChangedEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long participantsChangedSetCallback(long j);

    private final native long sendText(SafeHandle safeHandle, String str);

    private void sessionStartedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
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
            Contracts.throwIfNull(this, "conversationTranslator");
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

    private final native long setAuthToken(SafeHandle safeHandle, String str, String str2);

    private final native long startTranscribing(SafeHandle safeHandle);

    private final native long stopTranscribing(SafeHandle safeHandle);

    private void textMessageEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.disposed) {
                return;
            }
            ConversationTranslationEventArgs conversationTranslationEventArgs = new ConversationTranslationEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationEventArgs> eventHandlerImpl = this.textMessageReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long textMessageSetCallback(long j);

    private void transcribedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.disposed) {
                return;
            }
            ConversationTranslationEventArgs conversationTranslationEventArgs = new ConversationTranslationEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationEventArgs> eventHandlerImpl = this.transcribed;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long transcribedSetCallback(long j);

    private void transcribingEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.disposed) {
                return;
            }
            ConversationTranslationEventArgs conversationTranslationEventArgs = new ConversationTranslationEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationEventArgs> eventHandlerImpl = this.transcribing;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long transcribingSetCallback(long j);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.translatorLock) {
            try {
                if (this.activeAsyncRecognitionCounter != 0) {
                    throw new IllegalStateException("Cannot dispose a conversationTranslator while async transcription is running. Await async recognitions to avoid unexpected disposals.");
                }
                dispose(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getAuthorizationToken() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public SafeHandle getImpl() {
        return this.translatorHandle;
    }

    public PropertyCollection getProperties() {
        return this.propertyHandle;
    }

    public String getSpeechRecognitionLanguage() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceConnection_RecoLanguage);
    }

    public Future<Void> joinConversationAsync(String str, String str2, String str3) {
        return AsyncThreadService.submit(new ConversationTranslator$2(this, this, str, str2, str3));
    }

    public Future<Void> leaveConversationAsync() {
        return AsyncThreadService.submit(new ConversationTranslator$3(this, this));
    }

    public Future<Void> sendTextMessageAsync(String str) {
        return AsyncThreadService.submit(new ConversationTranslator$4(this, this, str));
    }

    public void setAuthorizationToken(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, "authToken");
        Contracts.throwIfNullOrWhitespace(str2, "region");
        Contracts.throwIfFail(setAuthToken(this.translatorHandle, str, str2));
    }

    public Future<Void> startTranscribingAsync() {
        return AsyncThreadService.submit(new ConversationTranslator$5(this, this));
    }

    public Future<Void> stopTranscribingAsync() {
        return AsyncThreadService.submit(new ConversationTranslator$6(this, this));
    }

    public Future<Void> joinConversationAsync(Conversation conversation, String str) {
        return AsyncThreadService.submit(new ConversationTranslator$1(this, this, conversation, str));
    }

    public ConversationTranslator() {
        this(null);
    }
}
