package j;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import n0.c1;
import n0.d1;

/* JADX INFO: loaded from: classes.dex */
public class k implements Menu {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f8760y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f8762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f8765e;
    public final ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f8768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f8769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8770k;
    public CharSequence m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f8772n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f8773o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public m f8780v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f8782x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8771l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8774p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8775q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8776r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8777s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f8778t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f8779u = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8781w = false;

    public k(Context context) {
        boolean zB;
        boolean z4 = false;
        this.f8761a = context;
        Resources resources = context.getResources();
        this.f8762b = resources;
        this.f = new ArrayList();
        this.f8766g = new ArrayList();
        this.f8767h = true;
        this.f8768i = new ArrayList();
        this.f8769j = new ArrayList();
        this.f8770k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = d1.f9083a;
            if (Build.VERSION.SDK_INT >= 28) {
                zB = c1.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z4 = true;
            }
        }
        this.f8764d = z4;
    }

    public m a(int i3, int i6, int i7, CharSequence charSequence) {
        int i8;
        int i9 = ((-65536) & i7) >> 16;
        if (i9 < 0 || i9 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i10 = (f8760y[i9] << 16) | (65535 & i7);
        m mVar = new m(this, i3, i6, i7, i10, charSequence, this.f8771l);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((m) arrayList.get(size)).f8789d <= i10) {
                i8 = size + 1;
                arrayList.add(i8, mVar);
                p(true);
                return mVar;
            }
        }
        i8 = 0;
        arrayList.add(i8, mVar);
        p(true);
        return mVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i3, int i6, int i7, ComponentName componentName, Intent[] intentArr, Intent intent, int i8, MenuItem[] menuItemArr) {
        int i9;
        PackageManager packageManager = this.f8761a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i8 & 1) == 0) {
            removeGroup(i3);
        }
        for (int i10 = 0; i10 < size; i10++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i10);
            int i11 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i11 < 0 ? intent : intentArr[i11]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            m mVarA = a(i3, i6, i7, resolveInfo.loadLabel(packageManager));
            mVarA.setIcon(resolveInfo.loadIcon(packageManager));
            mVarA.f8791g = intent2;
            if (menuItemArr != null && (i9 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i9] = mVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(x xVar, Context context) {
        this.f8779u.add(new WeakReference(xVar));
        xVar.h(context, this);
        this.f8770k = true;
    }

    public final void c(boolean z4) {
        if (this.f8777s) {
            return;
        }
        this.f8777s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            x xVar = (x) weakReference.get();
            if (xVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                xVar.a(this, z4);
            }
        }
        this.f8777s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        m mVar = this.f8780v;
        if (mVar != null) {
            d(mVar);
        }
        this.f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f8772n = null;
        this.m = null;
        this.f8773o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(m mVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
        boolean zK = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f8780v == mVar) {
            y();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                x xVar = (x) weakReference.get();
                if (xVar != null) {
                    zK = xVar.k(mVar);
                    if (zK) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            x();
            if (zK) {
                this.f8780v = null;
            }
        }
        return zK;
    }

    public boolean e(k kVar, MenuItem menuItem) {
        i iVar = this.f8765e;
        return iVar != null && iVar.k(kVar, menuItem);
    }

    public boolean f(m mVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
        boolean zC = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        y();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            x xVar = (x) weakReference.get();
            if (xVar != null) {
                zC = xVar.c(mVar);
                if (zC) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        x();
        if (zC) {
            this.f8780v = mVar;
        }
        return zC;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i3) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList.get(i6);
            if (mVar.f8786a == i3) {
                return mVar;
            }
            if (mVar.hasSubMenu() && (menuItemFindItem = mVar.f8798o.findItem(i3)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final m g(int i3, KeyEvent keyEvent) {
        ArrayList arrayList = this.f8778t;
        arrayList.clear();
        h(arrayList, i3, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (m) arrayList.get(0);
        }
        boolean zN = n();
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList.get(i6);
            char c2 = zN ? mVar.f8794j : mVar.f8792h;
            char[] cArr = keyData.meta;
            if ((c2 == cArr[0] && (metaState & 2) == 0) || ((c2 == cArr[2] && (metaState & 2) != 0) || (zN && c2 == '\b' && i3 == 67))) {
                return mVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i3) {
        return (MenuItem) this.f.get(i3);
    }

    public final void h(List list, int i3, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i3 == 67) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                m mVar = (m) arrayList.get(i6);
                if (mVar.hasSubMenu()) {
                    mVar.f8798o.h(list, i3, keyEvent);
                }
                char c2 = zN ? mVar.f8794j : mVar.f8792h;
                if ((modifiers & 69647) == ((zN ? mVar.f8795k : mVar.f8793i) & 69647) && c2 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c2 == cArr[0] || c2 == cArr[2] || (zN && c2 == '\b' && i3 == 67)) && mVar.isEnabled()) {
                        list.add(mVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f8782x) {
            return true;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((m) arrayList.get(i3)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.f8770k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
            boolean zI = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                x xVar = (x) weakReference.get();
                if (xVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zI |= xVar.i();
                }
            }
            ArrayList arrayList = this.f8768i;
            ArrayList arrayList2 = this.f8769j;
            if (zI) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i3 = 0; i3 < size; i3++) {
                    m mVar = (m) arrayListL.get(i3);
                    if ((mVar.f8807x & 32) == 32) {
                        arrayList.add(mVar);
                    } else {
                        arrayList2.add(mVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.f8770k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return g(i3, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean z4 = this.f8767h;
        ArrayList arrayList = this.f8766g;
        if (!z4) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            m mVar = (m) arrayList2.get(i3);
            if (mVar.isVisible()) {
                arrayList.add(mVar);
            }
        }
        this.f8767h = false;
        this.f8770k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f8781w;
    }

    public boolean n() {
        return this.f8763c;
    }

    public boolean o() {
        return this.f8764d;
    }

    public void p(boolean z4) {
        if (this.f8774p) {
            this.f8775q = true;
            if (z4) {
                this.f8776r = true;
                return;
            }
            return;
        }
        if (z4) {
            this.f8767h = true;
            this.f8770k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        y();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            x xVar = (x) weakReference.get();
            if (xVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                xVar.f(z4);
            }
        }
        x();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i3, int i6) {
        return q(findItem(i3), null, i6);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i3, KeyEvent keyEvent, int i6) {
        m mVarG = g(i3, keyEvent);
        boolean zQ = mVarG != null ? q(mVarG, null, i6) : false;
        if ((i6 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b3 A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, x xVar, int i3) {
        n0.d dVar;
        boolean zExpandActionView;
        n0.d dVar2;
        boolean z4;
        d0 d0Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        x xVar2;
        m mVar = (m) menuItem;
        boolean zM = false;
        if (mVar == null || !mVar.isEnabled()) {
            return false;
        }
        k kVar = mVar.f8797n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = mVar.f8799p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(mVar)) && !kVar.e(kVar, mVar)) {
            Intent intent = mVar.f8791g;
            if (intent != null) {
                try {
                    kVar.f8761a.startActivity(intent);
                } catch (ActivityNotFoundException e7) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e7);
                    dVar = mVar.A;
                    if (dVar == null) {
                    }
                    zExpandActionView = false;
                    dVar2 = mVar.A;
                    if (dVar2 == null) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if (mVar.e()) {
                        zExpandActionView |= mVar.expandActionView();
                        if (zExpandActionView) {
                            c(true);
                        }
                    } else if (mVar.hasSubMenu()) {
                        if ((i3 & 4) == 0) {
                            c(false);
                        }
                        if (!mVar.hasSubMenu()) {
                            d0 d0Var2 = new d0(this.f8761a, this, mVar);
                            mVar.f8798o = d0Var2;
                            d0Var2.setHeaderTitle(mVar.f8790e);
                        }
                        d0Var = mVar.f8798o;
                        if (z4) {
                            ((n) dVar2).f8810b.onPrepareSubMenu(d0Var);
                        }
                        copyOnWriteArrayList = this.f8779u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (xVar != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                xVar2 = (x) weakReference.get();
                                if (xVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zM) {
                                    zM = xVar2.m(d0Var);
                                }
                            }
                        }
                        zExpandActionView |= zM;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    } else {
                        if ((i3 & 4) == 0) {
                            c(false);
                        }
                        if (!mVar.hasSubMenu()) {
                            d0 d0Var3 = new d0(this.f8761a, this, mVar);
                            mVar.f8798o = d0Var3;
                            d0Var3.setHeaderTitle(mVar.f8790e);
                        }
                        d0Var = mVar.f8798o;
                        if (z4) {
                            ((n) dVar2).f8810b.onPrepareSubMenu(d0Var);
                        }
                        copyOnWriteArrayList = this.f8779u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zM = xVar != null ? xVar.m(d0Var) : false;
                            while (r8.hasNext()) {
                                xVar2 = (x) weakReference.get();
                                if (xVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zM) {
                                    zM = xVar2.m(d0Var);
                                }
                            }
                        }
                        zExpandActionView |= zM;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                dVar = mVar.A;
                if (dVar == null && ((n) dVar).f8810b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        dVar2 = mVar.A;
        if (dVar2 == null && ((n) dVar2).f8810b.hasSubMenu()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (mVar.e()) {
            zExpandActionView |= mVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (mVar.hasSubMenu() || z4) {
            if ((i3 & 4) == 0) {
                c(false);
            }
            if (!mVar.hasSubMenu()) {
                d0 d0Var4 = new d0(this.f8761a, this, mVar);
                mVar.f8798o = d0Var4;
                d0Var4.setHeaderTitle(mVar.f8790e);
            }
            d0Var = mVar.f8798o;
            if (z4) {
                ((n) dVar2).f8810b.onPrepareSubMenu(d0Var);
            }
            copyOnWriteArrayList = this.f8779u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (xVar != null) {
                }
                while (r8.hasNext()) {
                    xVar2 = (x) weakReference.get();
                    if (xVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zM) {
                        zM = xVar2.m(d0Var);
                    }
                }
            }
            zExpandActionView |= zM;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i3 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(x xVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            x xVar2 = (x) weakReference.get();
            if (xVar2 == null || xVar2 == xVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i3) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i7 = -1;
                break;
            } else if (((m) arrayList.get(i7)).f8787b == i3) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 >= 0) {
            int size2 = arrayList.size() - i7;
            while (true) {
                int i8 = i6 + 1;
                if (i6 >= size2 || ((m) arrayList.get(i7)).f8787b != i3) {
                    break;
                }
                if (i7 >= 0 && i7 < arrayList.size()) {
                    arrayList.remove(i7);
                }
                i6 = i8;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i3) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            } else if (((m) arrayList.get(i6)).f8786a == i3) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 < 0 || i6 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i6);
        p(true);
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((d0) item.getSubMenu()).s(bundle);
            }
        }
        int i6 = bundle.getInt("android:menu:expandedactionview");
        if (i6 <= 0 || (menuItemFindItem = findItem(i6)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i3, boolean z4, boolean z6) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList.get(i6);
            if (mVar.f8787b == i3) {
                mVar.f(z6);
                mVar.setCheckable(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
        this.f8781w = z4;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i3, boolean z4) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList.get(i6);
            if (mVar.f8787b == i3) {
                mVar.setEnabled(z4);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i3, boolean z4) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList.get(i6);
            if (mVar.f8787b == i3) {
                int i7 = mVar.f8807x;
                int i8 = (i7 & (-9)) | (z4 ? 0 : 8);
                mVar.f8807x = i8;
                if (i7 != i8) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f8763c = z4;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference weakReference : copyOnWriteArrayList) {
                x xVar = (x) weakReference.get();
                if (xVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = xVar.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        xVar.e(parcelable);
                    }
                }
            }
        }
    }

    public final void u(Bundle bundle) {
        int size = this.f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((d0) item.getSubMenu()).u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void v(Bundle bundle) {
        Parcelable parcelableJ;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f8779u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            x xVar = (x) weakReference.get();
            if (xVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = xVar.getId();
                if (id > 0 && (parcelableJ = xVar.j()) != null) {
                    sparseArray.put(id, parcelableJ);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public final void w(int i3, CharSequence charSequence, int i6, Drawable drawable, View view) {
        if (view != null) {
            this.f8773o = view;
            this.m = null;
            this.f8772n = null;
        } else {
            if (i3 > 0) {
                this.m = this.f8762b.getText(i3);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i6 > 0) {
                this.f8772n = c0.c.b(this.f8761a, i6);
            } else if (drawable != null) {
                this.f8772n = drawable;
            }
            this.f8773o = null;
        }
        p(false);
    }

    public final void x() {
        this.f8774p = false;
        if (this.f8775q) {
            this.f8775q = false;
            p(this.f8776r);
        }
    }

    public final void y() {
        if (this.f8774p) {
            return;
        }
        this.f8774p = true;
        this.f8775q = false;
        this.f8776r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3) {
        return a(0, 0, 0, this.f8762b.getString(i3));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3) {
        return addSubMenu(0, 0, 0, this.f8762b.getString(i3));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i6, int i7, CharSequence charSequence) {
        return a(i3, i6, i7, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i6, int i7, CharSequence charSequence) {
        m mVarA = a(i3, i6, i7, charSequence);
        d0 d0Var = new d0(this.f8761a, this, mVarA);
        mVarA.f8798o = d0Var;
        d0Var.setHeaderTitle(mVarA.f8790e);
        return d0Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i6, int i7, int i8) {
        return a(i3, i6, i7, this.f8762b.getString(i8));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i6, int i7, int i8) {
        return addSubMenu(i3, i6, i7, this.f8762b.getString(i8));
    }

    public k k() {
        return this;
    }
}
