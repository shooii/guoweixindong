package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class fb4 {
    public static Bundle a(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iT);
        return bundle;
    }

    public static byte[] b(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iT);
        return bArrCreateByteArray;
    }

    public static float[] c(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iT);
        return fArrCreateFloatArray;
    }

    public static int[] d(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iT);
        return iArrCreateIntArray;
    }

    public static Parcelable e(Parcel parcel, int i, Parcelable$Creator parcelable$Creator) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) parcelable$Creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iT);
        return parcelable;
    }

    public static String f(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iT);
        return string;
    }

    public static String[] g(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iT);
        return strArrCreateStringArray;
    }

    public static ArrayList h(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iT);
        return arrayListCreateStringArrayList;
    }

    public static Object[] i(Parcel parcel, int i, Parcelable$Creator parcelable$Creator) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(parcelable$Creator);
        parcel.setDataPosition(iDataPosition + iT);
        return objArrCreateTypedArray;
    }

    public static ArrayList j(Parcel parcel, int i, Parcelable$Creator parcelable$Creator) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(parcelable$Creator);
        parcel.setDataPosition(iDataPosition + iT);
        return arrayListCreateTypedArrayList;
    }

    public static void k(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        throw new fb4$a("Overread allowed size end=" + i, parcel);
    }

    public static int l(int i) {
        return (char) i;
    }

    public static boolean m(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static double n(Parcel parcel, int i) {
        w(parcel, i, 8);
        return parcel.readDouble();
    }

    public static float o(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readFloat();
    }

    public static int p(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder q(Parcel parcel, int i) {
        int iT = t(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iT == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iT);
        return strongBinder;
    }

    public static int r(Parcel parcel, int i) {
        w(parcel, i, 4);
        return parcel.readInt();
    }

    public static long s(Parcel parcel, int i) {
        w(parcel, i, 8);
        return parcel.readLong();
    }

    public static int t(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void u(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + t(parcel, i));
    }

    public static int v(Parcel parcel) {
        int iP = p(parcel);
        int iT = t(parcel, iP);
        int iL = l(iP);
        int iDataPosition = parcel.dataPosition();
        if (iL != 20293) {
            throw new fb4$a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iP))), parcel);
        }
        int i = iT + iDataPosition;
        if (i >= iDataPosition && i <= parcel.dataSize()) {
            return i;
        }
        throw new fb4$a("Size read is invalid start=" + iDataPosition + " end=" + i, parcel);
    }

    public static void w(Parcel parcel, int i, int i2) {
        int iT = t(parcel, i);
        if (iT == i2) {
            return;
        }
        throw new fb4$a("Expected size " + i2 + " got " + iT + " (0x" + Integer.toHexString(iT) + ")", parcel);
    }
}
