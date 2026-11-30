package androidx.appcompat.app;

import android.R$id;
import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AlertController$b$b extends CursorAdapter {
    public final int a;
    public final int b;
    public final /* synthetic */ AlertController$RecycleListView c;
    public final /* synthetic */ AlertController d;
    public final /* synthetic */ AlertController$b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertController$b$b(AlertController$b alertController$b, Context context, Cursor cursor, boolean z, AlertController$RecycleListView alertController$RecycleListView, AlertController alertController) {
        super(context, cursor, z);
        this.e = alertController$b;
        this.c = alertController$RecycleListView;
        this.d = alertController;
        Cursor cursor2 = getCursor();
        this.a = cursor2.getColumnIndexOrThrow(alertController$b.L);
        this.b = cursor2.getColumnIndexOrThrow(alertController$b.M);
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        ((CheckedTextView) view.findViewById(R$id.text1)).setText(cursor.getString(this.a));
        this.c.setItemChecked(cursor.getPosition(), cursor.getInt(this.b) == 1);
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.e.b.inflate(this.d.M, viewGroup, false);
    }
}
