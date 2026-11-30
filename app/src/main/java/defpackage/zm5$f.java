package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.location.AMapLocation;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zm5$f extends Handler {
    public final /* synthetic */ zm5 a;

    public zm5$f(zm5 zm5Var) {
        this.a = zm5Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Message messageObtainMessage;
        zm5 zm5Var;
        zm5$f zm5_f;
        try {
            super.handleMessage(message);
            zm5 zm5Var2 = this.a;
            if (zm5Var2.w) {
                return;
            }
            int i = message.what;
            if (i != 1) {
                if (i == 2) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 12;
                    messageObtain.obj = message.obj;
                    this.a.M.sendMessage(messageObtain);
                    if (zm5.a(this.a) == null) {
                        return;
                    } else {
                        return;
                    }
                }
                switch (i) {
                    case 5:
                        Bundle data = message.getData();
                        data.putBundle("optBundle", xp5.a(this.a.c));
                        zm5.v(this.a, 10, data);
                        break;
                    case 6:
                        Bundle data2 = message.getData();
                        lq5 lq5Var = this.a.e;
                        if (lq5Var != null) {
                            lq5Var.g(data2);
                        }
                        break;
                    case 7:
                        zm5.R(this.a, message.getData().getBoolean("ngpsAble"));
                        break;
                    case 8:
                        dq5.p(null, 2141);
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.what = 12;
                        messageObtain2.obj = message.obj;
                        this.a.M.sendMessage(messageObtain2);
                        if (zm5.a(this.a) == null && zm5.a(this.a).getCacheCallBack() && (zm5_f = this.a.d) != null) {
                            break;
                        }
                        break;
                    case 9:
                        zm5.S(message.getData().getBoolean("installMockApp"));
                        break;
                    case 10:
                        zm5.y(zm5Var2, (AMapLocation) message.obj);
                        break;
                    default:
                        switch (i) {
                            case 13:
                                yo5 yo5Var = zm5Var2.a;
                                if (yo5Var == null) {
                                    AMapLocation aMapLocation = new AMapLocation("LBS");
                                    aMapLocation.setErrorCode(33);
                                    zm5.y(this.a, aMapLocation);
                                } else {
                                    zm5.y(zm5Var2, yo5Var);
                                }
                                break;
                            case 14:
                                Bundle data3 = message.getData();
                                data3.putBundle("optBundle", xp5.a(this.a.c));
                                zm5.v(this.a, 18, data3);
                                break;
                            default:
                                switch (i) {
                                    case 17:
                                        dq5.p(null, 2131);
                                        break;
                                    case 18:
                                        Bundle data4 = message.getData();
                                        if (zm5.I(this.a) != null) {
                                            zm5.I(this.a).f(data4);
                                        }
                                        break;
                                    case 19:
                                        AMapLocation parcelable = message.getData().getParcelable("loc");
                                        if (parcelable != null && zm5.Z(this.a) != null) {
                                            zm5.Z(this.a).onReGeoLocation(parcelable);
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (i) {
                                            case 100:
                                                dq5.p(null, 2155);
                                            case 101:
                                                Message messageObtain3 = Message.obtain();
                                                messageObtain3.what = 1028;
                                                messageObtain3.obj = message.obj;
                                                this.a.M.sendMessage(messageObtain3);
                                                if (zm5.a(this.a) == null || !zm5.a(this.a).getCacheCallBack() || (zm5_f = this.a.d) == null) {
                                                }
                                                break;
                                            case 102:
                                                Bundle data5 = message.getData();
                                                data5.putBundle("optBundle", xp5.a(this.a.c));
                                                zm5.v(this.a, 15, data5);
                                                break;
                                            case 103:
                                                Bundle data6 = message.getData();
                                                if (zm5.T(this.a) != null) {
                                                    zm5.T(this.a).f(data6);
                                                }
                                                break;
                                        }
                                        break;
                                }
                            case 15:
                                messageObtainMessage = Message.obtain();
                                messageObtainMessage.what = 16;
                                messageObtainMessage.obj = message.obj;
                                zm5Var = this.a;
                                break;
                        }
                        break;
                }
                return;
                zm5_f.removeMessages(13);
                return;
            }
            messageObtainMessage = zm5Var2.M.obtainMessage();
            messageObtainMessage.what = 11;
            messageObtainMessage.setData(message.getData());
            zm5Var = this.a;
            zm5Var.M.sendMessage(messageObtainMessage);
        } catch (Throwable th) {
            xp5.h(th, "AmapLocationManager$MainHandler", 0 == 0 ? "handleMessage" : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm5$f(zm5 zm5Var, Looper looper) {
        super(looper);
        this.a = zm5Var;
    }
}
