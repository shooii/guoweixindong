package com.microsoft.cognitiveservices.speech.diagnostics.logging;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EventLogger {
    private static EventLogger$EventHandler eventHandler;
    private static final Object lockObj = new Object();
    private static SafeHandle safeHandle;

    private EventLogger() {
    }

    public static void setCallback(EventLogger$EventHandler eventLogger$EventHandler) {
        synchronized (lockObj) {
            try {
                if (eventLogger$EventHandler != null) {
                    SafeHandle safeHandle2 = new SafeHandle(System.identityHashCode(eventLogger$EventHandler), SafeHandleType.EventLoggerCallback);
                    safeHandle = safeHandle2;
                    Contracts.throwIfNull(safeHandle2, "safeHandle");
                    eventHandler = eventLogger$EventHandler;
                    Logger.setEventLoggingCallback(eventLogger$EventHandler, safeHandle.getValue());
                } else {
                    eventHandler = null;
                    safeHandle = null;
                    Logger.setEventLoggingCallback(null, 0L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setFilters(String[] strArr) {
        Contracts.throwIfNull(strArr, "filters");
        Logger.setEventLoggingFilters(strArr);
    }

    public static void setLevel(Level level) {
        Contracts.throwIfNull(level, "level");
        Logger.setLevel(Logger$Type.Event, level);
    }

    public static void setFilters() {
        Logger.setEventLoggingFilters(new String[0]);
    }

    public static void setCallback() {
        setCallback(null);
    }
}
