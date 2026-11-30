package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector;
import com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator;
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
public final class Connection implements AutoCloseable {
    static Set<Connection> _connectionObjects = Collections.synchronizedSet(new HashSet());
    private int activeAsyncConnectionCounter;
    public final EventHandlerImpl<ConnectionEventArgs> connected;
    private SafeHandle connectionHandle;
    private final Object connectionLock;
    public final EventHandlerImpl<ConnectionEventArgs> disconnected;
    private boolean disposed;
    private AtomicInteger eventCounter;
    public final EventHandlerImpl<ConnectionMessageEventArgs> messageReceived;

    private Connection(IntRef intRef) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.connected = new EventHandlerImpl<>(atomicInteger);
        this.disconnected = new EventHandlerImpl<>(this.eventCounter);
        this.messageReceived = new EventHandlerImpl<>(this.eventCounter);
        this.disposed = false;
        this.connectionLock = new Object();
        this.activeAsyncConnectionCounter = 0;
        Contracts.throwIfNull(intRef, "Connection");
        this.connectionHandle = new SafeHandle(intRef.getValue(), SafeHandleType.Connection);
        initialize();
    }

    public static /* synthetic */ SafeHandle access$000(Connection connection) {
        return connection.connectionHandle;
    }

    public static /* synthetic */ long access$100(Connection connection, SafeHandle safeHandle, String str, String str2) {
        return connection.connectionSendMessage(safeHandle, str, str2);
    }

    public static /* synthetic */ void access$200(Connection connection, Runnable runnable) {
        connection.doAsyncConnectionAction(runnable);
    }

    public static /* synthetic */ long access$300(Connection connection, long j) {
        return connection.connectionConnectedSetCallback(j);
    }

    public static /* synthetic */ long access$400(Connection connection, long j) {
        return connection.connectionDisconnectedSetCallback(j);
    }

    public static /* synthetic */ long access$500(Connection connection, long j) {
        return connection.connectionMessageReceivedSetCallback(j);
    }

    private final native long closeConnection(SafeHandle safeHandle);

    private void connectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connection");
            if (this.disposed) {
                return;
            }
            ConnectionEventArgs connectionEventArgs = new ConnectionEventArgs(j, true);
            EventHandlerImpl<ConnectionEventArgs> eventHandlerImpl = this.connected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, connectionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long connectionConnectedSetCallback(long j);

    private final native long connectionDisconnectedSetCallback(long j);

    private static final native long connectionFromConversationTranslator(SafeHandle safeHandle, IntRef intRef);

    private static final native long connectionFromDialogServiceConnector(SafeHandle safeHandle, IntRef intRef);

    private static final native long connectionFromRecognizer(SafeHandle safeHandle, IntRef intRef);

    private static final native long connectionFromSpeechSynthesizer(SafeHandle safeHandle, IntRef intRef);

    private final native long connectionMessageReceivedSetCallback(long j);

    private final native long connectionSendMessage(SafeHandle safeHandle, String str, String str2);

    private final native long connectionSetMessageProperty(SafeHandle safeHandle, String str, String str2, String str3);

    private void disconnectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connection");
            if (this.disposed) {
                return;
            }
            ConnectionEventArgs connectionEventArgs = new ConnectionEventArgs(j, true);
            EventHandlerImpl<ConnectionEventArgs> eventHandlerImpl = this.disconnected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, connectionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private void dispose(boolean z) {
        if (!this.disposed && z) {
            SafeHandle safeHandle = this.connectionHandle;
            if (safeHandle != null) {
                safeHandle.close();
                this.connectionHandle = null;
            }
            _connectionObjects.remove(this);
            AsyncThreadService.shutdown();
            this.disposed = true;
        }
    }

    private void doAsyncConnectionAction(Runnable runnable) {
        synchronized (this.connectionLock) {
            this.activeAsyncConnectionCounter++;
        }
        if (this.disposed) {
            uk5.a(Connection.class.getName());
            return;
        }
        try {
            runnable.run();
            synchronized (this.connectionLock) {
                this.activeAsyncConnectionCounter--;
            }
        } catch (Throwable th) {
            synchronized (this.connectionLock) {
                this.activeAsyncConnectionCounter--;
                throw th;
            }
        }
    }

    public static Connection fromConversationTranslator(ConversationTranslator conversationTranslator) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromConversationTranslator(conversationTranslator.getImpl(), intRef));
        return new Connection(intRef);
    }

    public static Connection fromDialogServiceConnector(DialogServiceConnector dialogServiceConnector) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromDialogServiceConnector(dialogServiceConnector.getImpl(), intRef));
        return new Connection(intRef);
    }

    public static Connection fromRecognizer(Recognizer recognizer) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromRecognizer(recognizer.getImpl(), intRef));
        return new Connection(intRef);
    }

    public static Connection fromSpeechSynthesizer(SpeechSynthesizer speechSynthesizer) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromSpeechSynthesizer(speechSynthesizer.getImpl(), intRef));
        return new Connection(intRef);
    }

    private void initialize() {
        AsyncThreadService.initialize();
        this.connected.updateNotificationOnConnected(new Connection$2(this, this));
        this.disconnected.updateNotificationOnConnected(new Connection$3(this, this));
        this.messageReceived.updateNotificationOnConnected(new Connection$4(this, this));
    }

    private void messageReceivedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connection");
            if (this.disposed) {
                return;
            }
            ConnectionMessageEventArgs connectionMessageEventArgs = new ConnectionMessageEventArgs(j);
            EventHandlerImpl<ConnectionMessageEventArgs> eventHandlerImpl = this.messageReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, connectionMessageEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long openConnection(SafeHandle safeHandle, boolean z);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.connectionLock) {
            try {
                if (this.activeAsyncConnectionCounter != 0) {
                    throw new IllegalStateException("Cannot dispose a connection while async method is running. Await async method to avoid unexpected disposals.");
                }
                dispose(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void closeConnection() {
        Contracts.throwIfFail(closeConnection(this.connectionHandle));
    }

    public void openConnection(boolean z) {
        Contracts.throwIfFail(openConnection(this.connectionHandle, z));
    }

    public Future<Void> sendMessageAsync(String str, String str2) {
        return AsyncThreadService.submit(new Connection$1(this, str, str2, this));
    }

    public void setMessageProperty(String str, String str2, String str3) {
        Contracts.throwIfFail(connectionSetMessageProperty(this.connectionHandle, str, str2, str3));
    }
}
