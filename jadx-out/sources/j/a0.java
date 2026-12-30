package j;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends androidx.appcompat.app.c0 implements Menu {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f8699c;

    public a0(Context context, k kVar) {
        super(context);
        if (kVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f8699c = kVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return f(this.f8699c.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i3, int i6, int i7, ComponentName componentName, Intent[] intentArr, Intent intent, int i8, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f8699c.addIntentOptions(i3, i6, i7, componentName, intentArr, intent, i8, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i9 = 0; i9 < length; i9++) {
                menuItemArr[i9] = f(menuItemArr2[i9]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f8699c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        p.k kVar = (p.k) this.f283b;
        if (kVar != null) {
            kVar.clear();
        }
        this.f8699c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f8699c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i3) {
        return f(this.f8699c.findItem(i3));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i3) {
        return f(this.f8699c.getItem(i3));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f8699c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return this.f8699c.isShortcutKey(i3, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i3, int i6) {
        return this.f8699c.performIdentifierAction(i3, i6);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i3, KeyEvent keyEvent, int i6) {
        return this.f8699c.performShortcut(i3, keyEvent, i6);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i3) {
        if (((p.k) this.f283b) != null) {
            int i6 = 0;
            while (true) {
                p.k kVar = (p.k) this.f283b;
                if (i6 >= kVar.f9790c) {
                    break;
                }
                if (((g0.a) kVar.h(i6)).getGroupId() == i3) {
                    ((p.k) this.f283b).i(i6);
                    i6--;
                }
                i6++;
            }
        }
        this.f8699c.removeGroup(i3);
    }

    @Override // android.view.Menu
    public final void removeItem(int i3) {
        if (((p.k) this.f283b) != null) {
            int i6 = 0;
            while (true) {
                p.k kVar = (p.k) this.f283b;
                if (i6 >= kVar.f9790c) {
                    break;
                }
                if (((g0.a) kVar.h(i6)).getItemId() == i3) {
                    ((p.k) this.f283b).i(i6);
                    break;
                }
                i6++;
            }
        }
        this.f8699c.removeItem(i3);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i3, boolean z4, boolean z6) {
        this.f8699c.setGroupCheckable(i3, z4, z6);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i3, boolean z4) {
        this.f8699c.setGroupEnabled(i3, z4);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i3, boolean z4) {
        this.f8699c.setGroupVisible(i3, z4);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z4) {
        this.f8699c.setQwertyMode(z4);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f8699c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3) {
        return this.f8699c.addSubMenu(i3);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3) {
        return f(this.f8699c.add(i3));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i6, int i7, CharSequence charSequence) {
        return this.f8699c.addSubMenu(i3, i6, i7, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i6, int i7, CharSequence charSequence) {
        return f(this.f8699c.a(i3, i6, i7, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i6, int i7, int i8) {
        return this.f8699c.addSubMenu(i3, i6, i7, i8);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i6, int i7, int i8) {
        return f(this.f8699c.add(i3, i6, i7, i8));
    }
}
