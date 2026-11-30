package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.View$OnClickListener;
import android.view.View$OnFocusChangeListener;
import android.view.View$OnKeyListener;
import android.view.ViewGroup;
import android.widget.AdapterView$OnItemClickListener;
import android.widget.AdapterView$OnItemSelectedListener;
import android.widget.ImageView;
import android.widget.TextView$OnEditorActionListener;
import com.iflytek.sparkchain.utils.DataUtil;
import defpackage.a34;
import defpackage.bd0;
import defpackage.hm0;
import defpackage.i14;
import defpackage.j24;
import defpackage.k04;
import defpackage.kr4;
import defpackage.mc5;
import defpackage.t04;
import defpackage.tz4;
import defpackage.va5;
import defpackage.w05;
import defpackage.y14;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SearchView extends b implements bd0 {
    public Rect A;
    public int[] B;
    public int[] C;
    public final ImageView D;
    public final Drawable E;
    public final int F;
    public final int G;
    public final Intent H;
    public final Intent I;
    public final CharSequence J;
    public View$OnFocusChangeListener K;
    public View$OnClickListener L;
    public boolean M;
    public boolean N;
    public hm0 O;
    public boolean P;
    public CharSequence Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public CharSequence V;
    public CharSequence W;
    public boolean c0;
    public int d0;
    public SearchableInfo e0;
    public Bundle f0;
    public final Runnable g0;
    public Runnable h0;
    public final WeakHashMap i0;
    public final View$OnClickListener j0;
    public View$OnKeyListener k0;
    public final TextView$OnEditorActionListener l0;
    public final AdapterView$OnItemClickListener m0;
    public final AdapterView$OnItemSelectedListener n0;
    public TextWatcher o0;
    public final SearchView$SearchAutoComplete p;
    public final View q;
    public final View r;
    public final View s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final View x;
    public SearchView$p y;
    public Rect z;

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z = new Rect();
        this.A = new Rect();
        this.B = new int[2];
        this.C = new int[2];
        this.g0 = new SearchView$b(this);
        this.h0 = new SearchView$c(this);
        this.i0 = new WeakHashMap();
        SearchView$f searchView$f = new SearchView$f(this);
        this.j0 = searchView$f;
        this.k0 = new SearchView$g(this);
        SearchView$h searchView$h = new SearchView$h(this);
        this.l0 = searchView$h;
        SearchView$i searchView$i = new SearchView$i(this);
        this.m0 = searchView$i;
        SearchView$j searchView$j = new SearchView$j(this);
        this.n0 = searchView$j;
        this.o0 = new SearchView$a(this);
        tz4 tz4VarU = tz4.u(context, attributeSet, a34.Z1, i, 0);
        va5.b0(this, context, a34.Z1, attributeSet, tz4VarU.q(), i, 0);
        LayoutInflater.from(context).inflate(tz4VarU.m(a34.j2, y14.r), (ViewGroup) this, true);
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) findViewById(i14.C);
        this.p = searchView$SearchAutoComplete;
        searchView$SearchAutoComplete.setSearchView(this);
        this.q = findViewById(i14.y);
        View viewFindViewById = findViewById(i14.B);
        this.r = viewFindViewById;
        View viewFindViewById2 = findViewById(i14.I);
        this.s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(i14.w);
        this.t = imageView;
        ImageView imageView2 = (ImageView) findViewById(i14.z);
        this.u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(i14.x);
        this.v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(i14.D);
        this.w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(i14.A);
        this.D = imageView5;
        va5.f0(viewFindViewById, tz4VarU.f(a34.k2));
        va5.f0(viewFindViewById2, tz4VarU.f(a34.o2));
        imageView.setImageDrawable(tz4VarU.f(a34.n2));
        imageView2.setImageDrawable(tz4VarU.f(a34.h2));
        imageView3.setImageDrawable(tz4VarU.f(a34.e2));
        imageView4.setImageDrawable(tz4VarU.f(a34.q2));
        imageView5.setImageDrawable(tz4VarU.f(a34.n2));
        this.E = tz4VarU.f(a34.m2);
        w05.a(imageView, getResources().getString(j24.l));
        this.F = tz4VarU.m(a34.p2, y14.q);
        this.G = tz4VarU.m(a34.f2, 0);
        imageView.setOnClickListener(searchView$f);
        imageView3.setOnClickListener(searchView$f);
        imageView2.setOnClickListener(searchView$f);
        imageView4.setOnClickListener(searchView$f);
        searchView$SearchAutoComplete.setOnClickListener(searchView$f);
        searchView$SearchAutoComplete.addTextChangedListener(this.o0);
        searchView$SearchAutoComplete.setOnEditorActionListener(searchView$h);
        searchView$SearchAutoComplete.setOnItemClickListener(searchView$i);
        searchView$SearchAutoComplete.setOnItemSelectedListener(searchView$j);
        searchView$SearchAutoComplete.setOnKeyListener(this.k0);
        searchView$SearchAutoComplete.setOnFocusChangeListener(new SearchView$d(this));
        setIconifiedByDefault(tz4VarU.a(a34.i2, true));
        int iE = tz4VarU.e(a34.b2, -1);
        if (iE != -1) {
            setMaxWidth(iE);
        }
        this.J = tz4VarU.o(a34.g2);
        this.Q = tz4VarU.o(a34.l2);
        int iJ = tz4VarU.j(a34.d2, -1);
        if (iJ != -1) {
            setImeOptions(iJ);
        }
        int iJ2 = tz4VarU.j(a34.c2, -1);
        if (iJ2 != -1) {
            setInputType(iJ2);
        }
        setFocusable(tz4VarU.a(a34.a2, true));
        tz4VarU.v();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchView$SearchAutoComplete.getDropDownAnchor());
        this.x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new SearchView$e(this));
        }
        g0(this.M);
        c0();
    }

    public static boolean I(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(t04.e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(t04.f);
    }

    private void setQuery(CharSequence charSequence) {
        this.p.setText(charSequence);
        this.p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    public final Intent A(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final Intent B(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    public final void C() {
        this.p.dismissDropDown();
    }

    public void D() {
        SearchView$k.a(this.p);
    }

    public final void E(View view, Rect rect) {
        view.getLocationInWindow(this.B);
        getLocationInWindow(this.C);
        int[] iArr = this.B;
        int i = iArr[1];
        int[] iArr2 = this.C;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    public final CharSequence F(CharSequence charSequence) {
        if (!this.M || this.E == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.p.getTextSize()) * 1.25d);
        this.E.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.E), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public final boolean G() {
        Intent intent;
        SearchableInfo searchableInfo = this.e0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.e0.getVoiceSearchLaunchWebSearch()) {
                intent = this.H;
            } else {
                intent = this.e0.getVoiceSearchLaunchRecognizer() ? this.I : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, DataUtil.SIZE_64K) != null) {
                return true;
            }
        }
        return false;
    }

    public boolean H() {
        return this.N;
    }

    public final boolean J() {
        return (this.P || this.U) && !H();
    }

    public final void K(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e) {
            Log.e("SearchView", "Failed launch activity: " + intent, e);
        }
    }

    public void L(int i, String str, String str2) {
        getContext().startActivity(y("android.intent.action.SEARCH", null, null, str2, i, str));
    }

    public final boolean M(int i, int i2, String str) {
        Cursor cursorC = this.O.c();
        if (cursorC == null || !cursorC.moveToPosition(i)) {
            return false;
        }
        K(z(cursorC, i2, str));
        return true;
    }

    public void N() {
        if (!TextUtils.isEmpty(this.p.getText())) {
            this.p.setText("");
            this.p.requestFocus();
            this.p.setImeVisibility(true);
        } else if (this.M) {
            clearFocus();
            g0(true);
        }
    }

    public boolean O(int i, int i2, String str) {
        M(i, 0, null);
        this.p.setImeVisibility(false);
        C();
        return true;
    }

    public boolean P(int i) {
        Y(i);
        return true;
    }

    public void Q(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public void R() {
        g0(false);
        this.p.requestFocus();
        this.p.setImeVisibility(true);
        View$OnClickListener view$OnClickListener = this.L;
        if (view$OnClickListener != null) {
            view$OnClickListener.onClick(this);
        }
    }

    public void S() {
        Editable text = this.p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.e0 != null) {
            L(0, null, text.toString());
        }
        this.p.setImeVisibility(false);
        C();
    }

    public boolean T(View view, int i, KeyEvent keyEvent) {
        if (this.e0 != null && this.O != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return O(this.p.getListSelection(), 0, null);
            }
            if (i == 21 || i == 22) {
                this.p.setSelection(i == 21 ? 0 : this.p.length());
                this.p.setListSelection(0);
                this.p.clearListSelection();
                this.p.b();
                return true;
            }
            if (i == 19) {
                this.p.getListSelection();
                return false;
            }
        }
        return false;
    }

    public void U(CharSequence charSequence) {
        Editable text = this.p.getText();
        this.W = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        f0(!zIsEmpty);
        h0(zIsEmpty);
        a0();
        e0();
        this.V = charSequence.toString();
    }

    public void V() {
        g0(H());
        X();
        if (this.p.hasFocus()) {
            D();
        }
    }

    public void W() {
        SearchableInfo searchableInfo = this.e0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(B(this.H, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(A(this.I, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    public final void X() {
        post(this.g0);
    }

    public final void Y(int i) {
        Editable text = this.p.getText();
        Cursor cursorC = this.O.c();
        if (cursorC == null) {
            return;
        }
        if (!cursorC.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.O.convertToString(cursorC);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    public void Z(CharSequence charSequence, boolean z) {
        this.p.setText(charSequence);
        if (charSequence != null) {
            SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.p;
            searchView$SearchAutoComplete.setSelection(searchView$SearchAutoComplete.length());
            this.W = charSequence;
        }
        if (!z || TextUtils.isEmpty(charSequence)) {
            return;
        }
        S();
    }

    public final void a0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.p.getText());
        this.v.setVisibility(!zIsEmpty || (this.M && !this.c0) ? 0 : 8);
        Drawable drawable = this.v.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void b0() {
        int[] iArr = this.p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void c0() {
        CharSequence queryHint = getQueryHint();
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = this.p;
        if (queryHint == null) {
            queryHint = "";
        }
        searchView$SearchAutoComplete.setHint(F(queryHint));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.S = true;
        super.clearFocus();
        this.p.clearFocus();
        this.p.setImeVisibility(false);
        this.S = false;
    }

    public final void d0() {
        this.p.setThreshold(this.e0.getSuggestThreshold());
        this.p.setImeOptions(this.e0.getImeOptions());
        int inputType = this.e0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.e0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.p.setInputType(inputType);
        hm0 hm0Var = this.O;
        if (hm0Var != null) {
            hm0Var.a(null);
        }
        if (this.e0.getSuggestAuthority() != null) {
            kr4 kr4Var = new kr4(getContext(), this, this.e0, this.i0);
            this.O = kr4Var;
            this.p.setAdapter(kr4Var);
            ((kr4) this.O).w(this.R ? 2 : 1);
        }
    }

    public final void e0() {
        this.s.setVisibility((J() && (this.u.getVisibility() == 0 || this.w.getVisibility() == 0)) ? 0 : 8);
    }

    public final void f0(boolean z) {
        this.u.setVisibility((this.P && J() && hasFocus() && (z || !this.U)) ? 0 : 8);
    }

    public final void g0(boolean z) {
        this.N = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.p.getText());
        this.t.setVisibility(i2);
        f0(!zIsEmpty);
        this.q.setVisibility(z ? 8 : 0);
        if (this.D.getDrawable() != null && !this.M) {
            i = 0;
        }
        this.D.setVisibility(i);
        a0();
        h0(zIsEmpty);
        e0();
    }

    public int getImeOptions() {
        return this.p.getImeOptions();
    }

    public int getInputType() {
        return this.p.getInputType();
    }

    public int getMaxWidth() {
        return this.T;
    }

    public CharSequence getQuery() {
        return this.p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.e0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.J : getContext().getText(this.e0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.G;
    }

    public int getSuggestionRowLayout() {
        return this.F;
    }

    public hm0 getSuggestionsAdapter() {
        return this.O;
    }

    public final void h0(boolean z) {
        int i = 8;
        if (this.U && !H() && z) {
            this.u.setVisibility(8);
            i = 0;
        }
        this.w.setVisibility(i);
    }

    @Override // defpackage.bd0
    public void onActionViewCollapsed() {
        Z("", false);
        clearFocus();
        g0(true);
        this.p.setImeOptions(this.d0);
        this.c0 = false;
    }

    @Override // defpackage.bd0
    public void onActionViewExpanded() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        int imeOptions = this.p.getImeOptions();
        this.d0 = imeOptions;
        this.p.setImeOptions(imeOptions | 33554432);
        this.p.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.g0);
        post(this.h0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            E(this.p, this.z);
            Rect rect = this.A;
            Rect rect2 = this.z;
            rect.set(rect2.left, 0, rect2.right, i4 - i2);
            SearchView$p searchView$p = this.y;
            if (searchView$p != null) {
                searchView$p.a(this.A, this.z);
                return;
            }
            SearchView$p searchView$p2 = new SearchView$p(this.A, this.z, this.p);
            this.y = searchView$p2;
            setTouchDelegate(searchView$p2);
        }
    }

    @Override // androidx.appcompat.widget.b, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (H()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View$MeasureSpec.getMode(i);
        int size = View$MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.T;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.T;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.T) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View$MeasureSpec.getMode(i2);
        int size2 = View$MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View$MeasureSpec.makeMeasureSpec(size, 1073741824), View$MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SearchView$o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SearchView$o searchView$o = (SearchView$o) parcelable;
        super.onRestoreInstanceState(searchView$o.a());
        g0(searchView$o.c);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SearchView$o searchView$o = new SearchView$o(super.onSaveInstanceState());
        searchView$o.c = H();
        return searchView$o;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        X();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.S || !isFocusable()) {
            return false;
        }
        if (H()) {
            return super.requestFocus(i, rect);
        }
        boolean zRequestFocus = this.p.requestFocus(i, rect);
        if (zRequestFocus) {
            g0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            N();
        } else {
            R();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        g0(z);
        c0();
    }

    public void setImeOptions(int i) {
        this.p.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.p.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.T = i;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View$OnFocusChangeListener view$OnFocusChangeListener) {
        this.K = view$OnFocusChangeListener;
    }

    public void setOnSearchClickListener(View$OnClickListener view$OnClickListener) {
        this.L = view$OnClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.Q = charSequence;
        c0();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.R = z;
        hm0 hm0Var = this.O;
        if (hm0Var instanceof kr4) {
            ((kr4) hm0Var).w(z ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.e0 = searchableInfo;
        if (searchableInfo != null) {
            d0();
            c0();
        }
        boolean zG = G();
        this.U = zG;
        if (zG) {
            this.p.setPrivateImeOptions("nm");
        }
        g0(H());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.P = z;
        g0(H());
    }

    public void setSuggestionsAdapter(hm0 hm0Var) {
        this.O = hm0Var;
        this.p.setAdapter(hm0Var);
    }

    public void x() {
        if (this.x.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.r.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = mc5.b(this);
            int dimensionPixelSize = this.M ? resources.getDimensionPixelSize(t04.c) + resources.getDimensionPixelSize(t04.d) : 0;
            this.p.getDropDownBackground().getPadding(rect);
            int i = rect.left;
            this.p.setDropDownHorizontalOffset(zB ? -i : paddingLeft - (i + dimensionPixelSize));
            this.p.setDropDownWidth((((this.x.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public final Intent y(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.W);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.e0.getSearchActivity());
        return intent;
    }

    public final Intent z(Cursor cursor, int i, String str) {
        int position;
        String strN;
        try {
            String strN2 = kr4.n(cursor, "suggest_intent_action");
            if (strN2 == null) {
                strN2 = this.e0.getSuggestIntentAction();
            }
            if (strN2 == null) {
                strN2 = "android.intent.action.SEARCH";
            }
            String str2 = strN2;
            String strN3 = kr4.n(cursor, "suggest_intent_data");
            if (strN3 == null) {
                strN3 = this.e0.getSuggestIntentData();
            }
            if (strN3 != null && (strN = kr4.n(cursor, "suggest_intent_data_id")) != null) {
                strN3 = strN3 + "/" + Uri.encode(strN);
            }
            return y(str2, strN3 == null ? null : Uri.parse(strN3), kr4.n(cursor, "suggest_intent_extra_data"), kr4.n(cursor, "suggest_intent_query"), i, str);
        } catch (RuntimeException e) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e);
            return null;
        }
    }

    public void setOnCloseListener(SearchView$l searchView$l) {
    }

    public void setOnQueryTextListener(SearchView$m searchView$m) {
    }

    public void setOnSuggestionListener(SearchView$n searchView$n) {
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k04.F);
    }

    public SearchView(Context context) {
        this(context, null);
    }
}
