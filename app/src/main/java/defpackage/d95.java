package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d95 extends c95 {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public d95(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new nd(), new nd(), new nd());
    }

    @Override // defpackage.c95
    public void A(byte[] bArr) {
        Parcel parcel = this.e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            this.e.writeByteArray(bArr);
        }
    }

    @Override // defpackage.c95
    public void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.e, 0);
    }

    @Override // defpackage.c95
    public void E(int i) {
        this.e.writeInt(i);
    }

    @Override // defpackage.c95
    public void G(Parcelable parcelable) {
        this.e.writeParcelable(parcelable, 0);
    }

    @Override // defpackage.c95
    public void I(String str) {
        this.e.writeString(str);
    }

    @Override // defpackage.c95
    public void a() {
        int i = this.i;
        if (i >= 0) {
            int i2 = this.d.get(i);
            int iDataPosition = this.e.dataPosition();
            this.e.setDataPosition(i2);
            this.e.writeInt(iDataPosition - i2);
            this.e.setDataPosition(iDataPosition);
        }
    }

    @Override // defpackage.c95
    public c95 b() {
        Parcel parcel = this.e;
        int iDataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f) {
            i = this.g;
        }
        return new d95(parcel, iDataPosition, i, this.h + "  ", this.a, this.b, this.c);
    }

    @Override // defpackage.c95
    public boolean g() {
        return this.e.readInt() != 0;
    }

    @Override // defpackage.c95
    public byte[] i() {
        int i = this.e.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.e.readByteArray(bArr);
        return bArr;
    }

    @Override // defpackage.c95
    public CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.e);
    }

    @Override // defpackage.c95
    public boolean m(int i) {
        while (true) {
            int i2 = this.j;
            int i3 = this.g;
            int i4 = this.k;
            if (i2 >= i3) {
                return i4 == i;
            }
            if (i4 == i) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.e.setDataPosition(this.j);
            int i5 = this.e.readInt();
            this.k = this.e.readInt();
            this.j += i5;
        }
    }

    @Override // defpackage.c95
    public int o() {
        return this.e.readInt();
    }

    @Override // defpackage.c95
    public Parcelable q() {
        return this.e.readParcelable(getClass().getClassLoader());
    }

    @Override // defpackage.c95
    public String s() {
        return this.e.readString();
    }

    @Override // defpackage.c95
    public void w(int i) {
        a();
        this.i = i;
        this.d.put(i, this.e.dataPosition());
        E(0);
        E(i);
    }

    @Override // defpackage.c95
    public void y(boolean z) {
        this.e.writeInt(z ? 1 : 0);
    }

    public d95(Parcel parcel, int i, int i2, String str, nd ndVar, nd ndVar2, nd ndVar3) {
        super(ndVar, ndVar2, ndVar3);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = parcel;
        this.f = i;
        this.g = i2;
        this.j = i;
        this.h = str;
    }
}
