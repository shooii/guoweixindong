package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.iflytek.sparkchain.utils.Encrypter;
import com.tencent.rtmp.TXLiveConstants;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zm5$d extends Handler {
    public final /* synthetic */ zm5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm5$d(zm5 zm5Var, Looper looper) {
        super(looper);
        this.a = zm5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ?? r0 = 0;
        try {
            super.handleMessage(message);
            if (wp5.L) {
                Log.e("AMapLocationClient", "SERVICE_NOT_AVAILABLE");
            }
            int i = message.what;
            if (i == 11) {
                zm5.w(this.a, message.getData());
                return;
            }
            if (i == 12) {
                zm5.x(this.a, message);
                return;
            }
            if (i == 16) {
                zm5.O(this.a, message);
                return;
            }
            if (i == 1011) {
                zm5.v(this.a, 14, null);
                this.a.n0();
                return;
            }
            try {
                switch (i) {
                    case 1002:
                        zm5.A(this.a, (AMapLocationListener) message.obj);
                        break;
                    case 1003:
                        zm5.p0(this.a);
                        zm5.v(this.a, 13, null);
                        break;
                    case 1004:
                        zm5.s0(this.a);
                        zm5.v(this.a, 14, null);
                        break;
                    case TXLiveConstants.PUSH_EVT_CHANGE_RESOLUTION /* 1005 */:
                        zm5.Q(this.a, (AMapLocationListener) message.obj);
                        break;
                    default:
                        switch (i) {
                            case 1014:
                                zm5.Y(this.a, message);
                                break;
                            case 1015:
                                zm5 zm5Var = this.a;
                                zm5Var.e.j(zm5Var.c);
                                break;
                            case 1016:
                                if (!gq5.f0(zm5.f0(this.a))) {
                                    boolean zT = this.a.e.t();
                                    zm5 zm5Var2 = this.a;
                                    if (!zT) {
                                        zm5.w0(zm5Var2);
                                    } else {
                                        zm5.u(zm5Var2, 1016, 1000L);
                                    }
                                } else {
                                    zp5.a();
                                    zm5.t0(this.a);
                                }
                                break;
                            case 1017:
                                this.a.e.b();
                                zm5.t(this.a, 1025);
                                break;
                            case TXLiveConstants.PUSH_EVT_ROOM_IN /* 1018 */:
                                zm5 zm5Var3 = this.a;
                                AMapLocationClientOption aMapLocationClientOption = (AMapLocationClientOption) message.obj;
                                zm5Var3.c = aMapLocationClientOption;
                                if (aMapLocationClientOption != null) {
                                    zm5.y0(zm5Var3);
                                }
                                break;
                            default:
                                switch (i) {
                                    case 1023:
                                        zm5.e0(this.a, message);
                                        break;
                                    case Encrypter.BUFFER_SIZE /* 1024 */:
                                        zm5.j0(this.a, message);
                                        break;
                                    case 1025:
                                        if (this.a.e.C()) {
                                            this.a.e.b();
                                            zm5 zm5Var4 = this.a;
                                            zm5Var4.e.j(zm5Var4.c);
                                        }
                                        break;
                                    case 1026:
                                        zp5.c();
                                        zm5.T(this.a).i(this.a.c);
                                        break;
                                    case 1027:
                                        zm5.T(this.a).b();
                                        break;
                                    case 1028:
                                        zm5.P(this.a, (AMapLocation) message.obj);
                                        break;
                                    case 1029:
                                        Bundle bundle = new Bundle();
                                        bundle.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                        zm5.v(this.a, 16, bundle);
                                        break;
                                    case 1030:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                        zm5.v(this.a, 17, bundle2);
                                        break;
                                    case TXLiveConstants.PUSH_EVT_ROOM_USER_ENTER /* 1031 */:
                                        if (this.a.c.isSysNetworkLocEnable()) {
                                            zm5.I(this.a).i(this.a.c);
                                            zm5.u(this.a, TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE, 300000L);
                                        }
                                        break;
                                    case TXLiveConstants.PUSH_EVT_ROOM_USER_EXIT /* 1032 */:
                                        zm5.I(this.a).b();
                                        zm5.t(this.a, TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE);
                                        break;
                                    case TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE /* 1033 */:
                                        if (zm5.I(this.a).p()) {
                                            zm5.I(this.a).b();
                                            zm5.I(this.a).i(this.a.c);
                                        }
                                        zm5.u(this.a, TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE, 300000L);
                                        break;
                                    case TXLiveConstants.PUSH_EVT_ROOM_USER_AUDIO_STATE /* 1034 */:
                                        Bundle data = message.getData();
                                        AMapLocation parcelable = data.getParcelable("mapLoc");
                                        ro5 ro5Var = (ro5) data.getParcelable("entity");
                                        data.getSerializable("ex");
                                        zm5.z(this.a, parcelable, ro5Var);
                                        break;
                                }
                                break;
                        }
                        zm5.u(this.a, 1025, 300000L);
                        break;
                }
            } catch (Throwable th) {
                th = th;
                r0 = message;
                if (r0 == 0) {
                    r0 = "handleMessage";
                }
                xp5.h(th, "AMapLocationManage$MHandlerr", r0);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
