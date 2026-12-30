package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.yscoco.kanha.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class u1 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f959e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s1 f960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.core.widget.h f964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a3.l f965l;

    public u1(Context context, boolean z4) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f955a = new Rect();
        this.f956b = 0;
        this.f957c = 0;
        this.f958d = 0;
        this.f959e = 0;
        this.f962i = z4;
        setCacheColorHint(0);
    }

    public final int a(int i3, int i6) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i7 = 0;
        View view = null;
        for (int i8 = 0; i8 < count; i8++) {
            int itemViewType = adapter.getItemViewType(i8);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = adapter.getView(i8, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            view.measure(i3, i9 > 0 ? View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i8 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i6) {
                return i6;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0161  */
    /* JADX WARN: Code duplicated, block: B:85:0x0166  */
    /* JADX WARN: Code duplicated, block: B:87:0x016a  */
    /* JADX WARN: Code duplicated, block: B:89:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0180  */
    /* JADX WARN: Code duplicated, block: B:93:0x0184  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final boolean b(MotionEvent motionEvent, int i3) {
        boolean z4;
        boolean zA;
        View childAt;
        View childAt2;
        androidx.core.widget.h hVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z6 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z4 = true;
            } else if (actionMasked != 3) {
                z4 = true;
                z6 = false;
            } else {
                z4 = false;
                z6 = false;
            }
            if (z4 || z6) {
                this.f963j = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z4) {
                if (this.f964k == null) {
                    this.f964k = new androidx.core.widget.h(this);
                }
                androidx.core.widget.h hVar2 = this.f964k;
                boolean z7 = hVar2.f1518p;
                hVar2.f1518p = true;
                hVar2.onTouch(this, motionEvent);
            } else {
                hVar = this.f964k;
                if (hVar != null) {
                    if (hVar.f1518p) {
                        hVar.d();
                    }
                    hVar.f1518p = false;
                }
            }
            return z4;
        }
        z4 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i3);
        if (iFindPointerIndex < 0) {
            z4 = false;
            z6 = false;
        } else {
            int x6 = (int) motionEvent.getX(iFindPointerIndex);
            int y6 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x6, y6);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x6;
                float f3 = y6;
                this.f963j = true;
                p1.a(this, f, f3);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i6 = this.f;
                if (i6 != -1 && (childAt = getChildAt(i6 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f = iPointToPosition;
                p1.a(childAt3, f - childAt3.getLeft(), f3 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z8 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z8) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f955a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f956b;
                rect.top -= this.f957c;
                rect.right += this.f958d;
                rect.bottom += this.f959e;
                if (no.nordicsemi.android.support.v18.scanner.b.L()) {
                    zA = r1.a(this);
                } else {
                    Field field = t1.f945a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e7) {
                            e7.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z9 = !zA;
                    if (no.nordicsemi.android.support.v18.scanner.b.L()) {
                        r1.b(this, z9);
                    } else {
                        Field field2 = t1.f945a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z9));
                            } catch (IllegalAccessException e8) {
                                e8.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z8) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    f0.b.e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    f0.b.e(selector2, f, f3);
                }
                s1 s1Var = this.f960g;
                if (s1Var != null) {
                    s1Var.f939b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z6 = false;
                z4 = true;
            }
        }
        if (z4) {
            this.f963j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f963j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z4) {
            if (this.f964k == null) {
                this.f964k = new androidx.core.widget.h(this);
            }
            androidx.core.widget.h hVar3 = this.f964k;
            boolean z10 = hVar3.f1518p;
            hVar3.f1518p = true;
            hVar3.onTouch(this, motionEvent);
        } else {
            hVar = this.f964k;
            if (hVar != null) {
                if (hVar.f1518p) {
                    hVar.d();
                }
                hVar.f1518p = false;
            }
        }
        return z4;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f955a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f965l != null) {
            return;
        }
        super.drawableStateChanged();
        s1 s1Var = this.f960g;
        if (s1Var != null) {
            s1Var.f939b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f963j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f962i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f962i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f962i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f962i && this.f961h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f965l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f965l == null) {
            a3.l lVar = new a3.l(5, this);
            this.f965l = lVar;
            post(lVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i3 < 30 || !q1.f931d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        q1.f928a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        q1.f929b.invoke(this, Integer.valueOf(iPointToPosition));
                        q1.f930c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e7) {
                        e7.printStackTrace();
                    } catch (InvocationTargetException e8) {
                        e8.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f963j && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        a3.l lVar = this.f965l;
        if (lVar != null) {
            u1 u1Var = (u1) lVar.f120b;
            u1Var.f965l = null;
            u1Var.removeCallbacks(lVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z4) {
        this.f961h = z4;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        s1 s1Var = null;
        if (drawable != null) {
            s1 s1Var2 = new s1();
            Drawable drawable2 = s1Var2.f938a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            s1Var2.f938a = drawable;
            drawable.setCallback(s1Var2);
            s1Var2.f939b = true;
            s1Var = s1Var2;
        }
        this.f960g = s1Var;
        super.setSelector(s1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f956b = rect.left;
        this.f957c = rect.top;
        this.f958d = rect.right;
        this.f959e = rect.bottom;
    }
}
