package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.OutputFormat;
import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.Recognizer;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class MeetingTranscriber extends Recognizer {
    static Set<MeetingTranscriber> meetingTranscriberObjects = Collections.synchronizedSet(new HashSet());
    public final EventHandlerImpl<MeetingTranscriptionCanceledEventArgs> canceled;
    private PropertyCollection propertyHandle;
    public final EventHandlerImpl<MeetingTranscriptionEventArgs> transcribed;
    public final EventHandlerImpl<MeetingTranscriptionEventArgs> transcribing;

    public MeetingTranscriber(AudioConfig audioConfig) {
        super(audioConfig, null);
        this.transcribing = new EventHandlerImpl<>(this.eventCounter);
        this.transcribed = new EventHandlerImpl<>(this.eventCounter);
        this.canceled = new EventHandlerImpl<>(this.eventCounter);
        this.propertyHandle = null;
        Contracts.throwIfFail(audioConfig == null ? createMeetingTranscriberFromConfig(super.getImpl(), null) : createMeetingTranscriberFromConfig(super.getImpl(), audioConfig.getImpl()));
        initialize();
    }

    public static /* synthetic */ long access$000(MeetingTranscriber meetingTranscriber, SafeHandle safeHandle, SafeHandle safeHandle2) {
        return meetingTranscriber.joinMeeting(safeHandle, safeHandle2);
    }

    public static /* synthetic */ void access$100(MeetingTranscriber meetingTranscriber, Runnable runnable) {
        meetingTranscriber.doAsyncRecognitionAction(runnable);
    }

    public static /* synthetic */ long access$1000(MeetingTranscriber meetingTranscriber, long j) {
        return meetingTranscriber.canceledSetCallback(j);
    }

    public static /* synthetic */ long access$1100(MeetingTranscriber meetingTranscriber, long j) {
        return meetingTranscriber.sessionStartedSetCallback(j);
    }

    public static /* synthetic */ long access$1200(MeetingTranscriber meetingTranscriber, long j) {
        return meetingTranscriber.sessionStoppedSetCallback(j);
    }

    public static /* synthetic */ long access$1300(MeetingTranscriber meetingTranscriber, long j) {
        return meetingTranscriber.speechStartDetectedSetCallback(j);
    }

    public static /* synthetic */ long access$1400(MeetingTranscriber meetingTranscriber, long j) {
        return meetingTranscriber.speechEndDetectedSetCallback(j);
    }

    public static /* synthetic */ long access$200(MeetingTranscriber meetingTranscriber, SafeHandle safeHandle) {
        return meetingTranscriber.leaveMeeting(safeHandle);
    }

    public static /* synthetic */ void access$300(MeetingTranscriber meetingTranscriber, Runnable runnable) {
        meetingTranscriber.doAsyncRecognitionAction(runnable);
    }

    public static /* synthetic */ long access$400(MeetingTranscriber meetingTranscriber, SafeHandle safeHandle) {
        return meetingTranscriber.startContinuousRecognition(safeHandle);
    }

    public static /* synthetic */ void access$500(MeetingTranscriber meetingTranscriber, Runnable runnable) {
        meetingTranscriber.doAsyncRecognitionAction(runnable);
    }

    public static /* synthetic */ long access$600(MeetingTranscriber meetingTranscriber, SafeHandle safeHandle) {
        return meetingTranscriber.stopContinuousRecognition(safeHandle);
    }

    public static /* synthetic */ void access$700(MeetingTranscriber meetingTranscriber, Runnable runnable) {
        meetingTranscriber.doAsyncRecognitionAction(runnable);
    }

    public static /* synthetic */ long access$800(MeetingTranscriber meetingTranscriber, long j) {
        return meetingTranscriber.recognizingSetCallback(j);
    }

    public static /* synthetic */ long access$900(MeetingTranscriber meetingTranscriber, long j) {
        return meetingTranscriber.recognizedSetCallback(j);
    }

    private void canceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            MeetingTranscriptionCanceledEventArgs meetingTranscriptionCanceledEventArgs = new MeetingTranscriptionCanceledEventArgs(j, true);
            EventHandlerImpl<MeetingTranscriptionCanceledEventArgs> eventHandlerImpl = this.canceled;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, meetingTranscriptionCanceledEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long createMeetingTranscriberFromConfig(SafeHandle safeHandle, SafeHandle safeHandle2);

    private void initialize() {
        this.transcribing.updateNotificationOnConnected(new MeetingTranscriber$5(this, this));
        this.transcribed.updateNotificationOnConnected(new MeetingTranscriber$6(this, this));
        this.canceled.updateNotificationOnConnected(new MeetingTranscriber$7(this, this));
        this.sessionStarted.updateNotificationOnConnected(new MeetingTranscriber$8(this, this));
        this.sessionStopped.updateNotificationOnConnected(new MeetingTranscriber$9(this, this));
        this.speechStartDetected.updateNotificationOnConnected(new MeetingTranscriber$10(this, this));
        this.speechEndDetected.updateNotificationOnConnected(new MeetingTranscriber$11(this, this));
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromRecognizerHandle(getImpl(), intRef));
        this.propertyHandle = new PropertyCollection(intRef);
    }

    private final native long joinMeeting(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long leaveMeeting(SafeHandle safeHandle);

    private void recognizedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            MeetingTranscriptionEventArgs meetingTranscriptionEventArgs = new MeetingTranscriptionEventArgs(j, true);
            EventHandlerImpl<MeetingTranscriptionEventArgs> eventHandlerImpl = this.transcribed;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, meetingTranscriptionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private void recognizingEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            MeetingTranscriptionEventArgs meetingTranscriptionEventArgs = new MeetingTranscriptionEventArgs(j, true);
            EventHandlerImpl<MeetingTranscriptionEventArgs> eventHandlerImpl = this.transcribing;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, meetingTranscriptionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.microsoft.cognitiveservices.speech.Recognizer
    public void dispose(boolean z) {
        if (!this.disposed && z) {
            PropertyCollection propertyCollection = this.propertyHandle;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.propertyHandle = null;
            }
            meetingTranscriberObjects.remove(this);
            super.dispose(z);
        }
    }

    public OutputFormat getOutputFormat() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceResponse_RequestDetailedResultTrueFalse).equals("true") ? OutputFormat.Detailed : OutputFormat.Simple;
    }

    public PropertyCollection getProperties() {
        return this.propertyHandle;
    }

    public String getSpeechRecognitionLanguage() {
        return this.propertyHandle.getProperty(PropertyId.SpeechServiceConnection_RecoLanguage);
    }

    public Future<Void> joinMeetingAsync(Meeting meeting) {
        return AsyncThreadService.submit(new MeetingTranscriber$1(this, this, meeting));
    }

    public Future<Void> leaveMeetingAsync() {
        return AsyncThreadService.submit(new MeetingTranscriber$2(this, this));
    }

    public Future<Void> startTranscribingAsync() {
        return AsyncThreadService.submit(new MeetingTranscriber$3(this, this));
    }

    public Future<Void> stopTranscribingAsync() {
        return AsyncThreadService.submit(new MeetingTranscriber$4(this, this));
    }

    public MeetingTranscriber() {
        super(null, null);
        this.transcribing = new EventHandlerImpl<>(this.eventCounter);
        this.transcribed = new EventHandlerImpl<>(this.eventCounter);
        this.canceled = new EventHandlerImpl<>(this.eventCounter);
        this.propertyHandle = null;
        Contracts.throwIfNull(super.getImpl(), "recoHandle");
        Contracts.throwIfFail(createMeetingTranscriberFromConfig(super.getImpl(), null));
        initialize();
    }
}
