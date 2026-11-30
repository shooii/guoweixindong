package com.bluetrum.devicemanager;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Notification;
import com.bluetrum.devicemanager.cmd.Response;
import com.bluetrum.devicemanager.log.Logger;
import com.bluetrum.utils.ParserUtils;
import defpackage.eo5;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e {
    public final f a;
    public final Handler b;
    public final Handler c;
    public byte d = 0;

    public e(Handler handler) {
        this.a = new f(handler);
        this.b = handler;
        HandlerThread handlerThread = new HandlerThread("THREAD_NAME_HANDLE_FRAME");
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper());
    }

    public final void a(byte[] bArr) {
        this.c.post(new eo5(this, bArr));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0158  */
    /* JADX WARN: Code duplicated, block: B:29:0x015b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0178  */
    /* JADX WARN: Code duplicated, block: B:33:0x01a8  */
    public final void b(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.remaining() >= 5) {
            byte b = byteBufferWrap.get();
            byte b2 = (byte) (b & 15);
            ParserUtils.getBitValue(b, 7);
            if (b2 != this.d) {
                Logger.w("e", "Frame seq mismatch: Expected " + ((int) this.d) + " but got " + ((int) b2));
                Message messageObtainMessage = this.b.obtainMessage(2);
                messageObtainMessage.arg1 = 0;
                this.b.sendMessage(messageObtainMessage);
            }
            this.d = (byte) ((b2 + 1) & 15);
            byte b3 = byteBufferWrap.get();
            byte b4 = byteBufferWrap.get();
            byte b5 = byteBufferWrap.get();
            byte b6 = (byte) (b5 & 15);
            byte b7 = (byte) (((b5 >> 4) & 15) + 1);
            int i = byteBufferWrap.get() & Command.INFO_MAX_PACKET_SIZE;
            if (byteBufferWrap.remaining() < i) {
                Logger.w("e", "The length of payload mismatch: Expected " + i + " but got " + byteBufferWrap.remaining());
                Message messageObtainMessage2 = this.b.obtainMessage(2);
                messageObtainMessage2.arg1 = 2;
                this.b.sendMessage(messageObtainMessage2);
                return;
            }
            byte[] bArr2 = new byte[i];
            byteBufferWrap.get(bArr2);
            f fVar = this.a;
            Integer num = fVar.c;
            if (num == null) {
                if (b6 != 0) {
                    Logger.w("f", "Wrong seq number: Expected 0, but got " + ((int) b7));
                    Message messageObtainMessage3 = fVar.a.obtainMessage(2);
                    messageObtainMessage3.arg1 = 3;
                    fVar.a.sendMessage(messageObtainMessage3);
                } else {
                    fVar.c = Integer.valueOf(b7);
                    fVar.d = b3;
                    fVar.e = b4;
                    fVar.f = 0;
                    fVar.b.write(bArr2, 0, i);
                    if (b6 == fVar.c.intValue() - 1) {
                        if (b4 == 3) {
                            Notification notification = new Notification(b3, fVar.b.toByteArray());
                            Message messageObtainMessage4 = fVar.a.obtainMessage(1);
                            messageObtainMessage4.obj = notification;
                            fVar.a.sendMessage(messageObtainMessage4);
                        } else if (b4 == 2) {
                            Response response = new Response(b3, fVar.b.toByteArray());
                            ParserUtils.bytesToHex(fVar.b.toByteArray(), false);
                            Message messageObtainMessage5 = fVar.a.obtainMessage(0);
                            messageObtainMessage5.obj = response;
                            fVar.a.sendMessage(messageObtainMessage5);
                        }
                        fVar.b.reset();
                        fVar.c = null;
                        fVar.d = (byte) 0;
                        fVar.e = (byte) 0;
                        fVar.f = 0;
                    } else {
                        fVar.f++;
                    }
                }
            } else if (fVar.d != b3 && fVar.e != b4 && num.intValue() != b7) {
                Logger.w("f", "Merge response packet error (cmd, cmdType, total): ".concat(String.format(Locale.getDefault(), "Expected (%d, %d, %d), but got (%d, %d, %d)", Byte.valueOf(fVar.d), Byte.valueOf(fVar.e), fVar.c, Byte.valueOf(b3), Byte.valueOf(b4), Integer.valueOf(b7))));
                Message messageObtainMessage6 = fVar.a.obtainMessage(2);
                messageObtainMessage6.arg1 = 4;
                fVar.a.sendMessage(messageObtainMessage6);
                fVar.b.reset();
                fVar.c = null;
                fVar.d = (byte) 0;
                fVar.e = (byte) 0;
                fVar.f = 0;
            } else if (fVar.f != b6) {
                Logger.w("f", "Frame seq mismatch: Expected " + fVar.f + " but got parameter " + ((int) b6));
                Message messageObtainMessage7 = fVar.a.obtainMessage(2);
                messageObtainMessage7.arg1 = 5;
                fVar.a.sendMessage(messageObtainMessage7);
                fVar.b.reset();
                fVar.c = null;
                fVar.d = (byte) 0;
                fVar.e = (byte) 0;
                fVar.f = 0;
            } else {
                fVar.b.write(bArr2, 0, i);
                if (b6 == fVar.c.intValue() - 1) {
                    if (b4 == 3) {
                        Notification notification2 = new Notification(b3, fVar.b.toByteArray());
                        Message messageObtainMessage8 = fVar.a.obtainMessage(1);
                        messageObtainMessage8.obj = notification2;
                        fVar.a.sendMessage(messageObtainMessage8);
                    } else if (b4 == 2) {
                        Response response2 = new Response(b3, fVar.b.toByteArray());
                        ParserUtils.bytesToHex(fVar.b.toByteArray(), false);
                        Message messageObtainMessage9 = fVar.a.obtainMessage(0);
                        messageObtainMessage9.obj = response2;
                        fVar.a.sendMessage(messageObtainMessage9);
                    }
                    fVar.b.reset();
                    fVar.c = null;
                    fVar.d = (byte) 0;
                    fVar.e = (byte) 0;
                    fVar.f = 0;
                } else {
                    fVar.f++;
                }
            }
            if (byteBufferWrap.remaining() == 0) {
                return;
            }
        }
        Logger.w("e", "The length of received data is too short, " + byteBufferWrap.remaining());
        Message messageObtainMessage10 = this.b.obtainMessage(2);
        messageObtainMessage10.arg1 = 1;
        this.b.sendMessage(messageObtainMessage10);
    }
}
