package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class w31$b implements Parcelable {
    public static final Parcelable$Creator<w31$b> CREATOR = new w31$b$a();
    public int a;
    public final UUID b;
    public final String c;
    public final String d;
    public final byte[] e;

    public w31$b(Parcel parcel) {
        this.b = new UUID(parcel.readLong(), parcel.readLong());
        this.c = parcel.readString();
        this.d = (String) f85.h(parcel.readString());
        this.e = parcel.createByteArray();
    }

    public w31$b a(byte[] bArr) {
        return new w31$b(this.b, this.c, this.d, bArr);
    }

    public boolean b(UUID uuid) {
        return ev.a.equals(this.b) || uuid.equals(this.b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w31$b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        w31$b w31_b = (w31$b) obj;
        return Objects.equals(this.c, w31_b.c) && Objects.equals(this.d, w31_b.d) && Objects.equals(this.b, w31_b.b) && Arrays.equals(this.e, w31_b.e);
    }

    public int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode() * 31;
        String str = this.c;
        int iHashCode2 = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.d.hashCode()) * 31) + Arrays.hashCode(this.e);
        this.a = iHashCode2;
        return iHashCode2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.b.getMostSignificantBits());
        parcel.writeLong(this.b.getLeastSignificantBits());
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeByteArray(this.e);
    }

    public w31$b(UUID uuid, String str, String str2, byte[] bArr) {
        this.b = (UUID) fw3.n(uuid);
        this.c = str;
        this.d = vz2.p((String) fw3.n(str2));
        this.e = bArr;
    }

    public w31$b(UUID uuid, String str, byte[] bArr) {
        this(uuid, null, str, bArr);
    }
}
