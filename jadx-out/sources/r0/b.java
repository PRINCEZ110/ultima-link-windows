package r0;

import a3.n;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.appcompat.widget.d2;
import androidx.appcompat.widget.j3;
import com.umeng.analytics.pro.bg;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f9963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f9965e;
    public d2 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f9966g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f9963c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f9965e;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                d2 d2Var = this.f;
                if (d2Var != null) {
                    cursor2.unregisterDataSetObserver(d2Var);
                }
            }
            this.f9963c = cursor;
            if (cursor != null) {
                a aVar2 = this.f9965e;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                d2 d2Var2 = this.f;
                if (d2Var2 != null) {
                    cursor.registerDataSetObserver(d2Var2);
                }
                this.f9964d = cursor.getColumnIndexOrThrow(bg.f7146d);
                this.f9961a = true;
                notifyDataSetChanged();
            } else {
                this.f9964d = -1;
                this.f9961a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f9961a || (cursor = this.f9963c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f9961a) {
            return null;
        }
        this.f9963c.moveToPosition(i3);
        if (view == null) {
            j3 j3Var = (j3) this;
            view = j3Var.f840j.inflate(j3Var.f839i, viewGroup, false);
        }
        a(view, this.f9963c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f9966g == null) {
            c cVar = new c();
            cVar.f9967a = this;
            this.f9966g = cVar;
        }
        return this.f9966g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        Cursor cursor;
        if (!this.f9961a || (cursor = this.f9963c) == null) {
            return null;
        }
        cursor.moveToPosition(i3);
        return this.f9963c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        Cursor cursor;
        if (this.f9961a && (cursor = this.f9963c) != null && cursor.moveToPosition(i3)) {
            return this.f9963c.getLong(this.f9964d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f9961a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f9963c.moveToPosition(i3)) {
            throw new IllegalStateException(n.e(i3, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.f9963c);
        return view;
    }
}
