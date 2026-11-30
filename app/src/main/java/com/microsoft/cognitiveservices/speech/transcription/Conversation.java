package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import defpackage.uk5;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class Conversation implements AutoCloseable {
    private SafeHandle conversationHandle;
    private PropertyCollection propertyHandle;
    private boolean disposed = false;
    private final Object conversationLock = new Object();
    private int activeAsyncConversationCounter = 0;

    public Conversation(long j) {
        this.conversationHandle = new SafeHandle(j, SafeHandleType.Conversation);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.conversationHandle, intRef));
        this.propertyHandle = new PropertyCollection(intRef);
    }

    public static /* synthetic */ long access$000(IntRef intRef, SafeHandle safeHandle, String str) {
        return createConversationFromConfig(intRef, safeHandle, str);
    }

    public static /* synthetic */ SafeHandle access$100(Conversation conversation) {
        return conversation.conversationHandle;
    }

    public static /* synthetic */ long access$1000(Conversation conversation, SafeHandle safeHandle) {
        return conversation.deleteConversation(safeHandle);
    }

    public static /* synthetic */ long access$1100(Conversation conversation, SafeHandle safeHandle) {
        return conversation.lockConversation(safeHandle);
    }

    public static /* synthetic */ long access$1200(Conversation conversation, SafeHandle safeHandle) {
        return conversation.unlockConversation(safeHandle);
    }

    public static /* synthetic */ long access$1300(Conversation conversation, SafeHandle safeHandle) {
        return conversation.muteAll(safeHandle);
    }

    public static /* synthetic */ long access$1400(Conversation conversation, SafeHandle safeHandle) {
        return conversation.unmuteAll(safeHandle);
    }

    public static /* synthetic */ long access$1500(Conversation conversation, SafeHandle safeHandle, String str) {
        return conversation.muteParticipant(safeHandle, str);
    }

    public static /* synthetic */ long access$1600(Conversation conversation, SafeHandle safeHandle, String str) {
        return conversation.unmuteParticipant(safeHandle, str);
    }

    public static /* synthetic */ long access$200(Conversation conversation, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return conversation.addParticipant(safeHandle, safeHandle2);
    }

    public static /* synthetic */ void access$300(Conversation conversation, Runnable runnable) {
        conversation.doAsyncConversationAction(runnable);
    }

    public static /* synthetic */ long access$400(Conversation conversation, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return conversation.addParticipantByUser(safeHandle, safeHandle2);
    }

    public static /* synthetic */ long access$500(Conversation conversation, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return conversation.removeParticipantByUser(safeHandle, safeHandle2);
    }

    public static /* synthetic */ long access$600(Conversation conversation, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return conversation.removeParticipant(safeHandle, safeHandle2);
    }

    public static /* synthetic */ long access$700(Conversation conversation, SafeHandle safeHandle, String str) {
        return conversation.removeParticipantByUserId(safeHandle, str);
    }

    public static /* synthetic */ long access$800(Conversation conversation, SafeHandle safeHandle) {
        return conversation.endConversation(safeHandle);
    }

    public static /* synthetic */ long access$900(Conversation conversation, SafeHandle safeHandle) {
        return conversation.startConversation(safeHandle);
    }

    private final native long addParticipant(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long addParticipantByUser(SafeHandle safeHandle, SafeHandle safeHandle2);

    public static Future<Conversation> createConversationAsync(SpeechConfig speechConfig, String str) {
        Contracts.throwIfNull(speechConfig, "speechConfig");
        Contracts.throwIfNull(str, "conversationId");
        AsyncThreadService.initialize();
        return AsyncThreadService.submit(new Conversation$2(speechConfig, str));
    }

    private static final native long createConversationFromConfig(IntRef intRef, SafeHandle safeHandle, String str);

    private final native long deleteConversation(SafeHandle safeHandle);

    private void doAsyncConversationAction(Runnable runnable) {
        synchronized (this.conversationLock) {
            this.activeAsyncConversationCounter++;
        }
        if (this.disposed) {
            uk5.a(Conversation.class.getName());
            return;
        }
        try {
            runnable.run();
            synchronized (this.conversationLock) {
                this.activeAsyncConversationCounter--;
            }
        } catch (Throwable th) {
            synchronized (this.conversationLock) {
                this.activeAsyncConversationCounter--;
                throw th;
            }
        }
    }

    private final native long endConversation(SafeHandle safeHandle);

    private final native long getConversationId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    private final native long lockConversation(SafeHandle safeHandle);

    private final native long muteAll(SafeHandle safeHandle);

    private final native long muteParticipant(SafeHandle safeHandle, String str);

    private final native long removeParticipant(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long removeParticipantByUser(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long removeParticipantByUserId(SafeHandle safeHandle, String str);

    private final native long startConversation(SafeHandle safeHandle);

    private final native long unlockConversation(SafeHandle safeHandle);

    private final native long unmuteAll(SafeHandle safeHandle);

    private final native long unmuteParticipant(SafeHandle safeHandle, String str);

    public Future<Participant> addParticipantAsync(Participant participant) {
        return AsyncThreadService.submit(new Conversation$3(this, participant, this));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.conversationLock) {
            try {
                if (this.activeAsyncConversationCounter != 0) {
                    throw new IllegalStateException("Cannot dispose a recognizer while async recognition is running. Await async recognitions to avoid unexpected disposals.");
                }
                dispose(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Future<Void> deleteConversationAsync() {
        return AsyncThreadService.submit(new Conversation$11(this, this));
    }

    public void dispose(boolean z) {
        if (!this.disposed && z) {
            SafeHandle safeHandle = this.conversationHandle;
            if (safeHandle != null) {
                safeHandle.close();
                this.conversationHandle = null;
            }
            PropertyCollection propertyCollection = this.propertyHandle;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.propertyHandle = null;
            }
            AsyncThreadService.shutdown();
            this.disposed = true;
        }
    }

    public Future<Void> endConversationAsync() {
        return AsyncThreadService.submit(new Conversation$9(this, this));
    }

    public String getAuthorizationToken() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public String getConversationId() {
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getConversationId(this.conversationHandle, stringRef));
        return stringRef.getValue();
    }

    public SafeHandle getImpl() {
        return this.conversationHandle;
    }

    public PropertyCollection getProperties() {
        return this.propertyHandle;
    }

    public Future<Void> lockConversationAsync() {
        return AsyncThreadService.submit(new Conversation$12(this, this));
    }

    public Future<Void> muteAllParticipantsAsync() {
        return AsyncThreadService.submit(new Conversation$14(this, this));
    }

    public Future<Void> muteParticipantAsync(String str) {
        return AsyncThreadService.submit(new Conversation$16(this, str, this));
    }

    public Future<Void> removeParticipantAsync(Participant participant) {
        return AsyncThreadService.submit(new Conversation$7(this, participant, this));
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, "token");
        this.propertyHandle.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public Future<Void> startConversationAsync() {
        return AsyncThreadService.submit(new Conversation$10(this, this));
    }

    public Future<Void> unlockConversationAsync() {
        return AsyncThreadService.submit(new Conversation$13(this, this));
    }

    public Future<Void> unmuteAllParticipantsAsync() {
        return AsyncThreadService.submit(new Conversation$15(this, this));
    }

    public Future<Void> unmuteParticipantAsync(String str) {
        return AsyncThreadService.submit(new Conversation$17(this, str, this));
    }

    public Future<User> addParticipantAsync(User user) {
        return AsyncThreadService.submit(new Conversation$5(this, user, this));
    }

    public Future<Void> removeParticipantAsync(User user) {
        return AsyncThreadService.submit(new Conversation$6(this, user, this));
    }

    public Future<Participant> addParticipantAsync(String str) {
        return AsyncThreadService.submit(new Conversation$4(this, str, this));
    }

    public Future<Void> removeParticipantAsync(String str) {
        return AsyncThreadService.submit(new Conversation$8(this, str, this));
    }

    public static Future<Conversation> createConversationAsync(SpeechConfig speechConfig) {
        Contracts.throwIfNull(speechConfig, "speechConfig");
        AsyncThreadService.initialize();
        return AsyncThreadService.submit(new Conversation$1(speechConfig));
    }
}
