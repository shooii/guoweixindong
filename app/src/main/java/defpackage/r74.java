package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.Response;
import com.bluetrum.devicemanager.cmd.payloadhandler.BytePayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.IntegerPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.KeyPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.MtuPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.PowerPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.RemoteEqSettingPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.RemoteEqSettingsPayloadHandler;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.common.ComonInfo;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import com.bluetrum.devicemanager.eventbus.DeviceInfoEvent;
import com.bluetrum.devicemanager.models.DeviceProfile;
import com.bluetrum.utils.ParserUtils;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import net.bitdynamic.bitdynamicapp.view.MainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class r74 {
    public final Handler a;
    public byte b;
    public v54 c;
    public g64 d;
    public kr$c e;
    public final ByteArrayOutputStream f;
    public Integer g;
    public byte h;
    public byte i;
    public int j;

    public r74(g64 g64Var, v54 v54Var) {
        this.b = (byte) 0;
        this.f = new ByteArrayOutputStream();
        this.g = null;
        this.e = null;
        this.d = g64Var;
        this.c = v54Var;
        HandlerThread handlerThread = new HandlerThread("THREAD_NAME_HANDLE_FRAME");
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper());
    }

    public static /* synthetic */ void a(r74 r74Var, byte[] bArr) {
        r74Var.g(bArr);
    }

    public void b(byte b, byte b2, byte[] bArr) {
        try {
            if (b2 == -1) {
                int iIntValue = new MtuPayloadHandler(bArr).call().intValue();
                if (b == 39) {
                    this.c.d(iIntValue);
                    Request requestDefaultInfoRequest = DeviceInfoRequest.defaultInfoRequest();
                    g64 g64Var = this.d;
                    if (g64Var != null) {
                        g64Var.a(requestDefaultInfoRequest);
                    }
                    kr$c kr_c = this.e;
                    if (kr_c != null) {
                        kr_c.a(requestDefaultInfoRequest);
                    }
                }
                DeviceInfoEvent deviceInfoEvent = new DeviceInfoEvent();
                deviceInfoEvent.setLinkState(1);
                l91.c().k(deviceInfoEvent);
                return;
            }
            if (b2 == 1) {
                ParserUtils.bytesToHex(bArr, true);
                if (b == 39) {
                    ComonInfo.queryMTUSuccess = true;
                }
                DeviceInfoRepository.getInstance().updateDevicePower(new PowerPayloadHandler(bArr).call());
                return;
            }
            if (b2 == 2) {
                new IntegerPayloadHandler(bArr).call().getClass();
                return;
            }
            if (b2 == 4) {
                DeviceInfoRepository.getInstance().updateEqSetting(new RemoteEqSettingPayloadHandler(bArr).call());
                return;
            }
            if (b2 == 5) {
                DeviceInfoRepository.getInstance().updateKeyMap(new KeyPayloadHandler(bArr).call());
                return;
            }
            if (b2 == 8) {
                DeviceInfoRepository.getInstance().updateWorkMode(Integer.valueOf(new BytePayloadHandler(bArr).call().byteValue()));
            } else if (b2 == 21) {
                new RemoteEqSettingsPayloadHandler(bArr).call();
            } else if (b2 == -6) {
                DeviceInfoRepository.getInstance().updateDeviceProfile(new DeviceProfile(bArr));
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    public void c(byte b, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.remaining() >= 2) {
            byte b2 = byteBufferWrap.get();
            int i = byteBufferWrap.get();
            if (i <= byteBufferWrap.remaining()) {
                byte[] bArr2 = new byte[i];
                byteBufferWrap.get(bArr2);
                b(b, b2, bArr2);
            }
        }
    }

    public void d(byte[] bArr) {
        this.a.post(new q74(this, bArr));
    }

    public final void e(Response response) {
        byte command = response.getCommand();
        byte[] payload = response.getPayload();
        if (command == 40) {
            c(command, payload);
            return;
        }
        if (command != 65) {
            ParserUtils.bytesToHex(payload, false);
            return;
        }
        ParserUtils.bytesToHex(payload, false);
        if (payload.length >= 2) {
            byte b = payload[0];
            byte b2 = payload[1];
            if (b == 1) {
                t32.e5(b2 == 1 ? 1 : 0);
            }
        }
    }

    public final void f(Response response) {
        byte command = response.getCommand();
        byte[] payload = response.getPayload();
        if (payload == null || payload.length == 0) {
            return;
        }
        if (command == 39) {
            c(command, payload);
            return;
        }
        if (command == 45) {
            byte b = payload[0];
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
        if (command == 60) {
            Arrays.toString(payload);
            if (payload.length <= 0 || payload[0] != 0) {
                return;
            }
            int i = us.m;
            if (i == 1) {
                us.m = 2;
                return;
            } else {
                if (i == 3) {
                    us.m = 4;
                    return;
                }
                return;
            }
        }
        if (command == 64 && payload[0] == 0) {
            int i2 = fy1.L;
            if (i2 == 1) {
                fy1.L = 2;
                MainActivity.I1(true);
            } else if (i2 == 3) {
                fy1.L = 4;
                MainActivity.I1(false);
            }
        }
    }

    public final /* synthetic */ void g(byte[] bArr) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            while (byteBufferWrap.remaining() >= 5) {
                byteBufferWrap.get();
                byte b = byteBufferWrap.get();
                byte b2 = byteBufferWrap.get();
                byte b3 = byteBufferWrap.get();
                byte b4 = (byte) (b3 & 15);
                byte b5 = (byte) (((b3 >> 4) & 15) + 1);
                int i = byteBufferWrap.get() & Command.INFO_MAX_PACKET_SIZE;
                if (byteBufferWrap.remaining() < i) {
                    return;
                }
                byte[] bArr2 = new byte[i];
                byteBufferWrap.get(bArr2);
                r74 r74Var = this;
                r74Var.h(b, b2, bArr2, b5, b4);
                if (byteBufferWrap.remaining() == 0) {
                    return;
                } else {
                    this = r74Var;
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final boolean h(byte b, byte b2, byte[] bArr, int i, int i2) {
        Integer num = this.g;
        if (num == null) {
            this.g = Integer.valueOf(i);
            this.h = b;
            this.i = b2;
            this.j = 0;
        } else {
            if (this.h != b && this.i != b2 && num.intValue() != i) {
                i();
                return false;
            }
            if (this.j != i2) {
                i();
                return false;
            }
        }
        this.f.write(bArr, 0, bArr.length);
        if (i2 != this.g.intValue() - 1) {
            this.j++;
            return true;
        }
        if (b2 == 3) {
            e(new Response(b, this.f.toByteArray()));
        } else if (b2 == 2) {
            f(new Response(b, this.f.toByteArray()));
            ParserUtils.bytesToHex(this.f.toByteArray(), false);
        }
        i();
        return true;
    }

    public void i() {
        this.f.reset();
        this.g = null;
        this.h = (byte) 0;
        this.i = (byte) 0;
        this.j = 0;
    }

    public r74(kr$c kr_c, v54 v54Var) {
        this.b = (byte) 0;
        this.f = new ByteArrayOutputStream();
        this.g = null;
        this.d = null;
        this.e = kr_c;
        this.c = v54Var;
        HandlerThread handlerThread = new HandlerThread("THREAD_NAME_HANDLE_FRAME");
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper());
    }
}
