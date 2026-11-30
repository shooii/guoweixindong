package com.bluetrum.devicemanager;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bluetrum.devicemanager.cmd.Notification;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.Response;
import com.bluetrum.devicemanager.cmd.payloadhandler.BooleanPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.BytePayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.IntegerPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.KeyPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.MtuPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.PayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.PowerPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.RemoteEqSettingPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.RemoteEqSettingsPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.StringPayloadHandler;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.common.ComonInfo;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import com.bluetrum.devicemanager.eventbus.DeviceInfoEvent;
import com.bluetrum.devicemanager.log.Logger;
import com.bluetrum.devicemanager.models.DevicePower;
import com.bluetrum.devicemanager.models.DeviceProfile;
import com.bluetrum.utils.ParserUtils;
import com.bluetrum.utils.ThreadUtils;
import defpackage.cz0;
import defpackage.dz0;
import defpackage.ez0;
import defpackage.fz0;
import defpackage.gz0;
import defpackage.hz0;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DeviceCommManager {
    public static final int RESPONSE_ERROR_BAD_PAYLOAD_LENGTH = 2;
    public static final int RESPONSE_ERROR_PACKET_INFO_MISMATCH = 4;
    public static final int RESPONSE_ERROR_PAYLOAD_TOO_SMALL = 1;
    public static final int RESPONSE_ERROR_SEQ_NUMBER_NOT_FROM_ZERO = 3;
    public static final int RESPONSE_ERROR_WRONG_FRAME_SEQ_NUMBER = 5;
    public static final int RESPONSE_ERROR_WRONG_SEQ_NUMBER = 0;
    public final e b;
    public DeviceCommManager$DeviceCommDelegate c;
    public DeviceCommManager$DeviceResponseErrorHandler d;
    public final Handler h;
    public final LinkedBlockingDeque e = new LinkedBlockingDeque();
    public final LinkedHashMap f = new LinkedHashMap();
    public final HashMap g = new HashMap();
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();
    public final HashMap k = new HashMap();
    public final HashMap l = new HashMap();
    public final HashMap m = new HashMap();
    public final c a = new c();

    public DeviceCommManager() {
        HandlerThread handlerThread = new HandlerThread("THREAD_NAME_RECEIVE_RESPONSE");
        handlerThread.start();
        this.b = new e(new Handler(handlerThread.getLooper(), new fz0(this)));
        HandlerThread handlerThread2 = new HandlerThread("THREAD_NAME_TIMEOUT");
        handlerThread2.start();
        this.h = new Handler(handlerThread2.getLooper());
    }

    public final void a() {
        LinkedBlockingDeque linkedBlockingDeque;
        byte[] bArr;
        Request request = (Request) this.e.pollFirst();
        if (request == null) {
            return;
        }
        c cVar = this.a;
        synchronized (cVar) {
            try {
                byte[] payload = request.getPayload();
                int length = payload.length;
                linkedBlockingDeque = new LinkedBlockingDeque();
                if (length == 0) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
                    byteBufferAllocate.put(cVar.b);
                    byteBufferAllocate.put(request.getCommand());
                    byteBufferAllocate.put(request.getCommandType());
                    byteBufferAllocate.put((byte) 0);
                    byteBufferAllocate.put((byte) 0);
                    linkedBlockingDeque.add(byteBufferAllocate.array());
                    cVar.b = (byte) ((cVar.b + 1) & 15);
                } else {
                    int i = cVar.a.a;
                    int i2 = ((length + i) - 1) / i;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = cVar.a.a;
                        int i5 = i3 * i4;
                        int iMin = Math.min(i4, payload.length - i5);
                        if (iMin <= 0) {
                            bArr = new byte[0];
                        } else {
                            byte[] bArr2 = new byte[iMin];
                            System.arraycopy(payload, i5, bArr2, 0, iMin);
                            bArr = bArr2;
                        }
                        int length2 = bArr.length;
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(length2 + 5);
                        byteBufferAllocate2.put(cVar.b);
                        byteBufferAllocate2.put(request.getCommand());
                        byteBufferAllocate2.put(request.getCommandType());
                        byteBufferAllocate2.put((byte) ((((i2 - 1) << 4) & 240) | (i3 & 15)));
                        byteBufferAllocate2.put((byte) length2);
                        byteBufferAllocate2.put(bArr);
                        linkedBlockingDeque.add(byteBufferAllocate2.array());
                        cVar.b = (byte) ((cVar.b + 1) & 15);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            byte[] bArr3 = (byte[]) linkedBlockingDeque.pollFirst();
            if (bArr3 == null) {
                return;
            }
            ParserUtils.bytesToHex(bArr3, false);
            DeviceCommManager$DeviceCommDelegate deviceCommManager$DeviceCommDelegate = this.c;
            if (deviceCommManager$DeviceCommDelegate != null) {
                deviceCommManager$DeviceCommDelegate.sendRequestData(bArr3);
            }
        }
    }

    public void cancelAllRequests() {
        while (true) {
            Request request = (Request) this.e.pollFirst();
            if (request == null) {
                return;
            }
            this.g.remove(request);
            this.f.remove(request);
        }
    }

    public boolean cancelRequest(Request request) {
        if (!this.e.remove(request)) {
            return false;
        }
        this.g.remove(request);
        this.f.remove(request);
        return true;
    }

    public int getMaxPayloadSize() {
        return this.a.a.a;
    }

    public void handleData(byte[] bArr) {
        this.b.a(bArr);
    }

    public void processDeviceInfo(byte b, byte[] bArr) {
        try {
            if (b == -1) {
                int iIntValue = new MtuPayloadHandler(bArr).call().intValue();
                getMaxPayloadSize();
                setMaxPacketSize(iIntValue);
                sendRequest(DeviceInfoRequest.defaultInfoRequest());
                DeviceInfoEvent deviceInfoEvent = new DeviceInfoEvent();
                deviceInfoEvent.setLinkState(1);
                l91.c().k(deviceInfoEvent);
                return;
            }
            if (b == 1) {
                DevicePower devicePowerCall = new PowerPayloadHandler(bArr).call();
                devicePowerCall.toString();
                ComonInfo.queryMTUSuccess = true;
                DeviceInfoRepository.getInstance().updateDevicePower(devicePowerCall);
                return;
            }
            if (b == 2) {
                new IntegerPayloadHandler(bArr).call().getClass();
                return;
            }
            if (b == 3) {
                new StringPayloadHandler(bArr).call();
                return;
            }
            if (b == 4) {
                ParserUtils.bytesToHex(bArr, false);
                DeviceInfoRepository.getInstance().updateEqSetting(new RemoteEqSettingPayloadHandler(bArr).call());
                return;
            }
            if (b == 5) {
                KeyPayloadHandler keyPayloadHandler = new KeyPayloadHandler(bArr);
                ParserUtils.bytesToHex(bArr, false);
                DeviceInfoRepository.getInstance().updateKeyMap(keyPayloadHandler.call());
                return;
            }
            if (b == 6) {
                new BytePayloadHandler(bArr).call().getClass();
                return;
            }
            if (b == 7) {
                new BooleanPayloadHandler(bArr).call().getClass();
                return;
            }
            if (b == 8) {
                DeviceInfoRepository.getInstance().updateWorkMode(Integer.valueOf(new BytePayloadHandler(bArr).call().byteValue()));
            } else if (b == 21) {
                new RemoteEqSettingsPayloadHandler(bArr).call();
            } else if (b != -2 && b == -6) {
                DeviceProfile deviceProfile = new DeviceProfile(bArr);
                deviceProfile.toString();
                DeviceInfoRepository.getInstance().updateDeviceProfile(deviceProfile);
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    public void processDeviceInfoData(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.remaining() >= 2) {
            byte b = byteBufferWrap.get();
            int i = byteBufferWrap.get();
            if (i <= byteBufferWrap.remaining()) {
                byte[] bArr2 = new byte[i];
                byteBufferWrap.get(bArr2);
                processDeviceInfo(b, bArr2);
            }
        }
    }

    public void processNotification(byte b, byte[] bArr) {
        Class cls;
        Object obj;
        synchronized (this) {
            cls = (Class) this.j.get(Byte.valueOf(b));
            obj = this.k.get(Byte.valueOf(b));
        }
        if (cls == null || obj == null) {
            return;
        }
        try {
            ThreadUtils.postOnBackgroundThread(new hz0((PayloadHandler) cls.getDeclaredConstructor(byte[].class).newInstance(bArr), obj)).get();
        } catch (Exception e) {
            Logger.w("DeviceCommManager", "NotificationCallable<?> error", e);
        }
    }

    public void processNotificationData(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.remaining() >= 2) {
            byte b = byteBufferWrap.get();
            int i = byteBufferWrap.get();
            if (i <= byteBufferWrap.remaining()) {
                byte[] bArr2 = new byte[i];
                byteBufferWrap.get(bArr2);
                processNotification(b, bArr2);
            }
        }
    }

    public <T> void registerDeviceInfoCallback(byte b, Class<? extends PayloadHandler<T>> cls, DeviceCommManager$DeviceInfoCallback<T> deviceCommManager$DeviceInfoCallback) {
        synchronized (this) {
            this.l.put(Byte.valueOf(b), cls);
            this.m.put(Byte.valueOf(b), deviceCommManager$DeviceInfoCallback);
        }
    }

    public <T> void registerNotificationCallback(byte b, Class<? extends PayloadHandler<T>> cls, DeviceCommManager$NotificationCallback<T> deviceCommManager$NotificationCallback) {
        synchronized (this) {
            this.j.put(Byte.valueOf(b), cls);
            this.k.put(Byte.valueOf(b), deviceCommManager$NotificationCallback);
        }
    }

    public void registerResponseCallable(byte b, Class<? extends PayloadHandler<?>> cls) {
        this.i.put(Byte.valueOf(b), cls);
    }

    public void registerResponseCallables(Map<Byte, Class<? extends PayloadHandler<?>>> map) {
        this.i.putAll(map);
    }

    public void reset() {
        cancelAllRequests();
        this.a.b = (byte) 0;
        e eVar = this.b;
        eVar.d = (byte) 0;
        f fVar = eVar.a;
        fVar.b.reset();
        fVar.c = null;
        fVar.d = (byte) 0;
        fVar.e = (byte) 0;
        fVar.f = 0;
    }

    public void sendRequest(Request request, DeviceCommManager$RequestCallback deviceCommManager$RequestCallback) {
        this.e.add(request);
        a();
    }

    public void setCommDelegate(DeviceCommManager$DeviceCommDelegate deviceCommManager$DeviceCommDelegate) {
        this.c = deviceCommManager$DeviceCommDelegate;
    }

    public void setMaxPacketSize(int i) {
        this.a.a.a = i - 5;
    }

    public void setResponseErrorHandler(DeviceCommManager$DeviceResponseErrorHandler deviceCommManager$DeviceResponseErrorHandler) {
        this.d = deviceCommManager$DeviceResponseErrorHandler;
    }

    public void unregisterDeviceInfoCallback(byte b) {
        synchronized (this) {
            this.l.remove(Byte.valueOf(b));
            this.m.remove(Byte.valueOf(b));
        }
    }

    public void unregisterNotificationCallback(byte b) {
        synchronized (this) {
            this.j.remove(Byte.valueOf(b));
            this.k.remove(Byte.valueOf(b));
        }
    }

    public void unregisterResponseCallable(byte b) {
        this.i.remove(Byte.valueOf(b));
    }

    public void sendRequest(Request request) {
        sendRequest(request, null);
    }

    public void initCurrentRequest() {
    }

    public static /* synthetic */ void a(PayloadHandler payloadHandler, Object obj) {
        try {
            ThreadUtils.postOnMainThread(new gz0((DeviceCommManager$NotificationCallback) obj, ThreadUtils.postOnBackgroundThread(payloadHandler).get()));
        } catch (Exception e) {
            Logger.w("DeviceCommManager", "Notification parse error", e);
        }
    }

    public static /* synthetic */ void a(DeviceCommManager$NotificationCallback deviceCommManager$NotificationCallback, Object obj) {
        deviceCommManager$NotificationCallback.onReceiveNotification(obj);
    }

    public final void a(Response response) {
        DeviceCommManager$RequestCallback deviceCommManager$RequestCallback;
        Class cls;
        Runnable runnable;
        response.getCommand();
        response.getPayload();
        a();
        Request request = (Request) this.f.entrySet().stream().filter(new cz0(response)).findFirst().map(new dz0()).orElse(null);
        if (request != null && (runnable = (Runnable) this.g.remove(request)) != null) {
            this.h.removeCallbacks(runnable);
        }
        byte command = response.getCommand();
        byte[] payload = response.getPayload();
        if (command == 39) {
            if (request != null) {
                this.f.remove(request);
            }
            processDeviceInfoData(payload);
            return;
        }
        if (command == 45) {
            if (request != null) {
                this.f.remove(request);
            }
            if (payload.length >= 1) {
                byte b = payload[0];
                return;
            }
            return;
        }
        if (command == 32) {
            byte b2 = payload[0];
            return;
        }
        if (command == 34) {
            byte b3 = payload[0];
            return;
        }
        if (request == null || (deviceCommManager$RequestCallback = (DeviceCommManager$RequestCallback) this.f.remove(request)) == null || (cls = (Class) this.i.get(Byte.valueOf(command))) == null) {
            return;
        }
        try {
            try {
                ThreadUtils.postOnMainThread(new ez0(deviceCommManager$RequestCallback, request, ThreadUtils.postOnBackgroundThread((PayloadHandler) cls.getDeclaredConstructor(byte[].class).newInstance(payload)).get()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static /* synthetic */ boolean a(Response response, Map$Entry map$Entry) {
        return ((Request) map$Entry.getKey()).getCommand() == response.getCommand();
    }

    public static /* synthetic */ void a(DeviceCommManager$RequestCallback deviceCommManager$RequestCallback, Request request, Object obj) {
        deviceCommManager$RequestCallback.onComplete(request, obj);
    }

    public final boolean a(Message message) {
        int i = message.what;
        if (i == 0) {
            a((Response) message.obj);
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int i2 = message.arg1;
            DeviceCommManager$DeviceResponseErrorHandler deviceCommManager$DeviceResponseErrorHandler = this.d;
            if (deviceCommManager$DeviceResponseErrorHandler != null) {
                deviceCommManager$DeviceResponseErrorHandler.onError(i2);
            }
            return true;
        }
        Notification notification = (Notification) message.obj;
        byte command = notification.getCommand();
        byte[] payload = notification.getPayload();
        if (command == 40) {
            processNotificationData(payload);
        } else {
            processNotification(command, payload);
        }
        return true;
    }
}
