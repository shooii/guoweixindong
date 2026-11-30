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
public final class Meeting implements AutoCloseable {
    private SafeHandle meetingHandle;
    private PropertyCollection propertyHandle;
    private boolean disposed = false;
    private final Object meetingLock = new Object();
    private int activeAsyncMeetingCounter = 0;

    public Meeting(long j) {
        this.meetingHandle = new SafeHandle(j, SafeHandleType.Meeting);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.meetingHandle, intRef));
        this.propertyHandle = new PropertyCollection(intRef);
    }

    public static /* synthetic */ long access$000(IntRef intRef, SafeHandle safeHandle, String str) {
        return createMeetingFromConfig(intRef, safeHandle, str);
    }

    public static /* synthetic */ SafeHandle access$100(Meeting meeting) {
        return meeting.meetingHandle;
    }

    public static /* synthetic */ long access$1000(Meeting meeting, SafeHandle safeHandle) {
        return meeting.deleteMeeting(safeHandle);
    }

    public static /* synthetic */ long access$1100(Meeting meeting, SafeHandle safeHandle) {
        return meeting.lockMeeting(safeHandle);
    }

    public static /* synthetic */ long access$1200(Meeting meeting, SafeHandle safeHandle) {
        return meeting.unlockMeeting(safeHandle);
    }

    public static /* synthetic */ long access$1300(Meeting meeting, SafeHandle safeHandle) {
        return meeting.muteAll(safeHandle);
    }

    public static /* synthetic */ long access$1400(Meeting meeting, SafeHandle safeHandle) {
        return meeting.unmuteAll(safeHandle);
    }

    public static /* synthetic */ long access$1500(Meeting meeting, SafeHandle safeHandle, String str) {
        return meeting.muteParticipant(safeHandle, str);
    }

    public static /* synthetic */ long access$1600(Meeting meeting, SafeHandle safeHandle, String str) {
        return meeting.unmuteParticipant(safeHandle, str);
    }

    public static /* synthetic */ long access$200(Meeting meeting, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return meeting.addParticipant(safeHandle, safeHandle2);
    }

    public static /* synthetic */ void access$300(Meeting meeting, Runnable runnable) {
        meeting.doAsyncMeetingAction(runnable);
    }

    public static /* synthetic */ long access$400(Meeting meeting, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return meeting.addParticipantByUser(safeHandle, safeHandle2);
    }

    public static /* synthetic */ long access$500(Meeting meeting, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return meeting.removeParticipantByUser(safeHandle, safeHandle2);
    }

    public static /* synthetic */ long access$600(Meeting meeting, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return meeting.removeParticipant(safeHandle, safeHandle2);
    }

    public static /* synthetic */ long access$700(Meeting meeting, SafeHandle safeHandle, String str) {
        return meeting.removeParticipantByUserId(safeHandle, str);
    }

    public static /* synthetic */ long access$800(Meeting meeting, SafeHandle safeHandle) {
        return meeting.endMeeting(safeHandle);
    }

    public static /* synthetic */ long access$900(Meeting meeting, SafeHandle safeHandle) {
        return meeting.startMeeting(safeHandle);
    }

    private final native long addParticipant(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long addParticipantByUser(SafeHandle safeHandle, SafeHandle safeHandle2);

    public static Future<Meeting> createMeetingAsync(SpeechConfig speechConfig, String str) {
        Contracts.throwIfNull(speechConfig, "speechConfig");
        Contracts.throwIfNull(str, "meetingId");
        AsyncThreadService.initialize();
        return AsyncThreadService.submit(new Meeting$2(speechConfig, str));
    }

    private static final native long createMeetingFromConfig(IntRef intRef, SafeHandle safeHandle, String str);

    private final native long deleteMeeting(SafeHandle safeHandle);

    private void doAsyncMeetingAction(Runnable runnable) {
        synchronized (this.meetingLock) {
            this.activeAsyncMeetingCounter++;
        }
        if (this.disposed) {
            uk5.a(Meeting.class.getName());
            return;
        }
        try {
            runnable.run();
            synchronized (this.meetingLock) {
                this.activeAsyncMeetingCounter--;
            }
        } catch (Throwable th) {
            synchronized (this.meetingLock) {
                this.activeAsyncMeetingCounter--;
                throw th;
            }
        }
    }

    private final native long endMeeting(SafeHandle safeHandle);

    private final native long getMeetingId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    private final native long lockMeeting(SafeHandle safeHandle);

    private final native long muteAll(SafeHandle safeHandle);

    private final native long muteParticipant(SafeHandle safeHandle, String str);

    private final native long removeParticipant(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long removeParticipantByUser(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long removeParticipantByUserId(SafeHandle safeHandle, String str);

    private final native long startMeeting(SafeHandle safeHandle);

    private final native long unlockMeeting(SafeHandle safeHandle);

    private final native long unmuteAll(SafeHandle safeHandle);

    private final native long unmuteParticipant(SafeHandle safeHandle, String str);

    public Future<Participant> addParticipantAsync(Participant participant) {
        return AsyncThreadService.submit(new Meeting$3(this, participant, this));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.meetingLock) {
            try {
                if (this.activeAsyncMeetingCounter != 0) {
                    throw new IllegalStateException("Cannot dispose a recognizer while async recognition is running. Await async recognitions to avoid unexpected disposals.");
                }
                dispose(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Future<Void> deleteMeetingAsync() {
        return AsyncThreadService.submit(new Meeting$11(this, this));
    }

    public void dispose(boolean z) {
        if (!this.disposed && z) {
            SafeHandle safeHandle = this.meetingHandle;
            if (safeHandle != null) {
                safeHandle.close();
                this.meetingHandle = null;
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

    public Future<Void> endMeetingAsync() {
        return AsyncThreadService.submit(new Meeting$9(this, this));
    }

    public String getAuthorizationToken() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public SafeHandle getImpl() {
        return this.meetingHandle;
    }

    public String getMeetingId() {
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getMeetingId(this.meetingHandle, stringRef));
        return stringRef.getValue();
    }

    public PropertyCollection getProperties() {
        return this.propertyHandle;
    }

    public Future<Void> lockMeetingAsync() {
        return AsyncThreadService.submit(new Meeting$12(this, this));
    }

    public Future<Void> muteAllParticipantsAsync() {
        return AsyncThreadService.submit(new Meeting$14(this, this));
    }

    public Future<Void> muteParticipantAsync(String str) {
        return AsyncThreadService.submit(new Meeting$16(this, str, this));
    }

    public Future<Void> removeParticipantAsync(Participant participant) {
        return AsyncThreadService.submit(new Meeting$7(this, participant, this));
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, "token");
        this.propertyHandle.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public Future<Void> startMeetingAsync() {
        return AsyncThreadService.submit(new Meeting$10(this, this));
    }

    public Future<Void> unlockMeetingAsync() {
        return AsyncThreadService.submit(new Meeting$13(this, this));
    }

    public Future<Void> unmuteAllParticipantsAsync() {
        return AsyncThreadService.submit(new Meeting$15(this, this));
    }

    public Future<Void> unmuteParticipantAsync(String str) {
        return AsyncThreadService.submit(new Meeting$17(this, str, this));
    }

    public Future<User> addParticipantAsync(User user) {
        return AsyncThreadService.submit(new Meeting$5(this, user, this));
    }

    public Future<Void> removeParticipantAsync(User user) {
        return AsyncThreadService.submit(new Meeting$6(this, user, this));
    }

    public Future<Participant> addParticipantAsync(String str) {
        return AsyncThreadService.submit(new Meeting$4(this, str, this));
    }

    public Future<Void> removeParticipantAsync(String str) {
        return AsyncThreadService.submit(new Meeting$8(this, str, this));
    }

    public static Future<Meeting> createMeetingAsync(SpeechConfig speechConfig) {
        Contracts.throwIfNull(speechConfig, "speechConfig");
        AsyncThreadService.initialize();
        return AsyncThreadService.submit(new Meeting$1(speechConfig));
    }
}
