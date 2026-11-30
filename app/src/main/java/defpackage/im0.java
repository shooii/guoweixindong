package defpackage;

import android.database.Cursor;
import android.widget.Filter;
import android.widget.Filter$FilterResults;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class im0 extends Filter {
    public im0$a a;

    public im0(im0$a im0_a) {
        this.a = im0_a;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.a.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter$FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorB = this.a.b(charSequence);
        Filter$FilterResults filter$FilterResults = new Filter$FilterResults();
        if (cursorB != null) {
            filter$FilterResults.count = cursorB.getCount();
            filter$FilterResults.values = cursorB;
            return filter$FilterResults;
        }
        filter$FilterResults.count = 0;
        filter$FilterResults.values = null;
        return filter$FilterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter$FilterResults filter$FilterResults) {
        Cursor cursorC = this.a.c();
        Object obj = filter$FilterResults.values;
        if (obj == null || obj == cursorC) {
            return;
        }
        this.a.a((Cursor) obj);
    }
}
