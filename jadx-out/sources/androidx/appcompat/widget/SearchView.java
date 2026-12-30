package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.customview.view.AbsSavedState;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.constant.GattError;
import com.yscoco.kanha.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements i.c {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final e3 f646h0;
    public final Rect A;
    public final int[] B;
    public final int[] C;
    public final ImageView D;
    public final Drawable E;
    public final int F;
    public final int G;
    public final Intent H;
    public final Intent I;
    public final CharSequence J;
    public View.OnFocusChangeListener K;
    public View.OnClickListener L;
    public boolean M;
    public boolean N;
    public r0.b O;
    public boolean P;
    public CharSequence Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public CharSequence V;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f647a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f648b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public SearchableInfo f649c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Bundle f650d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final u2 f651e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final u2 f652f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final WeakHashMap f653g0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchAutoComplete f654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f655q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f656r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f657s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f658t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f659u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f660v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f661w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f662x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public h3 f663y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f664z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new f3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f665c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f665c = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public final String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f665c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeValue(Boolean.valueOf(this.f665c));
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f666e;
        public SearchView f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f667g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final g3 f668h;

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i3 = configuration.screenWidthDp;
            int i6 = configuration.screenHeightDp;
            if (i3 >= 960 && i6 >= 720 && configuration.orientation == 2) {
                return GattError.GATT_CONN_CANCEL;
            }
            if (i3 >= 600) {
                return Command.CMD_ADV_SETTINGS;
            }
            if (i3 < 640 || i6 < 480) {
                return 160;
            }
            return Command.CMD_ADV_SETTINGS;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                a3.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            e3 e3Var = SearchView.f646h0;
            e3Var.getClass();
            e3.a();
            Method method = e3Var.f768c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f666e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f667g) {
                g3 g3Var = this.f668h;
                removeCallbacks(g3Var);
                post(g3Var);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z4, int i3, Rect rect) {
            super.onFocusChanged(z4, i3, rect);
            SearchView searchView = this.f;
            searchView.w(searchView.N);
            searchView.post(searchView.f651e0);
            if (searchView.f654p.hasFocus()) {
                searchView.l();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i3, KeyEvent keyEvent) {
            if (i3 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i3, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z4) {
            super.onWindowFocusChanged(z4);
            if (z4 && this.f.hasFocus() && getVisibility() == 0) {
                this.f667g = true;
                Context context = getContext();
                e3 e3Var = SearchView.f646h0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z4) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            g3 g3Var = this.f668h;
            if (!z4) {
                this.f667g = false;
                removeCallbacks(g3Var);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f667g = true;
                    return;
                }
                this.f667g = false;
                removeCallbacks(g3Var);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i3) {
            super.setThreshold(i3);
            this.f666e = i3;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i3) {
            super(context, attributeSet, i3);
            this.f668h = new g3(this);
            this.f666e = getThreshold();
        }
    }

    static {
        e3 e3Var = null;
        if (Build.VERSION.SDK_INT < 29) {
            e3 e3Var2 = new e3();
            e3Var2.f766a = null;
            e3Var2.f767b = null;
            e3Var2.f768c = null;
            e3.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                e3Var2.f766a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                e3Var2.f767b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                e3Var2.f768c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            e3Var = e3Var2;
        }
        f646h0 = e3Var;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f654p;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.S = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f654p;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.S = false;
    }

    public int getImeOptions() {
        return this.f654p.getImeOptions();
    }

    public int getInputType() {
        return this.f654p.getInputType();
    }

    public int getMaxWidth() {
        return this.T;
    }

    public CharSequence getQuery() {
        return this.f654p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f649c0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.J : getContext().getText(this.f649c0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.G;
    }

    public int getSuggestionRowLayout() {
        return this.F;
    }

    public r0.b getSuggestionsAdapter() {
        return this.O;
    }

    public final Intent j(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.V);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f650d0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f649c0.getSearchActivity());
        return intent;
    }

    public final Intent k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f650d0;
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

    public final void l() {
        int i3 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f654p;
        if (i3 >= 29) {
            a3.a(searchAutoComplete);
            return;
        }
        e3 e3Var = f646h0;
        e3Var.getClass();
        e3.a();
        Method method = e3Var.f766a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        e3Var.getClass();
        e3.a();
        Method method2 = e3Var.f767b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void m() {
        SearchAutoComplete searchAutoComplete = this.f654p;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.M) {
            clearFocus();
            w(true);
        }
    }

    public final void n(int i3) {
        int position;
        String strH;
        Cursor cursor = this.O.f9963c;
        if (cursor != null && cursor.moveToPosition(i3)) {
            Intent intentJ = null;
            try {
                int i6 = j3.f837x;
                String strH2 = j3.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f649c0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = j3.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f649c0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = j3.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentJ = j(strH2, strH3 == null ? null : Uri.parse(strH3), j3.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), j3.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e7) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e7);
            }
            if (intentJ != null) {
                try {
                    getContext().startActivity(intentJ);
                } catch (RuntimeException e8) {
                    Log.e("SearchView", "Failed launch activity: " + intentJ, e8);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f654p;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void o(int i3) {
        Editable text = this.f654p.getText();
        Cursor cursor = this.O.f9963c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i3)) {
            setQuery(text);
            return;
        }
        String strC = this.O.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    @Override // i.c
    public final void onActionViewCollapsed() {
        SearchAutoComplete searchAutoComplete = this.f654p;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.V = "";
        clearFocus();
        w(true);
        searchAutoComplete.setImeOptions(this.f648b0);
        this.f647a0 = false;
    }

    @Override // i.c
    public final void onActionViewExpanded() {
        if (this.f647a0) {
            return;
        }
        this.f647a0 = true;
        SearchAutoComplete searchAutoComplete = this.f654p;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f648b0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f651e0);
        post(this.f652f0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        if (z4) {
            SearchAutoComplete searchAutoComplete = this.f654p;
            int[] iArr = this.B;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.C;
            getLocationInWindow(iArr2);
            int i9 = iArr[1] - iArr2[1];
            int i10 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i10;
            int height = searchAutoComplete.getHeight() + i9;
            Rect rect = this.f664z;
            rect.set(i10, i9, width, height);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = i8 - i6;
            Rect rect2 = this.A;
            rect2.set(i11, 0, i12, i13);
            h3 h3Var = this.f663y;
            if (h3Var == null) {
                h3 h3Var2 = new h3(rect2, rect, searchAutoComplete);
                this.f663y = h3Var2;
                setTouchDelegate(h3Var2);
            } else {
                h3Var.f810b.set(rect2);
                Rect rect3 = h3Var.f812d;
                rect3.set(rect2);
                int i14 = -h3Var.f813e;
                rect3.inset(i14, i14);
                h3Var.f811c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i3, int i6) {
        int i7;
        if (this.N) {
            super.onMeasure(i3, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            int i8 = this.T;
            size = i8 > 0 ? Math.min(i8, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.T;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i7 = this.T) > 0) {
            size = Math.min(i7, size);
        }
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        w(savedState.f665c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f665c = this.N;
        return savedState;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        post(this.f651e0);
    }

    public final void p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void q() {
        SearchAutoComplete searchAutoComplete = this.f654p;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f649c0 != null) {
            getContext().startActivity(j("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void r() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f654p.getText());
        int i3 = (!zIsEmpty || (this.M && !this.f647a0)) ? 0 : 8;
        ImageView imageView = this.f660v;
        imageView.setVisibility(i3);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i3, Rect rect) {
        if (this.S || !isFocusable()) {
            return false;
        }
        if (this.N) {
            return super.requestFocus(i3, rect);
        }
        boolean zRequestFocus = this.f654p.requestFocus(i3, rect);
        if (zRequestFocus) {
            w(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        int[] iArr = this.f654p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f656r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f657s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f650d0 = bundle;
    }

    public void setIconified(boolean z4) {
        if (z4) {
            m();
            return;
        }
        w(false);
        SearchAutoComplete searchAutoComplete = this.f654p;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.L;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z4) {
        if (this.M == z4) {
            return;
        }
        this.M = z4;
        w(z4);
        t();
    }

    public void setImeOptions(int i3) {
        this.f654p.setImeOptions(i3);
    }

    public void setInputType(int i3) {
        this.f654p.setInputType(i3);
    }

    public void setMaxWidth(int i3) {
        this.T = i3;
        requestLayout();
    }

    public void setOnCloseListener(b3 b3Var) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.K = onFocusChangeListener;
    }

    public void setOnQueryTextListener(c3 c3Var) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.L = onClickListener;
    }

    public void setOnSuggestionListener(d3 d3Var) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.Q = charSequence;
        t();
    }

    public void setQueryRefinementEnabled(boolean z4) {
        this.R = z4;
        r0.b bVar = this.O;
        if (bVar instanceof j3) {
            ((j3) bVar).f845p = z4 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z4;
        this.f649c0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f654p;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f649c0.getImeOptions());
            int inputType = this.f649c0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f649c0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            r0.b bVar = this.O;
            if (bVar != null) {
                bVar.b(null);
            }
            if (this.f649c0.getSuggestAuthority() != null) {
                j3 j3Var = new j3(getContext(), this, this.f649c0, this.f653g0);
                this.O = j3Var;
                searchAutoComplete.setAdapter(j3Var);
                ((j3) this.O).f845p = this.R ? 2 : 1;
            }
            t();
        }
        SearchableInfo searchableInfo2 = this.f649c0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f649c0.getVoiceSearchLaunchWebSearch()) {
                intent = this.H;
            } else if (this.f649c0.getVoiceSearchLaunchRecognizer()) {
                intent = this.I;
            }
            z4 = (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        this.U = z4;
        if (z4) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        w(this.N);
    }

    public void setSubmitButtonEnabled(boolean z4) {
        this.P = z4;
        w(this.N);
    }

    public void setSuggestionsAdapter(r0.b bVar) {
        this.O = bVar;
        this.f654p.setAdapter(bVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z4 = this.M;
        SearchAutoComplete searchAutoComplete = this.f654p;
        CharSequence charSequence2 = charSequence;
        if (z4) {
            Drawable drawable = this.E;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final void u() {
        this.f657s.setVisibility(((this.P || this.U) && !this.N && (this.f659u.getVisibility() == 0 || this.f661w.getVisibility() == 0)) ? 0 : 8);
    }

    public final void v(boolean z4) {
        boolean z6 = this.P;
        this.f659u.setVisibility((!z6 || !(z6 || this.U) || this.N || !hasFocus() || (!z4 && this.U)) ? 8 : 0);
    }

    public final void w(boolean z4) {
        this.N = z4;
        int i3 = 8;
        int i6 = z4 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f654p.getText());
        this.f658t.setVisibility(i6);
        v(!zIsEmpty);
        this.f655q.setVisibility(z4 ? 8 : 0);
        ImageView imageView = this.D;
        imageView.setVisibility((imageView.getDrawable() == null || this.M) ? 8 : 0);
        r();
        if (this.U && !this.N && zIsEmpty) {
            this.f659u.setVisibility(8);
            i3 = 0;
        }
        this.f661w.setVisibility(i3);
        u();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f664z = new Rect();
        this.A = new Rect();
        this.B = new int[2];
        this.C = new int[2];
        this.f651e0 = new u2(this, 0);
        this.f652f0 = new u2(this, 1);
        this.f653g0 = new WeakHashMap();
        x2 x2Var = new x2(this);
        y2 y2Var = new y2(this);
        z2 z2Var = new z2(this);
        o0 o0Var = new o0(1, this);
        z1 z1Var = new z1(1, this);
        t2 t2Var = new t2(this, 0);
        int[] iArr = e.a.f8367w;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        n0.a1.o(this, context, iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        layoutInflaterFrom.inflate(typedArray.getResourceId(17, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f654p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f655q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f656r = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f657s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f658t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f659u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f660v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f661w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.D = imageView5;
        n0.i0.q(viewFindViewById, u0VarJ.y(18));
        n0.i0.q(viewFindViewById2, u0VarJ.y(23));
        imageView.setImageDrawable(u0VarJ.y(21));
        imageView2.setImageDrawable(u0VarJ.y(13));
        imageView3.setImageDrawable(u0VarJ.y(10));
        imageView4.setImageDrawable(u0VarJ.y(26));
        imageView5.setImageDrawable(u0VarJ.y(21));
        this.E = u0VarJ.y(20);
        no.nordicsemi.android.support.v18.scanner.b.m0(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.F = typedArray.getResourceId(24, R.layout.abc_search_dropdown_item_icons_2line);
        this.G = typedArray.getResourceId(11, 0);
        imageView.setOnClickListener(x2Var);
        imageView3.setOnClickListener(x2Var);
        imageView2.setOnClickListener(x2Var);
        imageView4.setOnClickListener(x2Var);
        searchAutoComplete.setOnClickListener(x2Var);
        searchAutoComplete.addTextChangedListener(t2Var);
        searchAutoComplete.setOnEditorActionListener(z2Var);
        searchAutoComplete.setOnItemClickListener(o0Var);
        searchAutoComplete.setOnItemSelectedListener(z1Var);
        searchAutoComplete.setOnKeyListener(y2Var);
        searchAutoComplete.setOnFocusChangeListener(new v2(this));
        setIconifiedByDefault(typedArray.getBoolean(16, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.J = typedArray.getText(12);
        this.Q = typedArray.getText(19);
        int i6 = typedArray.getInt(6, -1);
        if (i6 != -1) {
            setImeOptions(i6);
        }
        int i7 = typedArray.getInt(5, -1);
        if (i7 != -1) {
            setInputType(i7);
        }
        setFocusable(typedArray.getBoolean(1, true));
        u0VarJ.L();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f662x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new w2(0, this));
        }
        w(this.M);
        t();
    }
}
