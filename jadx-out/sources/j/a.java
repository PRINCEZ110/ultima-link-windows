package j;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f8685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f8686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f8687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f8688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8689e;
    public char f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f8691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f8692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f8693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f8694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f8695l;
    public PorterDuff.Mode m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8696n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8697o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8698p;

    @Override // g0.a
    public final n0.d a() {
        return null;
    }

    @Override // g0.a
    public final g0.a b(n0.d dVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f8691h;
        if (drawable != null) {
            if (this.f8696n || this.f8697o) {
                this.f8691h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f8691h = drawableMutate;
                if (this.f8696n) {
                    f0.b.h(drawableMutate, this.f8695l);
                }
                if (this.f8697o) {
                    f0.b.i(this.f8691h, this.m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // g0.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f8690g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f;
    }

    @Override // g0.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f8693j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f8691h;
    }

    @Override // g0.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f8695l;
    }

    @Override // g0.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f8687c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // g0.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f8689e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f8688d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f8685a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f8686b;
        return charSequence != null ? charSequence : this.f8685a;
    }

    @Override // g0.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f8694k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f8698p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f8698p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f8698p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f8698p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        this.f = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z4) {
        this.f8698p = (z4 ? 1 : 0) | (this.f8698p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z4) {
        this.f8698p = (z4 ? 2 : 0) | (this.f8698p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f8693j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z4) {
        this.f8698p = (z4 ? 16 : 0) | (this.f8698p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f8691h = drawable;
        c();
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f8695l = colorStateList;
        this.f8696n = true;
        c();
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.m = mode;
        this.f8697o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f8687c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        this.f8688d = c2;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c7) {
        this.f8688d = c2;
        this.f = Character.toLowerCase(c7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f8685a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f8686b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f8694k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z4) {
        this.f8698p = (this.f8698p & 8) | (z4 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i3) {
        this.f = Character.toLowerCase(c2);
        this.f8690g = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final g0.a setContentDescription(CharSequence charSequence) {
        this.f8693j = charSequence;
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i3) {
        this.f8688d = c2;
        this.f8689e = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i3) {
        this.f8685a = this.f8692i.getResources().getString(i3);
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final g0.a setTooltipText(CharSequence charSequence) {
        this.f8694k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i3) {
        this.f8691h = c0.c.b(this.f8692i, i3);
        c();
        return this;
    }

    @Override // g0.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c7, int i3, int i6) {
        this.f8688d = c2;
        this.f8689e = KeyEvent.normalizeMetaState(i3);
        this.f = Character.toLowerCase(c7);
        this.f8690g = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i3) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i3) {
        return this;
    }
}
