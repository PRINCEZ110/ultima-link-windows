package j;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bluetrum.fota.OtaConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m implements g0.a {
    public n0.d A;
    public MenuItem.OnActionExpandListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f8790e;
    public CharSequence f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f8791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f8792h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f8794j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f8796l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f8797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d0 f8798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f8799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f8800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f8801r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8808y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f8809z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8793i = OtaConstants.DEFAULT_BLOCK_SIZE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8795k = OtaConstants.DEFAULT_BLOCK_SIZE;
    public int m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f8802s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f8803t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8804u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8805v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8806w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8807x = 16;
    public boolean C = false;

    public m(k kVar, int i3, int i6, int i7, int i8, CharSequence charSequence, int i9) {
        this.f8797n = kVar;
        this.f8786a = i6;
        this.f8787b = i3;
        this.f8788c = i7;
        this.f8789d = i8;
        this.f8790e = charSequence;
        this.f8808y = i9;
    }

    public static void c(StringBuilder sb, int i3, int i6, String str) {
        if ((i3 & i6) == i6) {
            sb.append(str);
        }
    }

    @Override // g0.a
    public final n0.d a() {
        return this.A;
    }

    @Override // g0.a
    public final g0.a b(n0.d dVar) {
        n0.d dVar2 = this.A;
        if (dVar2 != null) {
            dVar2.f9082a = null;
        }
        this.f8809z = null;
        this.A = dVar;
        this.f8797n.p(true);
        n0.d dVar3 = this.A;
        if (dVar3 != null) {
            dVar3.d(new a2.c(19, this));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f8808y & 8) == 0) {
            return false;
        }
        if (this.f8809z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f8797n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f8806w && (this.f8804u || this.f8805v)) {
            drawable = drawable.mutate();
            if (this.f8804u) {
                f0.b.h(drawable, this.f8802s);
            }
            if (this.f8805v) {
                f0.b.i(drawable, this.f8803t);
            }
            this.f8806w = false;
        }
        return drawable;
    }

    public final boolean e() {
        n0.d dVar;
        if ((this.f8808y & 8) == 0) {
            return false;
        }
        if (this.f8809z == null && (dVar = this.A) != null) {
            this.f8809z = dVar.b(this);
        }
        return this.f8809z != null;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f8797n.f(this);
        }
        return false;
    }

    public final void f(boolean z4) {
        this.f8807x = (z4 ? 4 : 0) | (this.f8807x & (-5));
    }

    public final void g(boolean z4) {
        if (z4) {
            this.f8807x |= 32;
        } else {
            this.f8807x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f8809z;
        if (view != null) {
            return view;
        }
        n0.d dVar = this.A;
        if (dVar == null) {
            return null;
        }
        View viewB = dVar.b(this);
        this.f8809z = viewB;
        return viewB;
    }

    @Override // g0.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f8795k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f8794j;
    }

    @Override // g0.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f8800q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f8787b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f8796l;
        if (drawable != null) {
            return d(drawable);
        }
        int i3 = this.m;
        if (i3 == 0) {
            return null;
        }
        Drawable drawableT = u3.f.t(this.f8797n.f8761a, i3);
        this.m = 0;
        this.f8796l = drawableT;
        return d(drawableT);
    }

    @Override // g0.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f8802s;
    }

    @Override // g0.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f8803t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f8791g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f8786a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // g0.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f8793i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f8792h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f8788c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f8798o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f8790e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f;
        return charSequence != null ? charSequence : this.f8790e;
    }

    @Override // g0.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f8801r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f8798o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f8807x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f8807x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f8807x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        n0.d dVar = this.A;
        if (dVar == null || !dVar.c()) {
            return (this.f8807x & 8) == 0;
        }
        return (this.f8807x & 8) == 0 && this.A.a();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i3;
        this.f8809z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i3 = this.f8786a) > 0) {
            view.setId(i3);
        }
        k kVar = this.f8797n;
        kVar.f8770k = true;
        kVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        if (this.f8794j == c2) {
            return this;
        }
        this.f8794j = Character.toLowerCase(c2);
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z4) {
        int i3 = this.f8807x;
        int i6 = (z4 ? 1 : 0) | (i3 & (-2));
        this.f8807x = i6;
        if (i3 != i6) {
            this.f8797n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z4) {
        int i3 = this.f8807x;
        int i6 = i3 & 4;
        k kVar = this.f8797n;
        if (i6 == 0) {
            int i7 = (i3 & (-3)) | (z4 ? 2 : 0);
            this.f8807x = i7;
            if (i3 != i7) {
                kVar.p(false);
            }
            return this;
        }
        ArrayList arrayList = kVar.f;
        int size = arrayList.size();
        kVar.y();
        for (int i8 = 0; i8 < size; i8++) {
            m mVar = (m) arrayList.get(i8);
            if (mVar.f8787b == this.f8787b && (mVar.f8807x & 4) != 0 && mVar.isCheckable()) {
                boolean z6 = mVar == this;
                int i9 = mVar.f8807x;
                int i10 = (z6 ? 2 : 0) | (i9 & (-3));
                mVar.f8807x = i10;
                if (i9 != i10) {
                    mVar.f8797n.p(false);
                }
            }
        }
        kVar.x();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z4) {
        if (z4) {
            this.f8807x |= 16;
        } else {
            this.f8807x &= -17;
        }
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.m = 0;
        this.f8796l = drawable;
        this.f8806w = true;
        this.f8797n.p(false);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f8802s = colorStateList;
        this.f8804u = true;
        this.f8806w = true;
        this.f8797n.p(false);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f8803t = mode;
        this.f8805v = true;
        this.f8806w = true;
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f8791g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        if (this.f8792h == c2) {
            return this;
        }
        this.f8792h = c2;
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f8799p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c7) {
        this.f8792h = c2;
        this.f8794j = Character.toLowerCase(c7);
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i3) {
        int i6 = i3 & 3;
        if (i6 != 0 && i6 != 1 && i6 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f8808y = i3;
        k kVar = this.f8797n;
        kVar.f8770k = true;
        kVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f8790e = charSequence;
        this.f8797n.p(false);
        d0 d0Var = this.f8798o;
        if (d0Var != null) {
            d0Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f = charSequence;
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z4) {
        int i3 = this.f8807x;
        int i6 = (z4 ? 0 : 8) | (i3 & (-9));
        this.f8807x = i6;
        if (i3 != i6) {
            k kVar = this.f8797n;
            kVar.f8767h = true;
            kVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f8790e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // g0.a, android.view.MenuItem
    public final g0.a setContentDescription(CharSequence charSequence) {
        this.f8800q = charSequence;
        this.f8797n.p(false);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final g0.a setTooltipText(CharSequence charSequence) {
        this.f8801r = charSequence;
        this.f8797n.p(false);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i3) {
        if (this.f8794j == c2 && this.f8795k == i3) {
            return this;
        }
        this.f8794j = Character.toLowerCase(c2);
        this.f8795k = KeyEvent.normalizeMetaState(i3);
        this.f8797n.p(false);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i3) {
        if (this.f8792h == c2 && this.f8793i == i3) {
            return this;
        }
        this.f8792h = c2;
        this.f8793i = KeyEvent.normalizeMetaState(i3);
        this.f8797n.p(false);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c7, int i3, int i6) {
        this.f8792h = c2;
        this.f8793i = KeyEvent.normalizeMetaState(i3);
        this.f8794j = Character.toLowerCase(c7);
        this.f8795k = KeyEvent.normalizeMetaState(i6);
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i3) {
        this.f8796l = null;
        this.m = i3;
        this.f8806w = true;
        this.f8797n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i3) {
        setTitle(this.f8797n.f8761a.getString(i3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i3) {
        int i6;
        k kVar = this.f8797n;
        Context context = kVar.f8761a;
        View viewInflate = LayoutInflater.from(context).inflate(i3, (ViewGroup) new LinearLayout(context), false);
        this.f8809z = viewInflate;
        this.A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i6 = this.f8786a) > 0) {
            viewInflate.setId(i6);
        }
        kVar.f8770k = true;
        kVar.p(true);
        return this;
    }
}
