package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.yscoco.kanha.R;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final f f2933r = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f2934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f2935e;
    public y f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f2937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2941l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashSet f2942n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashSet f2943o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c0 f2944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f2945q;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f2950e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2951g;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f2946a);
            parcel.writeFloat(this.f2948c);
            parcel.writeInt(this.f2949d ? 1 : 0);
            parcel.writeString(this.f2950e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.f2951g);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UserActionTaken {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final UserActionTaken f2952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final UserActionTaken f2953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final UserActionTaken f2954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final UserActionTaken f2955d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final UserActionTaken f2956e;
        public static final UserActionTaken f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ UserActionTaken[] f2957g;

        static {
            UserActionTaken userActionTaken = new UserActionTaken("SET_ANIMATION", 0);
            f2952a = userActionTaken;
            UserActionTaken userActionTaken2 = new UserActionTaken("SET_PROGRESS", 1);
            f2953b = userActionTaken2;
            UserActionTaken userActionTaken3 = new UserActionTaken("SET_REPEAT_MODE", 2);
            f2954c = userActionTaken3;
            UserActionTaken userActionTaken4 = new UserActionTaken("SET_REPEAT_COUNT", 3);
            f2955d = userActionTaken4;
            UserActionTaken userActionTaken5 = new UserActionTaken("SET_IMAGE_ASSETS", 4);
            f2956e = userActionTaken5;
            UserActionTaken userActionTaken6 = new UserActionTaken("PLAY_OPTION", 5);
            f = userActionTaken6;
            f2957g = new UserActionTaken[]{userActionTaken, userActionTaken2, userActionTaken3, userActionTaken4, userActionTaken5, userActionTaken6};
        }

        public static UserActionTaken valueOf(String str) {
            return (UserActionTaken) Enum.valueOf(UserActionTaken.class, str);
        }

        public static UserActionTaken[] values() {
            return (UserActionTaken[]) f2957g.clone();
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f2934d = new y() { // from class: com.airbnb.lottie.d
            @Override // com.airbnb.lottie.y
            public final void onResult(Object obj) {
                this.f2975a.setComposition((j) obj);
            }
        };
        this.f2935e = new h(this);
        this.f2936g = 0;
        this.f2937h = new w();
        this.f2940k = false;
        this.f2941l = false;
        this.m = true;
        this.f2942n = new HashSet();
        this.f2943o = new HashSet();
        d(null, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(c0 c0Var) {
        this.f2942n.add(UserActionTaken.f2952a);
        this.f2945q = null;
        this.f2937h.d();
        b();
        c0Var.b(this.f2934d);
        c0Var.a(this.f2935e);
        this.f2944p = c0Var;
    }

    public final void b() {
        c0 c0Var = this.f2944p;
        if (c0Var != null) {
            y yVar = this.f2934d;
            synchronized (c0Var) {
                c0Var.f2971a.remove(yVar);
            }
            c0 c0Var2 = this.f2944p;
            h hVar = this.f2935e;
            synchronized (c0Var2) {
                c0Var2.f2972b.remove(hVar);
            }
        }
    }

    public final void d(AttributeSet attributeSet, int i3) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e0.f2981a, i3, 0);
        this.m = typedArrayObtainStyledAttributes.getBoolean(1, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(12);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(7);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(17);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(12, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(7);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(17)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(6, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.f2941l = true;
        }
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(10, false);
        w wVar = this.f2937h;
        if (z4) {
            wVar.f3087b.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(15, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(14, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(16, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(2, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(4));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(9));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(11);
        float f = typedArrayObtainStyledAttributes.getFloat(11, 0.0f);
        if (zHasValue4) {
            this.f2942n.add(UserActionTaken.f2953b);
        }
        wVar.s(f);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        if (wVar.m != z6) {
            wVar.m = z6;
            if (wVar.f3086a != null) {
                wVar.c();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            wVar.a(new w1.e("**"), z.F, new a0.u(new f0(c0.e.c(getContext(), typedArrayObtainStyledAttributes.getResourceId(3, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            int i6 = typedArrayObtainStyledAttributes.getInt(13, 0);
            if (i6 >= RenderMode.values().length) {
                i6 = 0;
            }
            setRenderMode(RenderMode.values()[i6]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(8, false));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(18, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        com.blankj.utilcode.util.r rVar = d2.g.f8337a;
        wVar.f3088c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public boolean getClipToCompositionBounds() {
        return this.f2937h.f3098o;
    }

    public j getComposition() {
        return this.f2945q;
    }

    public long getDuration() {
        j jVar = this.f2945q;
        if (jVar != null) {
            return (long) jVar.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f2937h.f3087b.f8329h;
    }

    public String getImageAssetsFolder() {
        return this.f2937h.f3093i;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f2937h.f3097n;
    }

    public float getMaxFrame() {
        return this.f2937h.f3087b.e();
    }

    public float getMinFrame() {
        return this.f2937h.f3087b.f();
    }

    public d0 getPerformanceTracker() {
        j jVar = this.f2937h.f3086a;
        if (jVar != null) {
            return jVar.f2985a;
        }
        return null;
    }

    public float getProgress() {
        return this.f2937h.f3087b.d();
    }

    public RenderMode getRenderMode() {
        return this.f2937h.f3105v ? RenderMode.f2964c : RenderMode.f2963b;
    }

    public int getRepeatCount() {
        return this.f2937h.f3087b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f2937h.f3087b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f2937h.f3087b.f8326d;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof w) {
            boolean z4 = ((w) drawable).f3105v;
            RenderMode renderMode = RenderMode.f2964c;
            if ((z4 ? renderMode : RenderMode.f2963b) == renderMode) {
                this.f2937h.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        w wVar = this.f2937h;
        if (drawable2 == wVar) {
            super.invalidateDrawable(wVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f2941l) {
            return;
        }
        this.f2937h.j();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i3;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2938i = savedState.f2946a;
        HashSet hashSet = this.f2942n;
        UserActionTaken userActionTaken = UserActionTaken.f2952a;
        if (!hashSet.contains(userActionTaken) && !TextUtils.isEmpty(this.f2938i)) {
            setAnimation(this.f2938i);
        }
        this.f2939j = savedState.f2947b;
        if (!hashSet.contains(userActionTaken) && (i3 = this.f2939j) != 0) {
            setAnimation(i3);
        }
        boolean zContains = hashSet.contains(UserActionTaken.f2953b);
        w wVar = this.f2937h;
        if (!zContains) {
            wVar.s(savedState.f2948c);
        }
        UserActionTaken userActionTaken2 = UserActionTaken.f;
        if (!hashSet.contains(userActionTaken2) && savedState.f2949d) {
            hashSet.add(userActionTaken2);
            wVar.j();
        }
        if (!hashSet.contains(UserActionTaken.f2956e)) {
            setImageAssetsFolder(savedState.f2950e);
        }
        if (!hashSet.contains(UserActionTaken.f2954c)) {
            setRepeatMode(savedState.f);
        }
        if (hashSet.contains(UserActionTaken.f2955d)) {
            return;
        }
        setRepeatCount(savedState.f2951g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z4;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2946a = this.f2938i;
        savedState.f2947b = this.f2939j;
        w wVar = this.f2937h;
        d2.d dVar = wVar.f3087b;
        d2.d dVar2 = wVar.f3087b;
        savedState.f2948c = dVar.d();
        if (wVar.isVisible()) {
            z4 = dVar2.m;
        } else {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = wVar.f;
            z4 = lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.f2959b || lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.f2960c;
        }
        savedState.f2949d = z4;
        savedState.f2950e = wVar.f3093i;
        savedState.f = dVar2.getRepeatMode();
        savedState.f2951g = dVar2.getRepeatCount();
        return savedState;
    }

    public void setAnimation(final int i3) {
        c0 c0VarA;
        this.f2939j = i3;
        final String str = null;
        this.f2938i = null;
        if (isInEditMode()) {
            c0VarA = new c0(new Callable() { // from class: com.airbnb.lottie.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    LottieAnimationView lottieAnimationView = this.f2982a;
                    boolean z4 = lottieAnimationView.m;
                    int i6 = i3;
                    if (!z4) {
                        return o.e(lottieAnimationView.getContext(), i6, null);
                    }
                    Context context = lottieAnimationView.getContext();
                    return o.e(context, i6, o.i(context, i6));
                }
            }, true);
        } else if (this.m) {
            Context context = getContext();
            final String strI = o.i(context, i3);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            c0VarA = o.a(strI, new Callable() { // from class: com.airbnb.lottie.n
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return o.e(context2, i3, strI);
                }
            });
        } else {
            Context context2 = getContext();
            HashMap map = o.f3043a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            c0VarA = o.a(null, new Callable() { // from class: com.airbnb.lottie.n
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context3 = (Context) weakReference2.get();
                    if (context3 == null) {
                        context3 = applicationContext2;
                    }
                    return o.e(context3, i3, str);
                }
            });
        }
        setCompositionTask(c0VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(o.a(null, new l(0, new ByteArrayInputStream(str.getBytes()))));
    }

    public void setAnimationFromUrl(String str) {
        c0 c0VarA;
        int i3 = 0;
        if (this.m) {
            Context context = getContext();
            HashMap map = o.f3043a;
            String strH = a3.n.h("url_", str);
            c0VarA = o.a(strH, new k(context, str, strH, i3));
        } else {
            c0VarA = o.a(null, new k(getContext(), str, null, i3));
        }
        setCompositionTask(c0VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z4) {
        this.f2937h.f3103t = z4;
    }

    public void setCacheComposition(boolean z4) {
        this.m = z4;
    }

    public void setClipToCompositionBounds(boolean z4) {
        w wVar = this.f2937h;
        if (z4 != wVar.f3098o) {
            wVar.f3098o = z4;
            z1.c cVar = wVar.f3099p;
            if (cVar != null) {
                cVar.H = z4;
            }
            wVar.invalidateSelf();
        }
    }

    public void setComposition(j jVar) {
        w wVar = this.f2937h;
        wVar.setCallback(this);
        this.f2945q = jVar;
        boolean z4 = true;
        this.f2940k = true;
        ArrayList arrayList = wVar.f3091g;
        d2.d dVar = wVar.f3087b;
        if (wVar.f3086a == jVar) {
            z4 = false;
        } else {
            wVar.I = true;
            wVar.d();
            wVar.f3086a = jVar;
            wVar.c();
            boolean z6 = dVar.f8333l == null;
            dVar.f8333l = jVar;
            if (z6) {
                dVar.j(Math.max(dVar.f8331j, jVar.f2994k), Math.min(dVar.f8332k, jVar.f2995l));
            } else {
                dVar.j((int) jVar.f2994k, (int) jVar.f2995l);
            }
            float f = dVar.f8329h;
            dVar.f8329h = 0.0f;
            dVar.f8328g = 0.0f;
            dVar.i((int) f);
            dVar.c();
            wVar.s(dVar.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                v vVar = (v) it.next();
                if (vVar != null) {
                    vVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            jVar.f2985a.f2976a = wVar.f3101r;
            wVar.e();
            Drawable.Callback callback = wVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(wVar);
            }
        }
        this.f2940k = false;
        if (getDrawable() != wVar || z4) {
            if (!z4) {
                boolean z7 = dVar != null ? dVar.m : false;
                setImageDrawable(null);
                setImageDrawable(wVar);
                if (z7) {
                    wVar.l();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f2943o.iterator();
            if (it2.hasNext()) {
                throw a3.n.d(it2);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        w wVar = this.f2937h;
        wVar.f3096l = str;
        b2.i iVarH = wVar.h();
        if (iVarH != null) {
            iVarH.f = str;
        }
    }

    public void setFailureListener(y yVar) {
        this.f = yVar;
    }

    public void setFallbackResource(int i3) {
        this.f2936g = i3;
    }

    public void setFontAssetDelegate(a aVar) {
        b2.i iVar = this.f2937h.f3094j;
    }

    public void setFontMap(Map<String, Typeface> map) {
        w wVar = this.f2937h;
        if (map == wVar.f3095k) {
            return;
        }
        wVar.f3095k = map;
        wVar.invalidateSelf();
    }

    public void setFrame(int i3) {
        this.f2937h.m(i3);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z4) {
        this.f2937h.f3089d = z4;
    }

    public void setImageAssetDelegate(b bVar) {
        v1.a aVar = this.f2937h.f3092h;
    }

    public void setImageAssetsFolder(String str) {
        this.f2937h.f3093i = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        b();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        b();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i3) {
        b();
        super.setImageResource(i3);
    }

    public void setMaintainOriginalImageBounds(boolean z4) {
        this.f2937h.f3097n = z4;
    }

    public void setMaxFrame(int i3) {
        this.f2937h.n(i3);
    }

    public void setMaxProgress(float f) {
        w wVar = this.f2937h;
        j jVar = wVar.f3086a;
        if (jVar == null) {
            wVar.f3091g.add(new r(wVar, f, 0));
            return;
        }
        d2.d dVar = wVar.f3087b;
        dVar.j(dVar.f8331j, d2.f.d(jVar.f2994k, jVar.f2995l, f));
    }

    public void setMinAndMaxFrame(String str) {
        this.f2937h.p(str);
    }

    public void setMinFrame(int i3) {
        this.f2937h.q(i3);
    }

    public void setMinProgress(float f) {
        w wVar = this.f2937h;
        j jVar = wVar.f3086a;
        if (jVar == null) {
            wVar.f3091g.add(new r(wVar, f, 1));
        } else {
            wVar.q((int) d2.f.d(jVar.f2994k, jVar.f2995l, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z4) {
        w wVar = this.f2937h;
        if (wVar.f3102s == z4) {
            return;
        }
        wVar.f3102s = z4;
        z1.c cVar = wVar.f3099p;
        if (cVar != null) {
            cVar.r(z4);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z4) {
        w wVar = this.f2937h;
        wVar.f3101r = z4;
        j jVar = wVar.f3086a;
        if (jVar != null) {
            jVar.f2985a.f2976a = z4;
        }
    }

    public void setProgress(float f) {
        this.f2942n.add(UserActionTaken.f2953b);
        this.f2937h.s(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        w wVar = this.f2937h;
        wVar.f3104u = renderMode;
        wVar.e();
    }

    public void setRepeatCount(int i3) {
        this.f2942n.add(UserActionTaken.f2955d);
        this.f2937h.f3087b.setRepeatCount(i3);
    }

    public void setRepeatMode(int i3) {
        this.f2942n.add(UserActionTaken.f2954c);
        this.f2937h.f3087b.setRepeatMode(i3);
    }

    public void setSafeMode(boolean z4) {
        this.f2937h.f3090e = z4;
    }

    public void setSpeed(float f) {
        this.f2937h.f3087b.f8326d = f;
    }

    public void setTextDelegate(g0 g0Var) {
        this.f2937h.getClass();
    }

    public void setUseCompositionFrameRate(boolean z4) {
        this.f2937h.f3087b.f8334n = z4;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019  */
    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        w wVar;
        d2.d dVar;
        w wVar2;
        boolean z4 = this.f2940k;
        if (!z4 && drawable == (wVar2 = this.f2937h)) {
            d2.d dVar2 = wVar2.f3087b;
            if (dVar2 == null ? false : dVar2.m) {
                this.f2941l = false;
                wVar2.i();
            } else if (!z4) {
                wVar = (w) drawable;
                dVar = wVar.f3087b;
                if (dVar != null ? dVar.m : false) {
                    wVar.i();
                }
            }
        } else if (!z4 && (drawable instanceof w)) {
            wVar = (w) drawable;
            dVar = wVar.f3087b;
            if (dVar != null ? dVar.m : false) {
                wVar.i();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f2937h.o(str);
    }

    public void setMinFrame(String str) {
        this.f2937h.r(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2934d = new y() { // from class: com.airbnb.lottie.d
            @Override // com.airbnb.lottie.y
            public final void onResult(Object obj) {
                this.f2975a.setComposition((j) obj);
            }
        };
        this.f2935e = new h(this);
        this.f2936g = 0;
        this.f2937h = new w();
        this.f2940k = false;
        this.f2941l = false;
        this.m = true;
        this.f2942n = new HashSet();
        this.f2943o = new HashSet();
        d(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public void setAnimation(final String str) {
        c0 c0VarA;
        this.f2938i = str;
        this.f2939j = 0;
        int i3 = 1;
        if (isInEditMode()) {
            c0VarA = new c0(new Callable() { // from class: com.airbnb.lottie.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    LottieAnimationView lottieAnimationView = this.f2979a;
                    boolean z4 = lottieAnimationView.m;
                    String str2 = str;
                    if (!z4) {
                        return o.b(lottieAnimationView.getContext(), str2, null);
                    }
                    Context context = lottieAnimationView.getContext();
                    HashMap map = o.f3043a;
                    return o.b(context, str2, "asset_" + str2);
                }
            }, true);
        } else if (this.m) {
            Context context = getContext();
            HashMap map = o.f3043a;
            String strH = a3.n.h("asset_", str);
            c0VarA = o.a(strH, new k(context.getApplicationContext(), str, strH, i3));
        } else {
            Context context2 = getContext();
            HashMap map2 = o.f3043a;
            c0VarA = o.a(null, new k(context2.getApplicationContext(), str, null, i3));
        }
        setCompositionTask(c0VarA);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f2934d = new y() { // from class: com.airbnb.lottie.d
            @Override // com.airbnb.lottie.y
            public final void onResult(Object obj) {
                this.f2975a.setComposition((j) obj);
            }
        };
        this.f2935e = new h(this);
        this.f2936g = 0;
        this.f2937h = new w();
        this.f2940k = false;
        this.f2941l = false;
        this.m = true;
        this.f2942n = new HashSet();
        this.f2943o = new HashSet();
        d(attributeSet, i3);
    }
}
