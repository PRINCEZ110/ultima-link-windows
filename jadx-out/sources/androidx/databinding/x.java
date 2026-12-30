package androidx.databinding;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.a0;
import com.yscoco.kanha.R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends a implements p1.a {
    private static final int BINDING_NUMBER_START = 8;
    public static final String BINDING_TAG_PREFIX = "binding_";
    private static final e CREATE_LIST_LISTENER;
    private static final e CREATE_MAP_LISTENER;
    private static final int HALTED = 2;
    private static final int REBIND = 1;
    private static final int REBOUND = 3;
    protected final g mBindingComponent;
    private Choreographer mChoreographer;
    private x mContainingBinding;
    private final Choreographer.FrameCallback mFrameCallback;
    private boolean mInLiveDataRegisterObserver;
    protected boolean mInStateFlowRegisterObserver;
    private boolean mIsExecutingPendingBindings;
    private androidx.lifecycle.r mLifecycleOwner;
    private y[] mLocalFieldObservers;
    private ViewDataBinding$OnStartListener mOnStartListener;
    private boolean mPendingRebind;
    private d mRebindCallbacks;
    private boolean mRebindHalted;
    private final Runnable mRebindRunnable;
    private final View mRoot;
    private Handler mUIThreadHandler;
    static int SDK_INT = Build.VERSION.SDK_INT;
    private static final boolean USE_CHOREOGRAPHER = true;
    private static final e CREATE_PROPERTY_LISTENER = new z2.e(4);
    private static final e CREATE_LIVE_DATA_LISTENER = new y4.f(6);
    private static final c REBIND_NOTIFIER = new q(1);
    private static final ReferenceQueue<x> sReferenceQueue = new ReferenceQueue<>();
    private static final View.OnAttachStateChangeListener ROOT_REATTACHED_LISTENER = new s(0);

    static {
        int i3 = 5;
        CREATE_LIST_LISTENER = new y4.f(i3);
        CREATE_MAP_LISTENER = new z2.e(i3);
    }

    public x(Object obj, View view, int i3) {
        if (obj != null) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        this.mRebindRunnable = new a3.l(8, this);
        this.mPendingRebind = false;
        this.mRebindHalted = false;
        this.mLocalFieldObservers = new y[i3];
        this.mRoot = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (USE_CHOREOGRAPHER) {
            this.mChoreographer = Choreographer.getInstance();
            this.mFrameCallback = new t(0, this);
        } else {
            this.mFrameCallback = null;
            this.mUIThreadHandler = new Handler(Looper.myLooper());
        }
    }

    public static void access$300() {
        while (true) {
            Reference<? extends x> referencePoll = sReferenceQueue.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll instanceof y) {
                ((y) referencePoll).a();
            }
        }
    }

    public static x bind(Object obj, View view, int i3) {
        if (obj == null) {
            return h.f1538a.getDataBinder((g) null, view, i3);
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089 A[ADDED_TO_REGION] */
    public static void c(View view, Object[] objArr, SparseIntArray sparseIntArray, boolean z4) {
        int id;
        int i3;
        int i6;
        int length;
        if (getBinding(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        if (z4 && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf <= 0 || (length = str.length()) == (i6 = iLastIndexOf + 1)) {
                id = view.getId();
                if (id > 0) {
                    objArr[i3] = view;
                }
            } else {
                int i7 = i6;
                while (true) {
                    if (i7 >= length) {
                        int length2 = str.length();
                        int iCharAt = 0;
                        while (i6 < length2) {
                            iCharAt = (iCharAt * 10) + (str.charAt(i6) - '0');
                            i6++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                    } else if (Character.isDigit(str.charAt(i7))) {
                        i7++;
                    } else {
                        id = view.getId();
                        if (id > 0) {
                            objArr[i3] = view;
                        }
                    }
                }
            }
        } else if (str == null || !str.startsWith(BINDING_TAG_PREFIX)) {
            id = view.getId();
            if (id > 0 && sparseIntArray != null && (i3 = sparseIntArray.get(id, -1)) >= 0 && objArr[i3] == null) {
                objArr[i3] = view;
            }
        } else {
            int length3 = str.length();
            int iCharAt2 = 0;
            for (int i8 = BINDING_NUMBER_START; i8 < length3; i8++) {
                iCharAt2 = (iCharAt2 * 10) + (str.charAt(i8) - '0');
            }
            if (objArr[iCharAt2] == null) {
                objArr[iCharAt2] = view;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                c(viewGroup.getChildAt(i9), objArr, sparseIntArray, false);
            }
        }
    }

    public static void executeBindingsOn(x xVar) {
        xVar.a();
    }

    public static x getBinding(View view) {
        if (view != null) {
            return (x) view.getTag(R.id.dataBinding);
        }
        return null;
    }

    public static int getBuildSdkInt() {
        return SDK_INT;
    }

    public static int getColorFromResource(View view, int i3) {
        return view.getContext().getColor(i3);
    }

    public static ColorStateList getColorStateListFromResource(View view, int i3) {
        return view.getContext().getColorStateList(i3);
    }

    public static Drawable getDrawableFromResource(View view, int i3) {
        return view.getContext().getDrawable(i3);
    }

    public static <K, T> T getFrom(Map<K, T> map, K k2) {
        if (map == null) {
            return null;
        }
        return map.get(k2);
    }

    public static <T> T getFromArray(T[] tArr, int i3) {
        if (tArr == null || i3 < 0 || i3 >= tArr.length) {
            return null;
        }
        return tArr[i3];
    }

    public static <T> T getFromList(p.e eVar, int i3) {
        if (eVar == null || i3 < 0) {
            return null;
        }
        return (T) eVar.c(i3, null);
    }

    public static <T extends x> T inflateInternal(LayoutInflater layoutInflater, int i3, ViewGroup viewGroup, boolean z4, Object obj) {
        if (obj != null) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        DataBinderMapperImpl dataBinderMapperImpl = h.f1538a;
        boolean z6 = viewGroup != null && z4;
        int childCount = z6 ? viewGroup.getChildCount() : 0;
        View viewInflate = layoutInflater.inflate(i3, viewGroup, z4);
        if (!z6) {
            return (T) dataBinderMapperImpl.getDataBinder((g) null, viewInflate, i3);
        }
        int childCount2 = viewGroup.getChildCount();
        int i6 = childCount2 - childCount;
        if (i6 == 1) {
            return (T) dataBinderMapperImpl.getDataBinder((g) null, viewGroup.getChildAt(childCount2 - 1), i3);
        }
        View[] viewArr = new View[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            viewArr[i7] = viewGroup.getChildAt(i7 + childCount);
        }
        return (T) dataBinderMapperImpl.getDataBinder((g) null, viewArr, i3);
    }

    public static Object[] mapBindings(g gVar, View view, int i3, u uVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i3];
        c(view, objArr, sparseIntArray, true);
        return objArr;
    }

    public static boolean parse(String str, boolean z4) {
        return str == null ? z4 : Boolean.parseBoolean(str);
    }

    public static int safeUnbox(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static void setBindingInverseListener(x xVar, i iVar, v vVar) {
        if (iVar != vVar && iVar != null) {
            throw new ClassCastException();
        }
    }

    public static <T> void setTo(T[] tArr, int i3, T t6) {
        if (tArr == null || i3 < 0 || i3 >= tArr.length) {
            return;
        }
        tArr[i3] = t6;
    }

    public final void a() {
        if (this.mIsExecutingPendingBindings) {
            requestRebind();
            return;
        }
        if (hasPendingBindings()) {
            this.mIsExecutingPendingBindings = true;
            this.mRebindHalted = false;
            d dVar = this.mRebindCallbacks;
            if (dVar != null) {
                dVar.c(this, 1);
                if (this.mRebindHalted) {
                    this.mRebindCallbacks.c(this, 2);
                }
            }
            if (!this.mRebindHalted) {
                executeBindings();
                d dVar2 = this.mRebindCallbacks;
                if (dVar2 != null) {
                    dVar2.c(this, 3);
                }
            }
            this.mIsExecutingPendingBindings = false;
        }
    }

    public void addOnRebindCallback(p pVar) {
        if (this.mRebindCallbacks == null) {
            this.mRebindCallbacks = new d(REBIND_NOTIFIER);
        }
        this.mRebindCallbacks.a(pVar);
    }

    public void ensureBindingComponentIsNotNull(Class<?> cls) {
        throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + cls.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
    }

    public abstract void executeBindings();

    public void executePendingBindings() {
        x xVar = this.mContainingBinding;
        if (xVar == null) {
            a();
        } else {
            xVar.executePendingBindings();
        }
    }

    public void forceExecuteBindings() {
        executeBindings();
    }

    public androidx.lifecycle.r getLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public Object getObservedField(int i3) {
        y yVar = this.mLocalFieldObservers[i3];
        if (yVar == null) {
            return null;
        }
        return yVar.f1548c;
    }

    @Override // p1.a
    public View getRoot() {
        return this.mRoot;
    }

    public void handleFieldChange(int i3, Object obj, int i6) {
        if (this.mInLiveDataRegisterObserver || this.mInStateFlowRegisterObserver || !onFieldChange(i3, obj, i6)) {
            return;
        }
        requestRebind();
    }

    public abstract boolean hasPendingBindings();

    public abstract void invalidateAll();

    public abstract boolean onFieldChange(int i3, Object obj, int i6);

    public void registerTo(int i3, Object obj, e eVar) {
        if (obj == null) {
            return;
        }
        y yVarB = this.mLocalFieldObservers[i3];
        if (yVarB == null) {
            yVarB = eVar.b(this, i3, sReferenceQueue);
            this.mLocalFieldObservers[i3] = yVarB;
            androidx.lifecycle.r rVar = this.mLifecycleOwner;
            if (rVar != null) {
                yVarB.f1546a.s(rVar);
            }
        }
        yVarB.a();
        yVarB.f1548c = obj;
        yVarB.f1546a.n(obj);
    }

    public void removeOnRebindCallback(p pVar) {
        d dVar = this.mRebindCallbacks;
        if (dVar != null) {
            dVar.f(pVar);
        }
    }

    public void requestRebind() {
        x xVar = this.mContainingBinding;
        if (xVar != null) {
            xVar.requestRebind();
            return;
        }
        androidx.lifecycle.r rVar = this.mLifecycleOwner;
        if (rVar == null || ((androidx.lifecycle.t) rVar.getLifecycle()).f1953c.a(Lifecycle$State.f1892d)) {
            synchronized (this) {
                try {
                    if (this.mPendingRebind) {
                        return;
                    }
                    this.mPendingRebind = true;
                    if (USE_CHOREOGRAPHER) {
                        this.mChoreographer.postFrameCallback(this.mFrameCallback);
                    } else {
                        this.mUIThreadHandler.post(this.mRebindRunnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setContainedBinding(x xVar) {
        if (xVar != null) {
            xVar.mContainingBinding = this;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.databinding.ViewDataBinding$OnStartListener] */
    public void setLifecycleOwner(androidx.lifecycle.r rVar) {
        if (rVar instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        androidx.lifecycle.r rVar2 = this.mLifecycleOwner;
        if (rVar2 == rVar) {
            return;
        }
        if (rVar2 != null) {
            rVar2.getLifecycle().b(this.mOnStartListener);
        }
        this.mLifecycleOwner = rVar;
        if (rVar != null) {
            if (this.mOnStartListener == null) {
                this.mOnStartListener = new androidx.lifecycle.q(this) { // from class: androidx.databinding.ViewDataBinding$OnStartListener

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final WeakReference f1532a;

                    {
                        this.f1532a = new WeakReference(this);
                    }

                    @a0(Lifecycle$Event.ON_START)
                    public void onStart() {
                        x xVar = (x) this.f1532a.get();
                        if (xVar != null) {
                            xVar.executePendingBindings();
                        }
                    }
                };
            }
            rVar.getLifecycle().a(this.mOnStartListener);
        }
        for (y yVar : this.mLocalFieldObservers) {
            if (yVar != null) {
                yVar.f1546a.s(rVar);
            }
        }
    }

    public void setRootTag(View view) {
        view.setTag(R.id.dataBinding, this);
    }

    public abstract boolean setVariable(int i3, Object obj);

    public void unbind() {
        for (y yVar : this.mLocalFieldObservers) {
            if (yVar != null) {
                yVar.a();
            }
        }
    }

    public boolean unregisterFrom(int i3) {
        y yVar = this.mLocalFieldObservers[i3];
        if (yVar != null) {
            return yVar.a();
        }
        return false;
    }

    public boolean updateLiveDataRegistration(int i3, androidx.lifecycle.x xVar) {
        this.mInLiveDataRegisterObserver = true;
        try {
            return updateRegistration(i3, xVar, CREATE_LIVE_DATA_LISTENER);
        } finally {
            this.mInLiveDataRegisterObserver = false;
        }
    }

    public boolean updateRegistration(int i3, Object obj, e eVar) {
        if (obj == null) {
            return unregisterFrom(i3);
        }
        y yVar = this.mLocalFieldObservers[i3];
        if (yVar == null) {
            registerTo(i3, obj, eVar);
            return true;
        }
        if (yVar.f1548c == obj) {
            return false;
        }
        unregisterFrom(i3);
        registerTo(i3, obj, eVar);
        return true;
    }

    public static <T> T getFromList(List<T> list, int i3) {
        if (list == null || i3 < 0 || i3 >= list.size()) {
            return null;
        }
        return list.get(i3);
    }

    public static byte parse(String str, byte b3) {
        try {
            return Byte.parseByte(str);
        } catch (NumberFormatException unused) {
            return b3;
        }
    }

    public static long safeUnbox(Long l6) {
        if (l6 == null) {
            return 0L;
        }
        return l6.longValue();
    }

    public void setRootTag(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(R.id.dataBinding, this);
        }
    }

    public static boolean getFromArray(boolean[] zArr, int i3) {
        if (zArr == null || i3 < 0 || i3 >= zArr.length) {
            return false;
        }
        return zArr[i3];
    }

    public static Object[] mapBindings(g gVar, View[] viewArr, int i3, u uVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i3];
        for (View view : viewArr) {
            c(view, objArr, sparseIntArray, true);
        }
        return objArr;
    }

    public static short parse(String str, short s4) {
        try {
            return Short.parseShort(str);
        } catch (NumberFormatException unused) {
            return s4;
        }
    }

    public static short safeUnbox(Short sh) {
        if (sh == null) {
            return (short) 0;
        }
        return sh.shortValue();
    }

    public static void setTo(boolean[] zArr, int i3, boolean z4) {
        if (zArr == null || i3 < 0 || i3 >= zArr.length) {
            return;
        }
        zArr[i3] = z4;
    }

    public static <T> T getFromList(SparseArray<T> sparseArray, int i3) {
        if (sparseArray == null || i3 < 0) {
            return null;
        }
        return sparseArray.get(i3);
    }

    public static int parse(String str, int i3) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i3;
        }
    }

    public static byte safeUnbox(Byte b3) {
        if (b3 == null) {
            return (byte) 0;
        }
        return b3.byteValue();
    }

    public static byte getFromArray(byte[] bArr, int i3) {
        if (bArr == null || i3 < 0 || i3 >= bArr.length) {
            return (byte) 0;
        }
        return bArr[i3];
    }

    @TargetApi(16)
    public static <T> T getFromList(LongSparseArray<T> longSparseArray, int i3) {
        if (longSparseArray == null || i3 < 0) {
            return null;
        }
        return longSparseArray.get(i3);
    }

    public static long parse(String str, long j2) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j2;
        }
    }

    public static char safeUnbox(Character ch) {
        if (ch == null) {
            return (char) 0;
        }
        return ch.charValue();
    }

    public static void setTo(byte[] bArr, int i3, byte b3) {
        if (bArr == null || i3 < 0 || i3 >= bArr.length) {
            return;
        }
        bArr[i3] = b3;
    }

    public static boolean getFromList(SparseBooleanArray sparseBooleanArray, int i3) {
        if (sparseBooleanArray == null || i3 < 0) {
            return false;
        }
        return sparseBooleanArray.get(i3);
    }

    public static float parse(String str, float f) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f;
        }
    }

    public static double safeUnbox(Double d3) {
        if (d3 == null) {
            return 0.0d;
        }
        return d3.doubleValue();
    }

    public static short getFromArray(short[] sArr, int i3) {
        if (sArr == null || i3 < 0 || i3 >= sArr.length) {
            return (short) 0;
        }
        return sArr[i3];
    }

    public static int getFromList(SparseIntArray sparseIntArray, int i3) {
        if (sparseIntArray == null || i3 < 0) {
            return 0;
        }
        return sparseIntArray.get(i3);
    }

    public static double parse(String str, double d3) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return d3;
        }
    }

    public static float safeUnbox(Float f) {
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public static void setTo(short[] sArr, int i3, short s4) {
        if (sArr == null || i3 < 0 || i3 >= sArr.length) {
            return;
        }
        sArr[i3] = s4;
    }

    public boolean updateRegistration(int i3, k kVar) {
        return updateRegistration(i3, kVar, CREATE_PROPERTY_LISTENER);
    }

    @TargetApi(18)
    public static long getFromList(SparseLongArray sparseLongArray, int i3) {
        if (sparseLongArray == null || i3 < 0) {
            return 0L;
        }
        return sparseLongArray.get(i3);
    }

    public static char parse(String str, char c2) {
        return (str == null || str.isEmpty()) ? c2 : str.charAt(0);
    }

    public static boolean safeUnbox(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean updateRegistration(int i3, l lVar) {
        return updateRegistration(i3, lVar, CREATE_LIST_LISTENER);
    }

    public static char getFromArray(char[] cArr, int i3) {
        if (cArr == null || i3 < 0 || i3 >= cArr.length) {
            return (char) 0;
        }
        return cArr[i3];
    }

    public static void setTo(char[] cArr, int i3, char c2) {
        if (cArr == null || i3 < 0 || i3 >= cArr.length) {
            return;
        }
        cArr[i3] = c2;
    }

    public boolean updateRegistration(int i3, m mVar) {
        return updateRegistration(i3, mVar, CREATE_MAP_LISTENER);
    }

    public static int getFromArray(int[] iArr, int i3) {
        if (iArr == null || i3 < 0 || i3 >= iArr.length) {
            return 0;
        }
        return iArr[i3];
    }

    public static void setTo(int[] iArr, int i3, int i6) {
        if (iArr == null || i3 < 0 || i3 >= iArr.length) {
            return;
        }
        iArr[i3] = i6;
    }

    public static long getFromArray(long[] jArr, int i3) {
        if (jArr == null || i3 < 0 || i3 >= jArr.length) {
            return 0L;
        }
        return jArr[i3];
    }

    public static void setTo(long[] jArr, int i3, long j2) {
        if (jArr == null || i3 < 0 || i3 >= jArr.length) {
            return;
        }
        jArr[i3] = j2;
    }

    public static float getFromArray(float[] fArr, int i3) {
        if (fArr == null || i3 < 0 || i3 >= fArr.length) {
            return 0.0f;
        }
        return fArr[i3];
    }

    public static void setTo(float[] fArr, int i3, float f) {
        if (fArr == null || i3 < 0 || i3 >= fArr.length) {
            return;
        }
        fArr[i3] = f;
    }

    public static double getFromArray(double[] dArr, int i3) {
        if (dArr == null || i3 < 0 || i3 >= dArr.length) {
            return 0.0d;
        }
        return dArr[i3];
    }

    public static void setTo(double[] dArr, int i3, double d3) {
        if (dArr == null || i3 < 0 || i3 >= dArr.length) {
            return;
        }
        dArr[i3] = d3;
    }

    public static <T> void setTo(List<T> list, int i3, T t6) {
        if (list == null || i3 < 0 || i3 >= list.size()) {
            return;
        }
        list.set(i3, t6);
    }

    public static <T> void setTo(SparseArray<T> sparseArray, int i3, T t6) {
        if (sparseArray == null || i3 < 0 || i3 >= sparseArray.size()) {
            return;
        }
        sparseArray.put(i3, t6);
    }

    @TargetApi(16)
    public static <T> void setTo(LongSparseArray<T> longSparseArray, int i3, T t6) {
        if (longSparseArray == null || i3 < 0 || i3 >= longSparseArray.size()) {
            return;
        }
        longSparseArray.put(i3, t6);
    }

    public static <T> void setTo(p.e eVar, int i3, T t6) {
        if (eVar == null || i3 < 0 || i3 >= eVar.g()) {
            return;
        }
        eVar.e(i3, t6);
    }

    public static void setTo(SparseBooleanArray sparseBooleanArray, int i3, boolean z4) {
        if (sparseBooleanArray == null || i3 < 0 || i3 >= sparseBooleanArray.size()) {
            return;
        }
        sparseBooleanArray.put(i3, z4);
    }

    public static void setTo(SparseIntArray sparseIntArray, int i3, int i6) {
        if (sparseIntArray == null || i3 < 0 || i3 >= sparseIntArray.size()) {
            return;
        }
        sparseIntArray.put(i3, i6);
    }

    @TargetApi(18)
    public static void setTo(SparseLongArray sparseLongArray, int i3, long j2) {
        if (sparseLongArray == null || i3 < 0 || i3 >= sparseLongArray.size()) {
            return;
        }
        sparseLongArray.put(i3, j2);
    }

    public static <K, T> void setTo(Map<K, T> map, K k2, T t6) {
        if (map == null) {
            return;
        }
        map.put(k2, t6);
    }
}
