package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d90 extends f90 {
    public final op3 h = new op3();
    public final np3 i = new np3();
    public int j = -1;
    public final boolean k;
    public final int l;
    public final d90$b[] m;
    public d90$b n;
    public List o;
    public List p;
    public d90$c q;
    public int r;

    public d90(int i, List list) {
        this.l = i == -1 ? 1 : i;
        this.k = list != null && zc0.C(list);
        this.m = new d90$b[8];
        int i2 = 0;
        while (true) {
            d90$b[] d90_bArr = this.m;
            if (i2 >= 8) {
                this.n = d90_bArr[0];
                return;
            } else {
                d90_bArr[i2] = new d90$b();
                i2++;
            }
        }
    }

    private void G() {
        for (int i = 0; i < 8; i++) {
            this.m[i].l();
        }
    }

    private List r() {
        d90$a d90_aC;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.m[i].j() && this.m[i].k() && (d90_aC = this.m[i].c()) != null) {
                arrayList.add(d90_aC);
            }
        }
        Collections.sort(arrayList, d90$a.b());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((d90$a) arrayList.get(i2)).a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public final void A(int i) {
        if (i == 160) {
            this.n.a((char) 13252);
            return;
        }
        nn2.h("Cea708Decoder", "Invalid G3 character: " + i);
        this.n.a('_');
    }

    public final void B() {
        this.n.m(this.i.h(4), this.i.h(2), this.i.h(2), this.i.g(), this.i.g(), this.i.h(3), this.i.h(3));
    }

    public final void C() {
        int iH = d90$b.h(this.i.h(2), this.i.h(2), this.i.h(2), this.i.h(2));
        int iH2 = d90$b.h(this.i.h(2), this.i.h(2), this.i.h(2), this.i.h(2));
        this.i.r(2);
        this.n.n(iH, iH2, d90$b.g(this.i.h(2), this.i.h(2), this.i.h(2)));
    }

    public final void D() {
        this.i.r(4);
        int iH = this.i.h(4);
        this.i.r(2);
        this.n.o(iH, this.i.h(6));
    }

    public final void E() {
        int iH = d90$b.h(this.i.h(2), this.i.h(2), this.i.h(2), this.i.h(2));
        int iH2 = this.i.h(2);
        int iG = d90$b.g(this.i.h(2), this.i.h(2), this.i.h(2));
        if (this.i.g()) {
            iH2 |= 4;
        }
        boolean zG = this.i.g();
        int iH3 = this.i.h(2);
        int iH4 = this.i.h(2);
        int iH5 = this.i.h(2);
        this.i.r(8);
        this.n.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    public final void F() {
        d90$c d90_c = this.q;
        if (d90_c.d != (d90_c.b * 2) - 1) {
            nn2.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.q.b * 2) - 1) + ", but current index is " + this.q.d + " (sequence number " + this.q.a + ");");
        }
        np3 np3Var = this.i;
        d90$c d90_c2 = this.q;
        np3Var.o(d90_c2.c, d90_c2.d);
        boolean z = false;
        while (this.i.b() > 0) {
            int iH = this.i.h(3);
            int iH2 = this.i.h(5);
            if (iH == 7) {
                this.i.r(2);
                iH = this.i.h(6);
                if (iH < 7) {
                    nn2.h("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH == 0) {
                    break;
                }
                nn2.h("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                break;
            }
            int i = this.l;
            np3 np3Var2 = this.i;
            if (iH != i) {
                np3Var2.s(iH2);
            } else {
                int iE = np3Var2.e() + (iH2 * 8);
                while (this.i.e() < iE) {
                    int iH3 = this.i.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.i.h(8);
                        if (iH4 <= 31) {
                            u(iH4);
                        } else {
                            if (iH4 <= 127) {
                                z(iH4);
                            } else if (iH4 <= 159) {
                                v(iH4);
                            } else if (iH4 <= 255) {
                                A(iH4);
                            } else {
                                nn2.h("Cea708Decoder", "Invalid extended command: " + iH4);
                            }
                            z = true;
                        }
                    } else if (iH3 <= 31) {
                        s(iH3);
                    } else {
                        if (iH3 <= 127) {
                            x(iH3);
                        } else if (iH3 <= 159) {
                            t(iH3);
                        } else if (iH3 <= 255) {
                            y(iH3);
                        } else {
                            nn2.h("Cea708Decoder", "Invalid base command: " + iH3);
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            this.o = r();
        }
    }

    @Override // defpackage.f90, defpackage.xp4
    public /* bridge */ /* synthetic */ void b(long j) {
        super.b(j);
    }

    @Override // defpackage.f90, defpackage.ep0
    public void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        this.r = 0;
        this.n = this.m[0];
        G();
        this.q = null;
    }

    @Override // defpackage.f90
    public wp4 g() {
        List list = this.o;
        this.p = list;
        return new g90((List) fw3.n(list));
    }

    @Override // defpackage.f90
    public void h(aq4 aq4Var) {
        d90$c d90_c;
        ByteBuffer byteBuffer = (ByteBuffer) fw3.n(aq4Var.d);
        this.h.d0(byteBuffer.array(), byteBuffer.limit());
        while (this.h.a() >= 3) {
            int iQ = this.h.Q();
            int i = iQ & 3;
            boolean z = (iQ & 4) == 4;
            byte bQ = (byte) this.h.Q();
            byte bQ2 = (byte) this.h.Q();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        q();
                        int i2 = (bQ & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            G();
                            nn2.h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = bQ & Command.COMMAND_GESTURE_DISABLED;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        d90_c = new d90$c(i2, i4);
                        this.q = d90_c;
                        byte[] bArr = d90_c.c;
                        int i5 = d90_c.d;
                        d90_c.d = i5 + 1;
                        bArr[i5] = bQ2;
                    } else {
                        fw3.d(i == 2);
                        d90_c = this.q;
                        if (d90_c == null) {
                            nn2.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = d90_c.c;
                            int i6 = d90_c.d;
                            int i7 = i6 + 1;
                            d90_c.d = i7;
                            bArr2[i6] = bQ;
                            d90_c.d = i6 + 2;
                            bArr2[i7] = bQ2;
                        }
                    }
                    if (d90_c.d == (d90_c.b * 2) - 1) {
                        q();
                    }
                }
            }
        }
    }

    @Override // defpackage.f90
    public /* bridge */ /* synthetic */ aq4 i() {
        return super.i();
    }

    @Override // defpackage.f90
    public /* bridge */ /* synthetic */ bq4 j() {
        return super.j();
    }

    @Override // defpackage.f90
    public boolean m() {
        return this.o != this.p;
    }

    @Override // defpackage.f90
    public /* bridge */ /* synthetic */ void n(aq4 aq4Var) {
        super.n(aq4Var);
    }

    public final void q() {
        if (this.q == null) {
            return;
        }
        F();
        this.q = null;
    }

    @Override // defpackage.f90, defpackage.ep0
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    public final void s(int i) {
        if (i != 0) {
            if (i == 3) {
                this.o = r();
                return;
            }
            if (i == 8) {
                this.n.b();
                return;
            }
            switch (i) {
                case 12:
                    G();
                    break;
                case 13:
                    this.n.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        nn2.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.i.r(8);
                    } else if (i >= 24 && i <= 31) {
                        nn2.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                        this.i.r(16);
                    } else {
                        nn2.h("Cea708Decoder", "Invalid C0 command: " + i);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void t(int i) {
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.r != i3) {
                    this.r = i3;
                    this.n = this.m[i3];
                }
                break;
            case 136:
                while (i2 <= 8) {
                    if (this.i.g()) {
                        this.m[8 - i2].e();
                    }
                    i2++;
                }
                break;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.i.g()) {
                        this.m[8 - i4].p(true);
                    }
                }
                break;
            case 138:
                while (i2 <= 8) {
                    if (this.i.g()) {
                        this.m[8 - i2].p(false);
                    }
                    i2++;
                }
                break;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.i.g()) {
                        d90$b d90_b = this.m[8 - i5];
                        d90_b.p(!d90_b.k());
                    }
                }
                break;
            case 140:
                while (i2 <= 8) {
                    if (this.i.g()) {
                        this.m[8 - i2].l();
                    }
                    i2++;
                }
                break;
            case 141:
                this.i.r(8);
                break;
            case 142:
                break;
            case 143:
                G();
                break;
            case 144:
                if (this.n.i()) {
                    B();
                } else {
                    this.i.r(16);
                }
                break;
            case 145:
                if (this.n.i()) {
                    C();
                } else {
                    this.i.r(24);
                }
                break;
            case 146:
                if (this.n.i()) {
                    D();
                } else {
                    this.i.r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                nn2.h("Cea708Decoder", "Invalid C1 command: " + i);
                break;
            case 151:
                if (this.n.i()) {
                    E();
                } else {
                    this.i.r(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i6 = i - 152;
                w(i6);
                if (this.r != i6) {
                    this.r = i6;
                    this.n = this.m[i6];
                }
                break;
        }
    }

    public final void u(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.i.r(8);
        } else if (i <= 23) {
            this.i.r(16);
        } else if (i <= 31) {
            this.i.r(24);
        }
    }

    public final void v(int i) {
        if (i <= 135) {
            this.i.r(32);
            return;
        }
        if (i <= 143) {
            this.i.r(40);
        } else if (i <= 159) {
            this.i.r(2);
            this.i.r(this.i.h(6) * 8);
        }
    }

    public final void w(int i) {
        d90$b d90_b = this.m[i];
        this.i.r(2);
        boolean zG = this.i.g();
        this.i.r(2);
        int iH = this.i.h(3);
        boolean zG2 = this.i.g();
        int iH2 = this.i.h(7);
        int iH3 = this.i.h(8);
        int iH4 = this.i.h(4);
        int iH5 = this.i.h(4);
        this.i.r(2);
        this.i.r(6);
        this.i.r(2);
        d90_b.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.i.h(3), this.i.h(3));
    }

    public final void x(int i) {
        d90$b d90_b = this.n;
        if (i == 127) {
            d90_b.a((char) 9835);
        } else {
            d90_b.a((char) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
        }
    }

    public final void y(int i) {
        this.n.a((char) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
    }

    public final void z(int i) {
        if (i == 32) {
            this.n.a(' ');
            return;
        }
        if (i == 33) {
            this.n.a((char) 160);
            return;
        }
        if (i == 37) {
            this.n.a((char) 8230);
            return;
        }
        if (i == 42) {
            this.n.a((char) 352);
            return;
        }
        if (i == 44) {
            this.n.a((char) 338);
            return;
        }
        if (i == 63) {
            this.n.a((char) 376);
            return;
        }
        if (i == 57) {
            this.n.a((char) 8482);
            return;
        }
        if (i == 58) {
            this.n.a((char) 353);
            return;
        }
        if (i == 60) {
            this.n.a((char) 339);
            return;
        }
        if (i == 61) {
            this.n.a((char) 8480);
            return;
        }
        switch (i) {
            case 48:
                this.n.a((char) 9608);
                break;
            case 49:
                this.n.a((char) 8216);
                break;
            case 50:
                this.n.a((char) 8217);
                break;
            case 51:
                this.n.a((char) 8220);
                break;
            case 52:
                this.n.a((char) 8221);
                break;
            case 53:
                this.n.a((char) 8226);
                break;
            default:
                switch (i) {
                    case 118:
                        this.n.a((char) 8539);
                        break;
                    case 119:
                        this.n.a((char) 8540);
                        break;
                    case 120:
                        this.n.a((char) 8541);
                        break;
                    case 121:
                        this.n.a((char) 8542);
                        break;
                    case 122:
                        this.n.a((char) 9474);
                        break;
                    case 123:
                        this.n.a((char) 9488);
                        break;
                    case 124:
                        this.n.a((char) 9492);
                        break;
                    case 125:
                        this.n.a((char) 9472);
                        break;
                    case 126:
                        this.n.a((char) 9496);
                        break;
                    case 127:
                        this.n.a((char) 9484);
                        break;
                    default:
                        nn2.h("Cea708Decoder", "Invalid G2 character: " + i);
                        break;
                }
                break;
        }
    }
}
