package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import defpackage.d44;
import defpackage.od;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    public static int a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, od odVar) {
        return d(list, new a$f(parcelFileDescriptorRewinder, odVar));
    }

    public static int b(List list, InputStream inputStream, od odVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new d44(inputStream, odVar);
        }
        inputStream.mark(5242880);
        return d(list, new a$e(inputStream, odVar));
    }

    public static int c(List list, ByteBuffer byteBuffer, od odVar) {
        if (byteBuffer == null) {
            return -1;
        }
        return d(list, new a$d(byteBuffer, odVar));
    }

    public static int d(List list, a$g a_g) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iA = a_g.a((ImageHeaderParser) list.get(i));
            if (iA != -1) {
                return iA;
            }
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType e(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, od odVar) {
        return h(list, new a$c(parcelFileDescriptorRewinder, odVar));
    }

    public static ImageHeaderParser$ImageType f(List list, InputStream inputStream, od odVar) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new d44(inputStream, odVar);
        }
        inputStream.mark(5242880);
        return h(list, new a$a(inputStream));
    }

    public static ImageHeaderParser$ImageType g(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser$ImageType.UNKNOWN : h(list, new a$b(byteBuffer));
    }

    public static ImageHeaderParser$ImageType h(List list, a$h a_h) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser$ImageType imageHeaderParser$ImageTypeA = a_h.a((ImageHeaderParser) list.get(i));
            if (imageHeaderParser$ImageTypeA != ImageHeaderParser$ImageType.UNKNOWN) {
                return imageHeaderParser$ImageTypeA;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }
}
