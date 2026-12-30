package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    private final u0 mObservable = new u0();
    private boolean mHasStableIds = false;

    public final void bindViewHolder(s1 s1Var, int i3) {
        s1Var.mPosition = i3;
        if (hasStableIds()) {
            s1Var.mItemId = getItemId(i3);
        }
        s1Var.setFlags(1, 519);
        int i6 = j0.l.f8841a;
        j0.k.a("RV OnBindView");
        onBindViewHolder(s1Var, i3, s1Var.getUnmodifiedPayloads());
        s1Var.clearPayload();
        ViewGroup.LayoutParams layoutParams = s1Var.itemView.getLayoutParams();
        if (layoutParams instanceof e1) {
            ((e1) layoutParams).f2140c = true;
        }
        j0.k.b();
    }

    public final s1 createViewHolder(ViewGroup viewGroup, int i3) {
        try {
            int i6 = j0.l.f8841a;
            j0.k.a("RV CreateView");
            s1 s1VarOnCreateViewHolder = onCreateViewHolder(viewGroup, i3);
            if (s1VarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            s1VarOnCreateViewHolder.mItemViewType = i3;
            j0.k.b();
            return s1VarOnCreateViewHolder;
        } catch (Throwable th) {
            int i7 = j0.l.f8841a;
            j0.k.b();
            throw th;
        }
    }

    public abstract int getItemCount();

    public long getItemId(int i3) {
        return -1L;
    }

    public int getItemViewType(int i3) {
        return 0;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i3) {
        this.mObservable.d(i3, 1, null);
    }

    public final void notifyItemInserted(int i3) {
        this.mObservable.e(i3, 1);
    }

    public final void notifyItemMoved(int i3, int i6) {
        this.mObservable.c(i3, i6);
    }

    public final void notifyItemRangeChanged(int i3, int i6) {
        this.mObservable.d(i3, i6, null);
    }

    public final void notifyItemRangeInserted(int i3, int i6) {
        this.mObservable.e(i3, i6);
    }

    public final void notifyItemRangeRemoved(int i3, int i6) {
        this.mObservable.f(i3, i6);
    }

    public final void notifyItemRemoved(int i3) {
        this.mObservable.f(i3, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(s1 s1Var, int i3);

    public void onBindViewHolder(s1 s1Var, int i3, List<Object> list) {
        onBindViewHolder(s1Var, i3);
    }

    public abstract s1 onCreateViewHolder(ViewGroup viewGroup, int i3);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(s1 s1Var) {
        return false;
    }

    public void onViewAttachedToWindow(s1 s1Var) {
    }

    public void onViewDetachedFromWindow(s1 s1Var) {
    }

    public void onViewRecycled(s1 s1Var) {
    }

    public void registerAdapterDataObserver(v0 v0Var) {
        this.mObservable.registerObserver(v0Var);
    }

    public void setHasStableIds(boolean z4) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z4;
    }

    public void unregisterAdapterDataObserver(v0 v0Var) {
        this.mObservable.unregisterObserver(v0Var);
    }

    public final void notifyItemChanged(int i3, Object obj) {
        this.mObservable.d(i3, 1, obj);
    }

    public final void notifyItemRangeChanged(int i3, int i6, Object obj) {
        this.mObservable.d(i3, i6, obj);
    }
}
