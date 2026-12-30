package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.u0;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.exifinterface.media.ExifInterface;
import com.jieli.bluetooth.constant.GattError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.0.1";
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected g mConstraintLayoutSpec;
    private m mConstraintSet;
    private int mConstraintSetId;
    private o mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected u.e mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    d mMeasurer;
    private t.f mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<u.d> mTempMapIdToWidget;

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new u.e();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new d(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:162:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x0128  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0154  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:74:0x0166  */
    /* JADX WARN: Code duplicated, block: B:79:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x018f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x02ed -> B:163:0x02ee). Please report as a decompilation issue!!! */
    public void applyConstraintsFromLayoutParams(boolean z4, View view, u.d dVar, c cVar, SparseArray<u.d> sparseArray) {
        ConstraintAnchor$Type constraintAnchor$Type;
        u.d dVar2;
        ConstraintAnchor$Type constraintAnchor$Type2;
        ConstraintAnchor$Type constraintAnchor$Type3;
        ConstraintAnchor$Type constraintAnchor$Type4;
        u.d dVar3;
        ConstraintAnchor$Type constraintAnchor$Type5;
        int i3;
        ConstraintAnchor$Type constraintAnchor$Type6;
        int i6;
        u.d dVar4;
        ConstraintAnchor$Type constraintAnchor$Type7;
        ConstraintAnchor$Type constraintAnchor$Type8;
        int i7;
        ConstraintAnchor$Type constraintAnchor$Type9;
        int i8;
        u.d dVar5;
        u.d dVar6;
        int i9;
        float f;
        float f3;
        View view2;
        u.d dVar7;
        u.d dVar8;
        u.d dVar9;
        u.d dVar10;
        int i10;
        float fAbs;
        int i11;
        float f7;
        u.d dVar11 = dVar;
        cVar.a();
        dVar11.X = view.getVisibility();
        if (cVar.f1257a0) {
            dVar11.f10413x = true;
            dVar11.X = 8;
        }
        dVar11.W = view;
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).i(dVar11, this.mLayoutWidget.f10419k0);
        }
        int i12 = -1;
        if (cVar.Y) {
            u.h hVar = (u.h) dVar11;
            int i13 = cVar.i0;
            int i14 = cVar.f1273j0;
            float f8 = cVar.f1275k0;
            if (f8 != -1.0f) {
                if (f8 > -1.0f) {
                    hVar.f10461g0 = f8;
                    hVar.f10462h0 = -1;
                    hVar.i0 = -1;
                    return;
                }
                return;
            }
            if (i13 != -1) {
                if (i13 > -1) {
                    hVar.f10461g0 = -1.0f;
                    hVar.f10462h0 = i13;
                    hVar.i0 = -1;
                    return;
                }
                return;
            }
            if (i14 == -1 || i14 <= -1) {
                return;
            }
            hVar.f10461g0 = -1.0f;
            hVar.f10462h0 = -1;
            hVar.i0 = i14;
            return;
        }
        int i15 = cVar.f1259b0;
        int i16 = cVar.f1261c0;
        int i17 = cVar.f1263d0;
        int i18 = cVar.f1265e0;
        int i19 = cVar.f1266f0;
        int i20 = cVar.f1268g0;
        float f9 = cVar.f1270h0;
        int i21 = cVar.m;
        ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.f1150c;
        ConstraintAnchor$Type constraintAnchor$Type11 = ConstraintAnchor$Type.f1148a;
        ConstraintAnchor$Type constraintAnchor$Type12 = ConstraintAnchor$Type.f1151d;
        ConstraintAnchor$Type constraintAnchor$Type13 = ConstraintAnchor$Type.f1149b;
        if (i21 != -1) {
            u.d dVar12 = sparseArray.get(i21);
            if (dVar12 != null) {
                float f10 = cVar.f1279o;
                int i22 = cVar.f1278n;
                ConstraintAnchor$Type constraintAnchor$Type14 = ConstraintAnchor$Type.f;
                f7 = 0.0f;
                dVar.p(constraintAnchor$Type14, dVar12, constraintAnchor$Type14, i22, 0);
                dVar11 = dVar;
                dVar11.f10411v = f10;
            } else {
                f7 = 0.0f;
            }
            dVar6 = dVar11;
            f = f7;
            constraintAnchor$Type5 = constraintAnchor$Type10;
            constraintAnchor$Type4 = constraintAnchor$Type11;
            constraintAnchor$Type8 = constraintAnchor$Type12;
            constraintAnchor$Type9 = constraintAnchor$Type13;
        } else {
            if (i15 != -1) {
                u.d dVar13 = sparseArray.get(i15);
                if (dVar13 != null) {
                    constraintAnchor$Type = constraintAnchor$Type11;
                    dVar11.p(constraintAnchor$Type, dVar13, constraintAnchor$Type11, ((ViewGroup.MarginLayoutParams) cVar).leftMargin, i19);
                } else {
                    constraintAnchor$Type = constraintAnchor$Type11;
                }
            } else {
                constraintAnchor$Type = constraintAnchor$Type11;
                if (i16 != -1 && (dVar2 = sparseArray.get(i16)) != null) {
                    dVar.p(constraintAnchor$Type, dVar2, constraintAnchor$Type10, ((ViewGroup.MarginLayoutParams) cVar).leftMargin, i19);
                    constraintAnchor$Type2 = constraintAnchor$Type;
                    constraintAnchor$Type3 = constraintAnchor$Type10;
                }
                if (i17 != -1) {
                    dVar10 = sparseArray.get(i17);
                    if (dVar10 != null) {
                        dVar.p(constraintAnchor$Type3, dVar10, constraintAnchor$Type2, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i20);
                    }
                    constraintAnchor$Type4 = constraintAnchor$Type2;
                } else {
                    constraintAnchor$Type4 = constraintAnchor$Type2;
                    if (i18 != -1 && (dVar3 = sparseArray.get(i18)) != null) {
                        dVar.p(constraintAnchor$Type3, dVar3, constraintAnchor$Type3, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i20);
                    }
                }
                constraintAnchor$Type5 = constraintAnchor$Type3;
                i3 = cVar.f1269h;
                if (i3 != -1) {
                    dVar9 = sparseArray.get(i3);
                    if (dVar9 != null) {
                        constraintAnchor$Type6 = constraintAnchor$Type13;
                        dVar.p(constraintAnchor$Type6, dVar9, constraintAnchor$Type13, ((ViewGroup.MarginLayoutParams) cVar).topMargin, cVar.f1285u);
                    } else {
                        constraintAnchor$Type6 = constraintAnchor$Type13;
                    }
                } else {
                    constraintAnchor$Type6 = constraintAnchor$Type13;
                    i6 = cVar.f1271i;
                    if (i6 == -1 && (dVar4 = sparseArray.get(i6)) != null) {
                        dVar.p(constraintAnchor$Type6, dVar4, constraintAnchor$Type12, ((ViewGroup.MarginLayoutParams) cVar).topMargin, cVar.f1285u);
                        constraintAnchor$Type7 = constraintAnchor$Type6;
                        constraintAnchor$Type8 = constraintAnchor$Type12;
                    }
                    i7 = cVar.f1272j;
                    if (i7 != -1) {
                        dVar8 = sparseArray.get(i7);
                        if (dVar8 != null) {
                            dVar.p(constraintAnchor$Type8, dVar8, constraintAnchor$Type7, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.f1287w);
                        }
                        constraintAnchor$Type9 = constraintAnchor$Type7;
                    } else {
                        constraintAnchor$Type9 = constraintAnchor$Type7;
                        i8 = cVar.f1274k;
                        if (i8 == -1 && (dVar5 = sparseArray.get(i8)) != null) {
                            dVar6 = dVar;
                            dVar6.p(constraintAnchor$Type8, dVar5, constraintAnchor$Type8, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.f1287w);
                        }
                        i9 = cVar.f1276l;
                        if (i9 != -1) {
                            view2 = this.mChildrenByIds.get(i9);
                            dVar7 = sparseArray.get(cVar.f1276l);
                            if (dVar7 != null && view2 != null && (view2.getLayoutParams() instanceof c)) {
                                c cVar2 = (c) view2.getLayoutParams();
                                cVar.X = true;
                                cVar2.X = true;
                                ConstraintAnchor$Type constraintAnchor$Type15 = ConstraintAnchor$Type.f1152e;
                                dVar6.h(constraintAnchor$Type15).b(dVar7.h(constraintAnchor$Type15), 0, -1, true);
                                dVar6.f10412w = true;
                                cVar2.f1277l0.f10412w = true;
                                dVar6.h(constraintAnchor$Type9).h();
                                dVar6.h(constraintAnchor$Type8).h();
                            }
                        }
                        f = 0.0f;
                        if (f9 >= 0.0f) {
                            dVar6.U = f9;
                        }
                        f3 = cVar.A;
                        if (f3 >= 0.0f) {
                            dVar6.V = f3;
                        }
                    }
                    dVar6 = dVar;
                    i9 = cVar.f1276l;
                    if (i9 != -1) {
                        view2 = this.mChildrenByIds.get(i9);
                        dVar7 = sparseArray.get(cVar.f1276l);
                        if (dVar7 != null) {
                            c cVar3 = (c) view2.getLayoutParams();
                            cVar.X = true;
                            cVar3.X = true;
                            ConstraintAnchor$Type constraintAnchor$Type16 = ConstraintAnchor$Type.f1152e;
                            dVar6.h(constraintAnchor$Type16).b(dVar7.h(constraintAnchor$Type16), 0, -1, true);
                            dVar6.f10412w = true;
                            cVar3.f1277l0.f10412w = true;
                            dVar6.h(constraintAnchor$Type9).h();
                            dVar6.h(constraintAnchor$Type8).h();
                        }
                    }
                    f = 0.0f;
                    if (f9 >= 0.0f) {
                        dVar6.U = f9;
                    }
                    f3 = cVar.A;
                    if (f3 >= 0.0f) {
                        dVar6.V = f3;
                    }
                }
                constraintAnchor$Type7 = constraintAnchor$Type6;
                constraintAnchor$Type8 = constraintAnchor$Type12;
                i7 = cVar.f1272j;
                if (i7 != -1) {
                    dVar8 = sparseArray.get(i7);
                    if (dVar8 != null) {
                        dVar.p(constraintAnchor$Type8, dVar8, constraintAnchor$Type7, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.f1287w);
                    }
                    constraintAnchor$Type9 = constraintAnchor$Type7;
                } else {
                    constraintAnchor$Type9 = constraintAnchor$Type7;
                    i8 = cVar.f1274k;
                    if (i8 == -1) {
                    }
                    i9 = cVar.f1276l;
                    if (i9 != -1) {
                        view2 = this.mChildrenByIds.get(i9);
                        dVar7 = sparseArray.get(cVar.f1276l);
                        if (dVar7 != null) {
                            c cVar4 = (c) view2.getLayoutParams();
                            cVar.X = true;
                            cVar4.X = true;
                            ConstraintAnchor$Type constraintAnchor$Type17 = ConstraintAnchor$Type.f1152e;
                            dVar6.h(constraintAnchor$Type17).b(dVar7.h(constraintAnchor$Type17), 0, -1, true);
                            dVar6.f10412w = true;
                            cVar4.f1277l0.f10412w = true;
                            dVar6.h(constraintAnchor$Type9).h();
                            dVar6.h(constraintAnchor$Type8).h();
                        }
                    }
                    f = 0.0f;
                    if (f9 >= 0.0f) {
                        dVar6.U = f9;
                    }
                    f3 = cVar.A;
                    if (f3 >= 0.0f) {
                        dVar6.V = f3;
                    }
                }
                dVar6 = dVar;
                i9 = cVar.f1276l;
                if (i9 != -1) {
                    view2 = this.mChildrenByIds.get(i9);
                    dVar7 = sparseArray.get(cVar.f1276l);
                    if (dVar7 != null) {
                        c cVar5 = (c) view2.getLayoutParams();
                        cVar.X = true;
                        cVar5.X = true;
                        ConstraintAnchor$Type constraintAnchor$Type18 = ConstraintAnchor$Type.f1152e;
                        dVar6.h(constraintAnchor$Type18).b(dVar7.h(constraintAnchor$Type18), 0, -1, true);
                        dVar6.f10412w = true;
                        cVar5.f1277l0.f10412w = true;
                        dVar6.h(constraintAnchor$Type9).h();
                        dVar6.h(constraintAnchor$Type8).h();
                    }
                }
                f = 0.0f;
                if (f9 >= 0.0f) {
                    dVar6.U = f9;
                }
                f3 = cVar.A;
                if (f3 >= 0.0f) {
                    dVar6.V = f3;
                }
            }
            constraintAnchor$Type2 = constraintAnchor$Type;
            constraintAnchor$Type3 = constraintAnchor$Type10;
            if (i17 != -1) {
                dVar10 = sparseArray.get(i17);
                if (dVar10 != null) {
                    dVar.p(constraintAnchor$Type3, dVar10, constraintAnchor$Type2, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i20);
                }
                constraintAnchor$Type4 = constraintAnchor$Type2;
            } else {
                constraintAnchor$Type4 = constraintAnchor$Type2;
                if (i18 != -1) {
                    dVar.p(constraintAnchor$Type3, dVar3, constraintAnchor$Type3, ((ViewGroup.MarginLayoutParams) cVar).rightMargin, i20);
                }
            }
            constraintAnchor$Type5 = constraintAnchor$Type3;
            i3 = cVar.f1269h;
            if (i3 != -1) {
                dVar9 = sparseArray.get(i3);
                if (dVar9 != null) {
                    constraintAnchor$Type6 = constraintAnchor$Type13;
                    dVar.p(constraintAnchor$Type6, dVar9, constraintAnchor$Type13, ((ViewGroup.MarginLayoutParams) cVar).topMargin, cVar.f1285u);
                } else {
                    constraintAnchor$Type6 = constraintAnchor$Type13;
                }
            } else {
                constraintAnchor$Type6 = constraintAnchor$Type13;
                i6 = cVar.f1271i;
                if (i6 == -1) {
                }
                i7 = cVar.f1272j;
                if (i7 != -1) {
                    dVar8 = sparseArray.get(i7);
                    if (dVar8 != null) {
                        dVar.p(constraintAnchor$Type8, dVar8, constraintAnchor$Type7, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.f1287w);
                    }
                    constraintAnchor$Type9 = constraintAnchor$Type7;
                } else {
                    constraintAnchor$Type9 = constraintAnchor$Type7;
                    i8 = cVar.f1274k;
                    if (i8 == -1) {
                    }
                    i9 = cVar.f1276l;
                    if (i9 != -1) {
                        view2 = this.mChildrenByIds.get(i9);
                        dVar7 = sparseArray.get(cVar.f1276l);
                        if (dVar7 != null) {
                            c cVar6 = (c) view2.getLayoutParams();
                            cVar.X = true;
                            cVar6.X = true;
                            ConstraintAnchor$Type constraintAnchor$Type19 = ConstraintAnchor$Type.f1152e;
                            dVar6.h(constraintAnchor$Type19).b(dVar7.h(constraintAnchor$Type19), 0, -1, true);
                            dVar6.f10412w = true;
                            cVar6.f1277l0.f10412w = true;
                            dVar6.h(constraintAnchor$Type9).h();
                            dVar6.h(constraintAnchor$Type8).h();
                        }
                    }
                    f = 0.0f;
                    if (f9 >= 0.0f) {
                        dVar6.U = f9;
                    }
                    f3 = cVar.A;
                    if (f3 >= 0.0f) {
                        dVar6.V = f3;
                    }
                }
                dVar6 = dVar;
                i9 = cVar.f1276l;
                if (i9 != -1) {
                    view2 = this.mChildrenByIds.get(i9);
                    dVar7 = sparseArray.get(cVar.f1276l);
                    if (dVar7 != null) {
                        c cVar7 = (c) view2.getLayoutParams();
                        cVar.X = true;
                        cVar7.X = true;
                        ConstraintAnchor$Type constraintAnchor$Type110 = ConstraintAnchor$Type.f1152e;
                        dVar6.h(constraintAnchor$Type110).b(dVar7.h(constraintAnchor$Type110), 0, -1, true);
                        dVar6.f10412w = true;
                        cVar7.f1277l0.f10412w = true;
                        dVar6.h(constraintAnchor$Type9).h();
                        dVar6.h(constraintAnchor$Type8).h();
                    }
                }
                f = 0.0f;
                if (f9 >= 0.0f) {
                    dVar6.U = f9;
                }
                f3 = cVar.A;
                if (f3 >= 0.0f) {
                    dVar6.V = f3;
                }
            }
            constraintAnchor$Type7 = constraintAnchor$Type6;
            constraintAnchor$Type8 = constraintAnchor$Type12;
            i7 = cVar.f1272j;
            if (i7 != -1) {
                dVar8 = sparseArray.get(i7);
                if (dVar8 != null) {
                    dVar.p(constraintAnchor$Type8, dVar8, constraintAnchor$Type7, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin, cVar.f1287w);
                }
                constraintAnchor$Type9 = constraintAnchor$Type7;
            } else {
                constraintAnchor$Type9 = constraintAnchor$Type7;
                i8 = cVar.f1274k;
                if (i8 == -1) {
                }
                i9 = cVar.f1276l;
                if (i9 != -1) {
                    view2 = this.mChildrenByIds.get(i9);
                    dVar7 = sparseArray.get(cVar.f1276l);
                    if (dVar7 != null) {
                        c cVar8 = (c) view2.getLayoutParams();
                        cVar.X = true;
                        cVar8.X = true;
                        ConstraintAnchor$Type constraintAnchor$Type111 = ConstraintAnchor$Type.f1152e;
                        dVar6.h(constraintAnchor$Type111).b(dVar7.h(constraintAnchor$Type111), 0, -1, true);
                        dVar6.f10412w = true;
                        cVar8.f1277l0.f10412w = true;
                        dVar6.h(constraintAnchor$Type9).h();
                        dVar6.h(constraintAnchor$Type8).h();
                    }
                }
                f = 0.0f;
                if (f9 >= 0.0f) {
                    dVar6.U = f9;
                }
                f3 = cVar.A;
                if (f3 >= 0.0f) {
                    dVar6.V = f3;
                }
            }
            dVar6 = dVar;
            i9 = cVar.f1276l;
            if (i9 != -1) {
                view2 = this.mChildrenByIds.get(i9);
                dVar7 = sparseArray.get(cVar.f1276l);
                if (dVar7 != null) {
                    c cVar9 = (c) view2.getLayoutParams();
                    cVar.X = true;
                    cVar9.X = true;
                    ConstraintAnchor$Type constraintAnchor$Type112 = ConstraintAnchor$Type.f1152e;
                    dVar6.h(constraintAnchor$Type112).b(dVar7.h(constraintAnchor$Type112), 0, -1, true);
                    dVar6.f10412w = true;
                    cVar9.f1277l0.f10412w = true;
                    dVar6.h(constraintAnchor$Type9).h();
                    dVar6.h(constraintAnchor$Type8).h();
                }
            }
            f = 0.0f;
            if (f9 >= 0.0f) {
                dVar6.U = f9;
            }
            f3 = cVar.A;
            if (f3 >= 0.0f) {
                dVar6.V = f3;
            }
        }
        if (z4 && ((i11 = cVar.P) != -1 || cVar.Q != -1)) {
            int i23 = cVar.Q;
            dVar6.P = i11;
            dVar6.Q = i23;
        }
        boolean z6 = cVar.V;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1157b;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1156a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1159d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.f1158c;
        if (z6) {
            dVar6.x(constraintWidget$DimensionBehaviour2);
            dVar6.z(((ViewGroup.MarginLayoutParams) cVar).width);
            if (((ViewGroup.MarginLayoutParams) cVar).width == -2) {
                dVar6.x(constraintWidget$DimensionBehaviour);
            }
        } else if (((ViewGroup.MarginLayoutParams) cVar).width == -1) {
            if (cVar.S) {
                dVar6.x(constraintWidget$DimensionBehaviour4);
            } else {
                dVar6.x(constraintWidget$DimensionBehaviour3);
            }
            dVar6.h(constraintAnchor$Type4).f10384e = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
            dVar6.h(constraintAnchor$Type5).f10384e = ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
        } else {
            dVar6.x(constraintWidget$DimensionBehaviour4);
            dVar6.z(0);
        }
        if (cVar.W) {
            dVar6.y(constraintWidget$DimensionBehaviour2);
            dVar6.w(((ViewGroup.MarginLayoutParams) cVar).height);
            if (((ViewGroup.MarginLayoutParams) cVar).height == -2) {
                dVar6.y(constraintWidget$DimensionBehaviour);
            }
        } else if (((ViewGroup.MarginLayoutParams) cVar).height == -1) {
            if (cVar.T) {
                dVar6.y(constraintWidget$DimensionBehaviour4);
            } else {
                dVar6.y(constraintWidget$DimensionBehaviour3);
            }
            dVar6.h(constraintAnchor$Type9).f10384e = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
            dVar6.h(constraintAnchor$Type8).f10384e = ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
        } else {
            dVar6.y(constraintWidget$DimensionBehaviour4);
            dVar6.w(0);
        }
        String str = cVar.B;
        if (str == null || str.length() == 0) {
            dVar6.N = f;
        } else {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                i10 = 0;
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST)) {
                    i12 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i12 = 1;
                }
                i10 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i10);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    } else {
                        fAbs = f;
                    }
                } else {
                    String strSubstring3 = str.substring(i10, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                        fAbs = f;
                    } else {
                        float f11 = Float.parseFloat(strSubstring3);
                        float f12 = Float.parseFloat(strSubstring4);
                        if (f11 <= f || f12 <= f) {
                            fAbs = f;
                        } else {
                            fAbs = i12 == 1 ? Math.abs(f12 / f11) : Math.abs(f11 / f12);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
            if (fAbs > f) {
                dVar6.N = fAbs;
                dVar6.O = i12;
            }
        }
        float f13 = cVar.D;
        float[] fArr = dVar6.f10389b0;
        fArr[0] = f13;
        fArr[1] = cVar.E;
        dVar6.Z = cVar.F;
        dVar6.f10387a0 = cVar.G;
        int i24 = cVar.H;
        int i25 = cVar.J;
        int i26 = cVar.L;
        float f14 = cVar.N;
        dVar6.f10400j = i24;
        dVar6.m = i25;
        if (i26 == Integer.MAX_VALUE) {
            i26 = 0;
        }
        dVar6.f10403n = i26;
        dVar6.f10404o = f14;
        if (f14 > f && f14 < 1.0f && i24 == 0) {
            dVar6.f10400j = 2;
        }
        int i27 = cVar.I;
        int i28 = cVar.K;
        int i29 = cVar.M;
        float f15 = cVar.O;
        dVar6.f10401k = i27;
        dVar6.f10405p = i28;
        dVar6.f10406q = i29 != Integer.MAX_VALUE ? i29 : 0;
        dVar6.f10407r = f15;
        if (f15 <= f || f15 >= 1.0f || i27 != 0) {
            return;
        }
        dVar6.f10401k = 2;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    public final void d(AttributeSet attributeSet, int i3) {
        u.e eVar = this.mLayoutWidget;
        eVar.W = this;
        d dVar = this.mMeasurer;
        eVar.f10418j0 = dVar;
        eVar.i0.f = dVar;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f1392b, i3, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == 9) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 10) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 7) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 8) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 89) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 38) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        m mVar = new m();
                        this.mConstraintSet = mVar;
                        mVar.j(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        u.e eVar2 = this.mLayoutWidget;
        int i7 = this.mOptimizationLevel;
        eVar2.f10427s0 = i7;
        t.e.f10161p = (i7 & GattError.GATT_CONN_CANCEL) == 256;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                this.mConstraintHelpers.get(i3).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i7 = Integer.parseInt(strArrSplit[0]);
                        int i8 = Integer.parseInt(strArrSplit[1]);
                        int i9 = Integer.parseInt(strArrSplit[2]);
                        int i10 = (int) ((i7 / 1080.0f) * width);
                        int i11 = (int) ((i8 / 1920.0f) * height);
                        int i12 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i10;
                        float f3 = i11;
                        float f7 = i10 + ((int) ((i9 / 1080.0f) * width));
                        canvas.drawLine(f, f3, f7, f3, paint);
                        float f8 = i11 + i12;
                        canvas.drawLine(f7, f3, f7, f8, paint);
                        canvas.drawLine(f7, f8, f, f8, paint);
                        canvas.drawLine(f, f8, f, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f3, f7, f8, paint);
                        canvas.drawLine(f, f8, f7, f3, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(t.f fVar) {
        this.mLayoutWidget.f10420l0.getClass();
    }

    @Override // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    public Object getDesignInformation(int i3, Object obj) {
        if (i3 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.f10427s0;
    }

    public View getViewById(int i3) {
        return this.mChildrenByIds.get(i3);
    }

    public final u.d getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((c) view.getLayoutParams()).f1277l0;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i3) {
        if (i3 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new g(getContext(), this, i3);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            c cVar = (c) childAt.getLayoutParams();
            u.d dVar = cVar.f1277l0;
            if ((childAt.getVisibility() != 8 || cVar.Y || cVar.Z || zIsInEditMode) && !cVar.f1257a0) {
                int iN = dVar.n();
                int iO = dVar.o();
                int iM = dVar.m() + iN;
                int iJ = dVar.j() + iO;
                childAt.layout(iN, iO, iM, iJ);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iN, iO, iM, iJ);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.mConstraintHelpers.get(i10).j();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i6) {
        boolean z4;
        String str;
        int iD;
        u.d dVar;
        this.mOnMeasureWidthMeasureSpec = i3;
        this.mOnMeasureHeightMeasureSpec = i6;
        this.mLayoutWidget.f10419k0 = isRtl();
        if (this.mDirtyHierarchy) {
            int i7 = 0;
            this.mDirtyHierarchy = false;
            int childCount = getChildCount();
            int i8 = 0;
            while (true) {
                if (i8 >= childCount) {
                    z4 = false;
                    break;
                } else {
                    if (getChildAt(i8).isLayoutRequested()) {
                        z4 = true;
                        break;
                    }
                    i8++;
                }
            }
            if (z4) {
                boolean zIsInEditMode = isInEditMode();
                int childCount2 = getChildCount();
                for (int i9 = 0; i9 < childCount2; i9++) {
                    u.d viewWidget = getViewWidget(getChildAt(i9));
                    if (viewWidget != null) {
                        viewWidget.t();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i10 = 0; i10 < childCount2; i10++) {
                        View childAt = getChildAt(i10);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                dVar = this.mLayoutWidget;
                            } else {
                                View viewFindViewById = this.mChildrenByIds.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                dVar = viewFindViewById == this ? this.mLayoutWidget : viewFindViewById == null ? null : ((c) viewFindViewById.getLayoutParams()).f1277l0;
                            }
                            dVar.Y = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i11 = 0; i11 < childCount2; i11++) {
                        View childAt2 = getChildAt(i11);
                        if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                            this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                m mVar = this.mConstraintSet;
                if (mVar != null) {
                    mVar.c(this);
                }
                this.mLayoutWidget.f10416g0.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    int i12 = 0;
                    while (i12 < size) {
                        ConstraintHelper constraintHelper = this.mConstraintHelpers.get(i12);
                        HashMap map = constraintHelper.f1242g;
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.f1241e);
                        }
                        u.i iVar = constraintHelper.f1240d;
                        if (iVar != null) {
                            iVar.f10466h0 = i7;
                            Arrays.fill(iVar.f10465g0, obj);
                            for (int i13 = i7; i13 < constraintHelper.f1238b; i13++) {
                                int i14 = constraintHelper.f1237a[i13];
                                View viewById = getViewById(i14);
                                if (viewById == null && (iD = constraintHelper.d(this, (str = (String) map.get(Integer.valueOf(i14))))) != 0) {
                                    constraintHelper.f1237a[i13] = iD;
                                    map.put(Integer.valueOf(iD), str);
                                    viewById = getViewById(iD);
                                }
                                View view = viewById;
                                if (view != null) {
                                    constraintHelper.f1240d.C(getViewWidget(view));
                                }
                            }
                            constraintHelper.f1240d.D();
                        }
                        i12++;
                        i7 = 0;
                        obj = null;
                    }
                }
                for (int i15 = 0; i15 < childCount2; i15++) {
                    View childAt3 = getChildAt(i15);
                    if (childAt3 instanceof Placeholder) {
                        Placeholder placeholder = (Placeholder) childAt3;
                        if (placeholder.f1244a == -1 && !placeholder.isInEditMode()) {
                            placeholder.setVisibility(placeholder.f1246c);
                        }
                        View viewFindViewById2 = findViewById(placeholder.f1244a);
                        placeholder.f1245b = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((c) viewFindViewById2.getLayoutParams()).f1257a0 = true;
                            placeholder.f1245b.setVisibility(0);
                            placeholder.setVisibility(0);
                        }
                    }
                }
                this.mTempMapIdToWidget.clear();
                int i16 = 0;
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i17 = 0; i17 < childCount2; i17++) {
                    View childAt4 = getChildAt(i17);
                    this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
                }
                while (i16 < childCount2) {
                    boolean z6 = zIsInEditMode;
                    View childAt5 = getChildAt(i16);
                    u.d viewWidget2 = getViewWidget(childAt5);
                    if (viewWidget2 != null) {
                        c cVar = (c) childAt5.getLayoutParams();
                        u.e eVar = this.mLayoutWidget;
                        eVar.f10416g0.add(viewWidget2);
                        u.d dVar2 = viewWidget2.K;
                        if (dVar2 != null) {
                            ((u.e) dVar2).f10416g0.remove(viewWidget2);
                            viewWidget2.K = null;
                        }
                        viewWidget2.K = eVar;
                        applyConstraintsFromLayoutParams(z6, childAt5, viewWidget2, cVar, this.mTempMapIdToWidget);
                    }
                    i16++;
                    zIsInEditMode = z6;
                }
            }
            if (z4) {
                this.mLayoutWidget.G();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i3, i6);
        int iM = this.mLayoutWidget.m();
        int iJ = this.mLayoutWidget.j();
        u.e eVar2 = this.mLayoutWidget;
        resolveMeasuredDimension(i3, i6, iM, iJ, eVar2.t0, eVar2.f10428u0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        u.d viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof u.h)) {
            c cVar = (c) view.getLayoutParams();
            u.h hVar = new u.h();
            cVar.f1277l0 = hVar;
            cVar.Y = true;
            hVar.C(cVar.R);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.l();
            ((c) view.getLayoutParams()).Z = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        u.d viewWidget = getViewWidget(view);
        this.mLayoutWidget.f10416g0.remove(viewWidget);
        viewWidget.K = null;
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i3) {
        this.mConstraintLayoutSpec = new g(getContext(), this, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i3, int i6, int i7, int i8, boolean z4, boolean z6) {
        d dVar = this.mMeasurer;
        int i9 = dVar.f1295e;
        int iResolveSizeAndState = View.resolveSizeAndState(i7 + dVar.f1294d, i3, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i8 + i9, i6, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z4) {
            iMin |= 16777216;
        }
        if (z6) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0096  */
    /* JADX WARN: Code duplicated, block: B:13:0x0099  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:156:0x0306  */
    /* JADX WARN: Code duplicated, block: B:158:0x030f A[LOOP:11: B:157:0x030d->B:158:0x030f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x034e  */
    /* JADX WARN: Code duplicated, block: B:163:0x036a  */
    /* JADX WARN: Code duplicated, block: B:165:0x0372  */
    /* JADX WARN: Code duplicated, block: B:167:0x0377  */
    /* JADX WARN: Code duplicated, block: B:169:0x0381 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0383  */
    /* JADX WARN: Code duplicated, block: B:171:0x0385  */
    /* JADX WARN: Code duplicated, block: B:173:0x0388  */
    /* JADX WARN: Code duplicated, block: B:174:0x038a  */
    /* JADX WARN: Code duplicated, block: B:176:0x038f  */
    /* JADX WARN: Code duplicated, block: B:178:0x039f  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:186:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:188:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:206:0x0408  */
    /* JADX WARN: Code duplicated, block: B:208:0x0410  */
    /* JADX WARN: Code duplicated, block: B:211:0x0417  */
    /* JADX WARN: Code duplicated, block: B:213:0x0432  */
    /* JADX WARN: Code duplicated, block: B:216:0x0442  */
    /* JADX WARN: Code duplicated, block: B:221:0x045c  */
    /* JADX WARN: Code duplicated, block: B:223:0x045f A[LOOP:5: B:222:0x045d->B:223:0x045f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x046f  */
    /* JADX WARN: Code duplicated, block: B:227:0x047d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0482  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:231:0x048a  */
    /* JADX WARN: Code duplicated, block: B:233:0x048d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0494  */
    /* JADX WARN: Code duplicated, block: B:237:0x0496  */
    /* JADX WARN: Code duplicated, block: B:241:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:243:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:244:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:246:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:248:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:253:0x051d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0522  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:264:0x056a  */
    /* JADX WARN: Code duplicated, block: B:266:0x056e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0578  */
    /* JADX WARN: Code duplicated, block: B:272:0x0582  */
    /* JADX WARN: Code duplicated, block: B:278:0x0590  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:285:0x05a5 A[PHI: r18
  0x05a5: PHI (r18v6 int) = (r18v4 int), (r18v4 int), (r18v4 int), (r18v7 int) binds: [B:276:0x058d, B:284:0x05a3, B:281:0x059e, B:271:0x057d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:288:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:290:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:295:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:297:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:303:0x061a  */
    /* JADX WARN: Code duplicated, block: B:309:0x0632  */
    /* JADX WARN: Code duplicated, block: B:312:0x0641  */
    /* JADX WARN: Code duplicated, block: B:314:0x064a  */
    /* JADX WARN: Code duplicated, block: B:315:0x064f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0657  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:320:0x065d  */
    /* JADX WARN: Code duplicated, block: B:322:0x0663  */
    /* JADX WARN: Code duplicated, block: B:325:0x066d  */
    /* JADX WARN: Code duplicated, block: B:326:0x066f  */
    /* JADX WARN: Code duplicated, block: B:329:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:360:0x044f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x044f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x0559 A[EDGE_INSN: B:363:0x0559->B:261:0x0559 BREAK  A[LOOP:6: B:239:0x04b2->B:260:0x0548], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0637 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x061f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0110  */
    /* JADX WARN: Code duplicated, block: B:60:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x011a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x012d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:70:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x0151  */
    /* JADX WARN: Code duplicated, block: B:73:0x0154  */
    /* JADX WARN: Code duplicated, block: B:75:0x0158  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [v.e] */
    /* JADX WARN: Type inference failed for: r10v39, types: [int] */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r5v16, types: [u.d, u.e] */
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
    public void resolveSystem(u.e eVar, int i3, int i6, int i7) {
        int i8;
        int i9;
        ?? r3;
        u0 u0Var;
        u.e eVar2;
        ArrayList arrayList;
        int size;
        int iM;
        int iJ;
        boolean z4;
        boolean z6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        int i10;
        boolean z7;
        boolean z8;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        d dVar;
        u0 u0Var2;
        int i11;
        int i12;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        boolean zE;
        int i13;
        u0 u0Var3;
        int i14;
        int size2;
        int i15;
        int i16;
        boolean z9;
        int i17;
        boolean z10;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr;
        boolean z11;
        boolean z12;
        int iMax;
        int iMax2;
        int i18;
        boolean zH;
        ConstraintAnchor$Type constraintAnchor$Type;
        ConstraintAnchor$Type constraintAnchor$Type2;
        boolean z13;
        d dVar2;
        ArrayList arrayList2;
        boolean z14;
        int i19;
        boolean z15;
        int i20;
        u.d dVar3;
        int i21;
        int iM2;
        int iJ2;
        int i22;
        int i23;
        int iM3;
        d dVar4;
        int iJ3;
        u.d dVar5;
        boolean z16;
        int iM4;
        boolean z17;
        int iJ4;
        d dVar6;
        boolean zH2;
        int iM5;
        int iJ5;
        int size3;
        d dVar7;
        int i24;
        ConstraintLayout constraintLayout;
        int childCount;
        int i25;
        int size4;
        int i26;
        View childAt;
        Placeholder placeholder;
        c cVar;
        u.d dVar8;
        u.d dVar9;
        u.d dVar10;
        u.d dVar11;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        u0 u0Var4;
        int iMin;
        int iMin2;
        int i27;
        boolean z18;
        u.e eVar3;
        int i28;
        int i29;
        int i30;
        ArrayList arrayList3;
        int size5;
        int i31;
        boolean z19;
        boolean z20;
        ?? r10;
        int i32;
        boolean z21;
        int i33;
        u.d dVar12;
        int i34;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2;
        boolean z22;
        boolean z23;
        boolean z24;
        int mode = View.MeasureSpec.getMode(i6);
        int size6 = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size7 = View.MeasureSpec.getSize(i7);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i35 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        d dVar13 = this.mMeasurer;
        dVar13.f1292b = iMax3;
        dVar13.f1293c = iMax4;
        dVar13.f1294d = paddingWidth;
        dVar13.f1295e = i35;
        dVar13.f = i6;
        dVar13.f1296g = i7;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 > 0 || iMax6 > 0) {
            if (!isRtl()) {
            }
            i8 = size6 - paddingWidth;
            i9 = size7 - i35;
            setSelfDimensionBehaviour(eVar, mode, i8, mode2, i9);
            eVar.f10421m0 = iMax6;
            r3 = eVar.i0;
            eVar.f10422n0 = iMax3;
            u0Var = eVar.f10417h0;
            eVar2 = (u.e) u0Var.f424d;
            arrayList = (ArrayList) u0Var.f422b;
            d dVar14 = eVar.f10418j0;
            size = eVar.f10416g0.size();
            iM = eVar.m();
            iJ = eVar.j();
            boolean z25 = false;
            if ((i3 & 128) == 128) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4 || (i3 & 64) == 64) {
                z6 = true;
            } else {
                z6 = false;
            }
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
            boolean z26 = z6;
            if (z6) {
                i33 = 0;
                while (true) {
                    i10 = size;
                    if (i33 < size) {
                        dVar12 = (u.d) eVar.f10416g0.get(i33);
                        i34 = i33;
                        constraintWidget$DimensionBehaviourArr2 = dVar12.J;
                        if (constraintWidget$DimensionBehaviourArr2[0] == constraintWidget$DimensionBehaviour) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22 || !z23 || dVar12.N <= 0.0f) {
                            z24 = false;
                        } else {
                            z24 = true;
                        }
                        if ((dVar12.r() || !z24) && !((dVar12.s() && z24) || (dVar12 instanceof u.g) || dVar12.r() || dVar12.s())) {
                            i33 = i34 + 1;
                            size = i10;
                        } else {
                            z7 = false;
                        }
                    }
                    z8 = z7 & ((mode != 1073741824 && mode2 == 1073741824) || z4);
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1157b;
                    constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1156a;
                    dVar = dVar14;
                    if (z8) {
                        iMin = Math.min(eVar.f10410u[0], i8);
                        iMin2 = Math.min(eVar.f10410u[1], i9);
                        i27 = 1073741824;
                        if (mode == 1073741824) {
                            if (eVar.m() != iMin) {
                                eVar.z(iMin);
                                z18 = true;
                                r3.f10617b = true;
                            } else {
                                z18 = true;
                            }
                            i27 = 1073741824;
                        } else {
                            z18 = true;
                        }
                        if (mode2 == i27) {
                            if (eVar.j() != iMin2) {
                                eVar.w(iMin2);
                                r3.f10617b = z18;
                            }
                            i27 = 1073741824;
                        }
                        if (mode == i27 || mode2 != i27) {
                            u0Var2 = u0Var;
                            eVar2 = eVar2;
                            arrayList = arrayList;
                            i11 = iM;
                            i12 = iJ;
                            constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                            eVar3 = r3.f10616a;
                            if (r3.f10617b) {
                                arrayList3 = eVar3.f10416g0;
                                size5 = arrayList3.size();
                                i31 = 0;
                                while (i31 < size5) {
                                    Object obj = arrayList3.get(i31);
                                    i31++;
                                    u.d dVar15 = (u.d) obj;
                                    dVar15.f10386a = false;
                                    androidx.constraintlayout.solver.widgets.analyzer.d dVar16 = dVar15.f10392d;
                                    dVar16.f1190e.f1180j = false;
                                    dVar16.f1191g = false;
                                    dVar16.n();
                                    androidx.constraintlayout.solver.widgets.analyzer.e eVar4 = dVar15.f10394e;
                                    eVar4.f1190e.f1180j = false;
                                    eVar4.f1191g = false;
                                    eVar4.m();
                                }
                                i28 = 0;
                                eVar3.f10386a = false;
                                androidx.constraintlayout.solver.widgets.analyzer.d dVar17 = eVar3.f10392d;
                                dVar17.f1190e.f1180j = false;
                                dVar17.f1191g = false;
                                dVar17.n();
                                androidx.constraintlayout.solver.widgets.analyzer.e eVar5 = eVar3.f10394e;
                                eVar5.f1190e.f1180j = false;
                                eVar5.f1191g = false;
                                eVar5.m();
                                r3.c();
                            } else {
                                i28 = 0;
                            }
                            r3.b(r3.f10619d);
                            eVar3.P = i28;
                            eVar3.Q = i28;
                            eVar3.f10392d.f1192h.d(i28);
                            eVar3.f10394e.f1192h.d(i28);
                            i29 = 1073741824;
                            if (mode == 1073741824) {
                                zE = eVar.E(i28, z4);
                                i13 = 1;
                            } else {
                                zE = true;
                                i13 = 0;
                            }
                            i30 = mode2;
                            if (i30 == 1073741824) {
                                zE &= eVar.E(1, z4);
                                i13++;
                            }
                        } else {
                            ArrayList arrayList4 = r3.f10620e;
                            ?? r6 = r3.f10616a;
                            if (r3.f10617b || r3.f10618c) {
                                ArrayList arrayList5 = r6.f10416g0;
                                int size8 = arrayList5.size();
                                int i36 = 0;
                                while (i36 < size8) {
                                    Object obj2 = arrayList5.get(i36);
                                    int i37 = i36 + 1;
                                    u.d dVar18 = (u.d) obj2;
                                    dVar18.f10386a = z25;
                                    dVar18.f10392d.n();
                                    dVar18.f10394e.m();
                                    size8 = size8;
                                    i36 = i37;
                                    z25 = false;
                                }
                                boolean z27 = z25;
                                r6.f10386a = z27;
                                r6.f10392d.n();
                                r6.f10394e.m();
                                r3.f10618c = z27;
                                r10 = z27;
                            } else {
                                r10 = 0;
                            }
                            r3.b(r3.f10619d);
                            r6.P = r10;
                            androidx.constraintlayout.solver.widgets.analyzer.e eVar6 = r6.f10394e;
                            androidx.constraintlayout.solver.widgets.analyzer.d dVar19 = r6.f10392d;
                            r6.Q = r10;
                            i11 = iM;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI2 = r6.i(r10);
                            i12 = iJ;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI3 = r6.i(1);
                            if (r3.f10617b) {
                                r3.c();
                            }
                            int iN = r6.n();
                            u0Var2 = u0Var;
                            int iO = r6.o();
                            constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                            androidx.constraintlayout.solver.widgets.analyzer.a aVar = dVar19.f1192h;
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar = dVar19.f1190e;
                            aVar.d(iN);
                            androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = eVar6.f1192h;
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar2 = eVar6.f1190e;
                            aVar2.d(iO);
                            r3.g();
                            if (constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourI3 == constraintWidget$DimensionBehaviour2) {
                                if (z4) {
                                    int size9 = arrayList4.size();
                                    i32 = iO;
                                    int i38 = 0;
                                    while (i38 < size9) {
                                        Object obj3 = arrayList4.get(i38);
                                        i38++;
                                        if (!((androidx.constraintlayout.solver.widgets.analyzer.f) obj3).k()) {
                                            z4 = false;
                                            break;
                                        }
                                    }
                                } else {
                                    i32 = iO;
                                }
                                if (z4 && constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour2) {
                                    r6.x(constraintWidget$DimensionBehaviour3);
                                    r6.z(r3.d(r6, 0));
                                    bVar.d(r6.m());
                                }
                                if (z4 && constraintWidget$DimensionBehaviourI3 == constraintWidget$DimensionBehaviour2) {
                                    r6.y(constraintWidget$DimensionBehaviour3);
                                    r6.w(r3.d(r6, 1));
                                    bVar2.d(r6.j());
                                }
                            } else {
                                i32 = iO;
                            }
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = r6.J[0];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.f1159d;
                            if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7) {
                                int iM6 = r6.m() + iN;
                                dVar19.f1193i.d(iM6);
                                bVar.d(iM6 - iN);
                                r3.g();
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = r6.J[1];
                                if (constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour7) {
                                    int iJ6 = r6.j() + i32;
                                    eVar6.f1193i.d(iJ6);
                                    bVar2.d(iJ6 - i32);
                                }
                                r3.g();
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            int size10 = arrayList4.size();
                            int i39 = 0;
                            while (i39 < size10) {
                                Object obj4 = arrayList4.get(i39);
                                i39++;
                                androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) obj4;
                                if (fVar.f1187b != r6 || fVar.f1191g) {
                                    fVar.e();
                                }
                            }
                            int size11 = arrayList4.size();
                            int i40 = 0;
                            while (true) {
                                if (i40 >= size11) {
                                    zE = true;
                                    break;
                                }
                                Object obj5 = arrayList4.get(i40);
                                i40++;
                                androidx.constraintlayout.solver.widgets.analyzer.f fVar2 = (androidx.constraintlayout.solver.widgets.analyzer.f) obj5;
                                if (z21 || fVar2.f1187b != r6) {
                                    if (!fVar2.f1192h.f1180j || ((!fVar2.f1193i.f1180j && !(fVar2 instanceof v.f)) || (!fVar2.f1190e.f1180j && !(fVar2 instanceof v.c) && !(fVar2 instanceof v.f)))) {
                                        zE = false;
                                        break;
                                    }
                                }
                            }
                            r6.x(constraintWidget$DimensionBehaviourI2);
                            r6.y(constraintWidget$DimensionBehaviourI3);
                            i30 = mode2;
                            i13 = 2;
                            i29 = 1073741824;
                        }
                        if (zE) {
                            if (mode == i29) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (i30 == i29) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            eVar.A(z19, z20);
                        }
                    } else {
                        u0Var2 = u0Var;
                        eVar2 = eVar2;
                        arrayList = arrayList;
                        i11 = iM;
                        i12 = iJ;
                        constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                        zE = false;
                        i13 = 0;
                    }
                    if (zE || i13 != 2) {
                        if (i10 > 0) {
                            size3 = eVar.f10416g0.size();
                            dVar7 = eVar.f10418j0;
                            i24 = 0;
                            while (i24 < size3) {
                                dVar11 = (u.d) eVar.f10416g0.get(i24);
                                if ((dVar11 instanceof u.h) && !(dVar11.f10392d.f1190e.f1180j && dVar11.f10394e.f1190e.f1180j)) {
                                    constraintWidget$DimensionBehaviourI = dVar11.i(0);
                                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI4 = dVar11.i(1);
                                    constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                                    if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour5 || dVar11.f10400j == 1 || constraintWidget$DimensionBehaviourI4 != constraintWidget$DimensionBehaviour5 || dVar11.f10401k == 1) {
                                        u0Var4 = u0Var2;
                                        u0Var4.H(dVar7, dVar11, false);
                                    } else {
                                        u0Var4 = u0Var2;
                                    }
                                } else {
                                    u0Var4 = u0Var2;
                                    constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                                }
                                i24++;
                                u0Var2 = u0Var4;
                                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour5;
                            }
                            u0Var3 = u0Var2;
                            constraintLayout = dVar7.f1291a;
                            childCount = constraintLayout.getChildCount();
                            for (i25 = 0; i25 < childCount; i25++) {
                                childAt = constraintLayout.getChildAt(i25);
                                if (childAt instanceof Placeholder) {
                                    placeholder = (Placeholder) childAt;
                                    if (placeholder.f1245b == null) {
                                        c cVar2 = (c) placeholder.getLayoutParams();
                                        cVar = (c) placeholder.f1245b.getLayoutParams();
                                        dVar8 = cVar.f1277l0;
                                        dVar8.X = 0;
                                        dVar9 = cVar2.f1277l0;
                                        if (dVar9.J[0] != constraintWidget$DimensionBehaviour3) {
                                            dVar9.z(dVar8.m());
                                        }
                                        dVar10 = cVar2.f1277l0;
                                        if (dVar10.J[1] != constraintWidget$DimensionBehaviour3) {
                                            dVar10.w(cVar.f1277l0.j());
                                        }
                                        cVar.f1277l0.X = 8;
                                    }
                                }
                            }
                            size4 = constraintLayout.mConstraintHelpers.size();
                            if (size4 > 0) {
                                for (i26 = 0; i26 < size4; i26++) {
                                    ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i26)).getClass();
                                }
                            }
                        } else {
                            u0Var3 = u0Var2;
                        }
                        i14 = eVar.f10427s0;
                        size2 = arrayList.size();
                        i15 = i11;
                        i16 = i12;
                        if (i10 > 0) {
                            u0Var3.M(eVar, i15, i16);
                        }
                        if (size2 > 0) {
                            constraintWidget$DimensionBehaviourArr = eVar.J;
                            z9 = false;
                            if (constraintWidget$DimensionBehaviourArr[0] == constraintWidget$DimensionBehaviour2) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            u.e eVar7 = eVar2;
                            iMax = Math.max(eVar.m(), eVar7.S);
                            iMax2 = Math.max(eVar.j(), eVar7.T);
                            i18 = 0;
                            zH = false;
                            while (true) {
                                constraintAnchor$Type = ConstraintAnchor$Type.f1151d;
                                constraintAnchor$Type2 = ConstraintAnchor$Type.f1150c;
                                if (i18 < size2) {
                                    break;
                                }
                                ArrayList arrayList6 = arrayList;
                                dVar5 = (u.d) arrayList6.get(i18);
                                z16 = z12;
                                if (dVar5 instanceof u.g) {
                                    iM4 = dVar5.m();
                                    z17 = z11;
                                    iJ4 = dVar5.j();
                                    dVar6 = dVar;
                                    zH2 = zH | u0Var3.H(dVar6, dVar5, true);
                                    iM5 = dVar5.m();
                                    iJ5 = dVar5.j();
                                    if (iM5 != iM4) {
                                        dVar5.z(iM5);
                                        if (z17 && dVar5.n() + dVar5.L > iMax) {
                                            iMax = Math.max(iMax, dVar5.h(constraintAnchor$Type2).c() + dVar5.n() + dVar5.L);
                                        }
                                        zH2 = true;
                                    }
                                    if (iJ5 != iJ4) {
                                        dVar5.w(iJ5);
                                        if (z16 && dVar5.o() + dVar5.M > iMax2) {
                                            iMax2 = Math.max(iMax2, dVar5.h(constraintAnchor$Type).c() + dVar5.o() + dVar5.M);
                                        }
                                        zH2 = true;
                                    }
                                    zH = zH2 | ((u.g) dVar5).f10450o0;
                                } else {
                                    z17 = z11;
                                    dVar6 = dVar;
                                }
                                z12 = z16;
                                dVar = dVar6;
                                z11 = z17;
                                i14 = i14;
                                i18++;
                                arrayList = arrayList6;
                            }
                            int i41 = i14;
                            z13 = z12;
                            dVar2 = dVar;
                            arrayList2 = arrayList;
                            z14 = z11;
                            i19 = 0;
                            while (i19 < 2) {
                                i20 = 0;
                                while (i20 < size2) {
                                    dVar3 = (u.d) arrayList2.get(i20);
                                    if (((dVar3 instanceof u.i) || (dVar3 instanceof u.g)) && !(dVar3 instanceof u.h)) {
                                        i21 = i19;
                                        if (dVar3.X == 8 && ((!dVar3.f10392d.f1190e.f1180j || !dVar3.f10394e.f1190e.f1180j) && !(dVar3 instanceof u.g))) {
                                            iM2 = dVar3.m();
                                            iJ2 = dVar3.j();
                                            i22 = size2;
                                            int i42 = dVar3.R;
                                            i23 = i20;
                                            zH |= u0Var3.H(dVar2, dVar3, true);
                                            iM3 = dVar3.m();
                                            dVar4 = dVar2;
                                            iJ3 = dVar3.j();
                                            if (iM3 != iM2) {
                                                dVar3.z(iM3);
                                                if (z14 && dVar3.n() + dVar3.L > iMax) {
                                                    iMax = Math.max(iMax, dVar3.h(constraintAnchor$Type2).c() + dVar3.n() + dVar3.L);
                                                }
                                                zH = true;
                                            }
                                            if (iJ3 != iJ2) {
                                                dVar3.w(iJ3);
                                                if (z13 && dVar3.o() + dVar3.M > iMax2) {
                                                    iMax2 = Math.max(iMax2, dVar3.h(constraintAnchor$Type).c() + dVar3.o() + dVar3.M);
                                                }
                                                zH = true;
                                            }
                                            if (!dVar3.f10412w && i42 != dVar3.R) {
                                                zH = true;
                                            }
                                        }
                                        i20 = i23 + 1;
                                        i19 = i21;
                                        size2 = i22;
                                        dVar2 = dVar4;
                                    } else {
                                        i21 = i19;
                                    }
                                    i22 = size2;
                                    i23 = i20;
                                    dVar4 = dVar2;
                                    i20 = i23 + 1;
                                    i19 = i21;
                                    size2 = i22;
                                    dVar2 = dVar4;
                                }
                                int i43 = i19;
                                int i44 = size2;
                                d dVar20 = dVar2;
                                if (zH) {
                                    u0Var3.M(eVar, i15, i16);
                                    zH = false;
                                }
                                i19 = i43 + 1;
                                size2 = i44;
                                dVar2 = dVar20;
                            }
                            if (zH) {
                                u0Var3.M(eVar, i15, i16);
                                if (eVar.m() < iMax) {
                                    eVar.z(iMax);
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                if (eVar.j() < iMax2) {
                                    eVar.w(iMax2);
                                    z15 = true;
                                }
                                if (z15) {
                                    u0Var3.M(eVar, i15, i16);
                                }
                            }
                            i17 = i41;
                        } else {
                            z9 = false;
                            i17 = i14;
                        }
                        eVar.f10427s0 = i17;
                        if ((i17 & GattError.GATT_CONN_CANCEL) == 256) {
                            z10 = true;
                        } else {
                            z10 = z9;
                        }
                        t.e.f10161p = z10;
                    }
                    return;
                }
            }
            i10 = size;
            z7 = z26;
            z8 = z7 & ((mode != 1073741824 && mode2 == 1073741824) || z4);
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1157b;
            constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1156a;
            dVar = dVar14;
            if (z8) {
                iMin = Math.min(eVar.f10410u[0], i8);
                iMin2 = Math.min(eVar.f10410u[1], i9);
                i27 = 1073741824;
                if (mode == 1073741824) {
                    if (eVar.m() != iMin) {
                        eVar.z(iMin);
                        z18 = true;
                        r3.f10617b = true;
                    } else {
                        z18 = true;
                    }
                    i27 = 1073741824;
                } else {
                    z18 = true;
                }
                if (mode2 == i27) {
                    if (eVar.j() != iMin2) {
                        eVar.w(iMin2);
                        r3.f10617b = z18;
                    }
                    i27 = 1073741824;
                }
                if (mode == i27) {
                    u0Var2 = u0Var;
                    eVar2 = eVar2;
                    arrayList = arrayList;
                    i11 = iM;
                    i12 = iJ;
                    constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                    eVar3 = r3.f10616a;
                    if (r3.f10617b) {
                        arrayList3 = eVar3.f10416g0;
                        size5 = arrayList3.size();
                        i31 = 0;
                        while (i31 < size5) {
                            Object obj6 = arrayList3.get(i31);
                            i31++;
                            u.d dVar110 = (u.d) obj6;
                            dVar110.f10386a = false;
                            androidx.constraintlayout.solver.widgets.analyzer.d dVar111 = dVar110.f10392d;
                            dVar111.f1190e.f1180j = false;
                            dVar111.f1191g = false;
                            dVar111.n();
                            androidx.constraintlayout.solver.widgets.analyzer.e eVar8 = dVar110.f10394e;
                            eVar8.f1190e.f1180j = false;
                            eVar8.f1191g = false;
                            eVar8.m();
                        }
                        i28 = 0;
                        eVar3.f10386a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.d dVar112 = eVar3.f10392d;
                        dVar112.f1190e.f1180j = false;
                        dVar112.f1191g = false;
                        dVar112.n();
                        androidx.constraintlayout.solver.widgets.analyzer.e eVar9 = eVar3.f10394e;
                        eVar9.f1190e.f1180j = false;
                        eVar9.f1191g = false;
                        eVar9.m();
                        r3.c();
                    } else {
                        i28 = 0;
                    }
                    r3.b(r3.f10619d);
                    eVar3.P = i28;
                    eVar3.Q = i28;
                    eVar3.f10392d.f1192h.d(i28);
                    eVar3.f10394e.f1192h.d(i28);
                    i29 = 1073741824;
                    if (mode == 1073741824) {
                        zE = eVar.E(i28, z4);
                        i13 = 1;
                    } else {
                        zE = true;
                        i13 = 0;
                    }
                    i30 = mode2;
                    if (i30 == 1073741824) {
                        zE &= eVar.E(1, z4);
                        i13++;
                    }
                } else {
                    u0Var2 = u0Var;
                    eVar2 = eVar2;
                    arrayList = arrayList;
                    i11 = iM;
                    i12 = iJ;
                    constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                    eVar3 = r3.f10616a;
                    if (r3.f10617b) {
                        arrayList3 = eVar3.f10416g0;
                        size5 = arrayList3.size();
                        i31 = 0;
                        while (i31 < size5) {
                            Object obj7 = arrayList3.get(i31);
                            i31++;
                            u.d dVar113 = (u.d) obj7;
                            dVar113.f10386a = false;
                            androidx.constraintlayout.solver.widgets.analyzer.d dVar114 = dVar113.f10392d;
                            dVar114.f1190e.f1180j = false;
                            dVar114.f1191g = false;
                            dVar114.n();
                            androidx.constraintlayout.solver.widgets.analyzer.e eVar10 = dVar113.f10394e;
                            eVar10.f1190e.f1180j = false;
                            eVar10.f1191g = false;
                            eVar10.m();
                        }
                        i28 = 0;
                        eVar3.f10386a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.d dVar115 = eVar3.f10392d;
                        dVar115.f1190e.f1180j = false;
                        dVar115.f1191g = false;
                        dVar115.n();
                        androidx.constraintlayout.solver.widgets.analyzer.e eVar11 = eVar3.f10394e;
                        eVar11.f1190e.f1180j = false;
                        eVar11.f1191g = false;
                        eVar11.m();
                        r3.c();
                    } else {
                        i28 = 0;
                    }
                    r3.b(r3.f10619d);
                    eVar3.P = i28;
                    eVar3.Q = i28;
                    eVar3.f10392d.f1192h.d(i28);
                    eVar3.f10394e.f1192h.d(i28);
                    i29 = 1073741824;
                    if (mode == 1073741824) {
                        zE = eVar.E(i28, z4);
                        i13 = 1;
                    } else {
                        zE = true;
                        i13 = 0;
                    }
                    i30 = mode2;
                    if (i30 == 1073741824) {
                        zE &= eVar.E(1, z4);
                        i13++;
                    }
                }
                if (zE) {
                    if (mode == i29) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (i30 == i29) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    eVar.A(z19, z20);
                }
            } else {
                u0Var2 = u0Var;
                eVar2 = eVar2;
                arrayList = arrayList;
                i11 = iM;
                i12 = iJ;
                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                zE = false;
                i13 = 0;
            }
            if (zE) {
            }
            if (i10 > 0) {
                size3 = eVar.f10416g0.size();
                dVar7 = eVar.f10418j0;
                i24 = 0;
                while (i24 < size3) {
                    dVar11 = (u.d) eVar.f10416g0.get(i24);
                    if (dVar11 instanceof u.h) {
                        u0Var4 = u0Var2;
                        constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                    } else {
                        constraintWidget$DimensionBehaviourI = dVar11.i(0);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI5 = dVar11.i(1);
                        constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                        if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour5) {
                            u0Var4 = u0Var2;
                            u0Var4.H(dVar7, dVar11, false);
                        } else {
                            u0Var4 = u0Var2;
                            u0Var4.H(dVar7, dVar11, false);
                        }
                    }
                    i24++;
                    u0Var2 = u0Var4;
                    constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour5;
                }
                u0Var3 = u0Var2;
                constraintLayout = dVar7.f1291a;
                childCount = constraintLayout.getChildCount();
                while (i25 < childCount) {
                    childAt = constraintLayout.getChildAt(i25);
                    if (childAt instanceof Placeholder) {
                        placeholder = (Placeholder) childAt;
                        if (placeholder.f1245b == null) {
                            c cVar3 = (c) placeholder.getLayoutParams();
                            cVar = (c) placeholder.f1245b.getLayoutParams();
                            dVar8 = cVar.f1277l0;
                            dVar8.X = 0;
                            dVar9 = cVar3.f1277l0;
                            if (dVar9.J[0] != constraintWidget$DimensionBehaviour3) {
                                dVar9.z(dVar8.m());
                            }
                            dVar10 = cVar3.f1277l0;
                            if (dVar10.J[1] != constraintWidget$DimensionBehaviour3) {
                                dVar10.w(cVar.f1277l0.j());
                            }
                            cVar.f1277l0.X = 8;
                        }
                    }
                }
                size4 = constraintLayout.mConstraintHelpers.size();
                if (size4 > 0) {
                    while (i26 < size4) {
                        ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i26)).getClass();
                    }
                }
            } else {
                u0Var3 = u0Var2;
            }
            i14 = eVar.f10427s0;
            size2 = arrayList.size();
            i15 = i11;
            i16 = i12;
            if (i10 > 0) {
                u0Var3.M(eVar, i15, i16);
            }
            if (size2 > 0) {
                constraintWidget$DimensionBehaviourArr = eVar.J;
                z9 = false;
                if (constraintWidget$DimensionBehaviourArr[0] == constraintWidget$DimensionBehaviour2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                u.e eVar12 = eVar2;
                iMax = Math.max(eVar.m(), eVar12.S);
                iMax2 = Math.max(eVar.j(), eVar12.T);
                i18 = 0;
                zH = false;
                while (true) {
                    constraintAnchor$Type = ConstraintAnchor$Type.f1151d;
                    constraintAnchor$Type2 = ConstraintAnchor$Type.f1150c;
                    if (i18 < size2) {
                        break;
                        break;
                    }
                    ArrayList arrayList7 = arrayList;
                    dVar5 = (u.d) arrayList7.get(i18);
                    z16 = z12;
                    if (dVar5 instanceof u.g) {
                        z17 = z11;
                        dVar6 = dVar;
                    } else {
                        iM4 = dVar5.m();
                        z17 = z11;
                        iJ4 = dVar5.j();
                        dVar6 = dVar;
                        zH2 = zH | u0Var3.H(dVar6, dVar5, true);
                        iM5 = dVar5.m();
                        iJ5 = dVar5.j();
                        if (iM5 != iM4) {
                            dVar5.z(iM5);
                            if (z17) {
                                iMax = Math.max(iMax, dVar5.h(constraintAnchor$Type2).c() + dVar5.n() + dVar5.L);
                            }
                            zH2 = true;
                        }
                        if (iJ5 != iJ4) {
                            dVar5.w(iJ5);
                            if (z16) {
                                iMax2 = Math.max(iMax2, dVar5.h(constraintAnchor$Type).c() + dVar5.o() + dVar5.M);
                            }
                            zH2 = true;
                        }
                        zH = zH2 | ((u.g) dVar5).f10450o0;
                    }
                    z12 = z16;
                    dVar = dVar6;
                    z11 = z17;
                    i14 = i14;
                    i18++;
                    arrayList = arrayList7;
                }
                int i45 = i14;
                z13 = z12;
                dVar2 = dVar;
                arrayList2 = arrayList;
                z14 = z11;
                i19 = 0;
                while (i19 < 2) {
                    i20 = 0;
                    while (i20 < size2) {
                        dVar3 = (u.d) arrayList2.get(i20);
                        if (dVar3 instanceof u.i) {
                            i21 = i19;
                            if (dVar3.X == 8) {
                                i22 = size2;
                                i23 = i20;
                                dVar4 = dVar2;
                            } else {
                                iM2 = dVar3.m();
                                iJ2 = dVar3.j();
                                i22 = size2;
                                int i46 = dVar3.R;
                                i23 = i20;
                                zH |= u0Var3.H(dVar2, dVar3, true);
                                iM3 = dVar3.m();
                                dVar4 = dVar2;
                                iJ3 = dVar3.j();
                                if (iM3 != iM2) {
                                    dVar3.z(iM3);
                                    if (z14) {
                                        iMax = Math.max(iMax, dVar3.h(constraintAnchor$Type2).c() + dVar3.n() + dVar3.L);
                                    }
                                    zH = true;
                                }
                                if (iJ3 != iJ2) {
                                    dVar3.w(iJ3);
                                    if (z13) {
                                        iMax2 = Math.max(iMax2, dVar3.h(constraintAnchor$Type).c() + dVar3.o() + dVar3.M);
                                    }
                                    zH = true;
                                }
                                if (!dVar3.f10412w) {
                                }
                            }
                        } else {
                            i21 = i19;
                            if (dVar3.X == 8) {
                                i22 = size2;
                                i23 = i20;
                                dVar4 = dVar2;
                            } else {
                                iM2 = dVar3.m();
                                iJ2 = dVar3.j();
                                i22 = size2;
                                int i47 = dVar3.R;
                                i23 = i20;
                                zH |= u0Var3.H(dVar2, dVar3, true);
                                iM3 = dVar3.m();
                                dVar4 = dVar2;
                                iJ3 = dVar3.j();
                                if (iM3 != iM2) {
                                    dVar3.z(iM3);
                                    if (z14) {
                                        iMax = Math.max(iMax, dVar3.h(constraintAnchor$Type2).c() + dVar3.n() + dVar3.L);
                                    }
                                    zH = true;
                                }
                                if (iJ3 != iJ2) {
                                    dVar3.w(iJ3);
                                    if (z13) {
                                        iMax2 = Math.max(iMax2, dVar3.h(constraintAnchor$Type).c() + dVar3.o() + dVar3.M);
                                    }
                                    zH = true;
                                }
                                if (!dVar3.f10412w) {
                                }
                            }
                        }
                        i20 = i23 + 1;
                        i19 = i21;
                        size2 = i22;
                        dVar2 = dVar4;
                    }
                    int i48 = i19;
                    int i49 = size2;
                    d dVar21 = dVar2;
                    if (zH) {
                        u0Var3.M(eVar, i15, i16);
                        zH = false;
                    }
                    i19 = i48 + 1;
                    size2 = i49;
                    dVar2 = dVar21;
                }
                if (zH) {
                    u0Var3.M(eVar, i15, i16);
                    if (eVar.m() < iMax) {
                        eVar.z(iMax);
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (eVar.j() < iMax2) {
                        eVar.w(iMax2);
                        z15 = true;
                    }
                    if (z15) {
                        u0Var3.M(eVar, i15, i16);
                    }
                }
                i17 = i45;
            } else {
                z9 = false;
                i17 = i14;
            }
            eVar.f10427s0 = i17;
            if ((i17 & GattError.GATT_CONN_CANCEL) == 256) {
                z10 = true;
            } else {
                z10 = z9;
            }
            t.e.f10161p = z10;
        }
        iMax5 = Math.max(0, getPaddingLeft());
        iMax6 = iMax5;
        i8 = size6 - paddingWidth;
        i9 = size7 - i35;
        setSelfDimensionBehaviour(eVar, mode, i8, mode2, i9);
        eVar.f10421m0 = iMax6;
        r3 = eVar.i0;
        eVar.f10422n0 = iMax3;
        u0Var = eVar.f10417h0;
        eVar2 = (u.e) u0Var.f424d;
        arrayList = (ArrayList) u0Var.f422b;
        d dVar116 = eVar.f10418j0;
        size = eVar.f10416g0.size();
        iM = eVar.m();
        iJ = eVar.j();
        boolean z28 = false;
        if ((i3 & 128) == 128) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            z6 = true;
        } else {
            z6 = true;
        }
        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
        boolean z29 = z6;
        if (z6) {
            i33 = 0;
            while (true) {
                i10 = size;
                if (i33 < size) {
                    dVar12 = (u.d) eVar.f10416g0.get(i33);
                    i34 = i33;
                    constraintWidget$DimensionBehaviourArr2 = dVar12.J;
                    if (constraintWidget$DimensionBehaviourArr2[0] == constraintWidget$DimensionBehaviour) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z22) {
                        z24 = false;
                    } else {
                        z24 = false;
                    }
                    if (dVar12.r()) {
                        i33 = i34 + 1;
                        size = i10;
                    } else {
                        i33 = i34 + 1;
                        size = i10;
                    }
                    z7 = false;
                }
                z8 = z7 & ((mode != 1073741824 && mode2 == 1073741824) || z4);
                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1157b;
                constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1156a;
                dVar = dVar116;
                if (z8) {
                    iMin = Math.min(eVar.f10410u[0], i8);
                    iMin2 = Math.min(eVar.f10410u[1], i9);
                    i27 = 1073741824;
                    if (mode == 1073741824) {
                        if (eVar.m() != iMin) {
                            eVar.z(iMin);
                            z18 = true;
                            r3.f10617b = true;
                        } else {
                            z18 = true;
                        }
                        i27 = 1073741824;
                    } else {
                        z18 = true;
                    }
                    if (mode2 == i27) {
                        if (eVar.j() != iMin2) {
                            eVar.w(iMin2);
                            r3.f10617b = z18;
                        }
                        i27 = 1073741824;
                    }
                    if (mode == i27) {
                        u0Var2 = u0Var;
                        eVar2 = eVar2;
                        arrayList = arrayList;
                        i11 = iM;
                        i12 = iJ;
                        constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                        eVar3 = r3.f10616a;
                        if (r3.f10617b) {
                            arrayList3 = eVar3.f10416g0;
                            size5 = arrayList3.size();
                            i31 = 0;
                            while (i31 < size5) {
                                Object obj8 = arrayList3.get(i31);
                                i31++;
                                u.d dVar117 = (u.d) obj8;
                                dVar117.f10386a = false;
                                androidx.constraintlayout.solver.widgets.analyzer.d dVar118 = dVar117.f10392d;
                                dVar118.f1190e.f1180j = false;
                                dVar118.f1191g = false;
                                dVar118.n();
                                androidx.constraintlayout.solver.widgets.analyzer.e eVar13 = dVar117.f10394e;
                                eVar13.f1190e.f1180j = false;
                                eVar13.f1191g = false;
                                eVar13.m();
                            }
                            i28 = 0;
                            eVar3.f10386a = false;
                            androidx.constraintlayout.solver.widgets.analyzer.d dVar119 = eVar3.f10392d;
                            dVar119.f1190e.f1180j = false;
                            dVar119.f1191g = false;
                            dVar119.n();
                            androidx.constraintlayout.solver.widgets.analyzer.e eVar14 = eVar3.f10394e;
                            eVar14.f1190e.f1180j = false;
                            eVar14.f1191g = false;
                            eVar14.m();
                            r3.c();
                        } else {
                            i28 = 0;
                        }
                        r3.b(r3.f10619d);
                        eVar3.P = i28;
                        eVar3.Q = i28;
                        eVar3.f10392d.f1192h.d(i28);
                        eVar3.f10394e.f1192h.d(i28);
                        i29 = 1073741824;
                        if (mode == 1073741824) {
                            zE = eVar.E(i28, z4);
                            i13 = 1;
                        } else {
                            zE = true;
                            i13 = 0;
                        }
                        i30 = mode2;
                        if (i30 == 1073741824) {
                            zE &= eVar.E(1, z4);
                            i13++;
                        }
                    } else {
                        u0Var2 = u0Var;
                        eVar2 = eVar2;
                        arrayList = arrayList;
                        i11 = iM;
                        i12 = iJ;
                        constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                        eVar3 = r3.f10616a;
                        if (r3.f10617b) {
                            arrayList3 = eVar3.f10416g0;
                            size5 = arrayList3.size();
                            i31 = 0;
                            while (i31 < size5) {
                                Object obj9 = arrayList3.get(i31);
                                i31++;
                                u.d dVar1110 = (u.d) obj9;
                                dVar1110.f10386a = false;
                                androidx.constraintlayout.solver.widgets.analyzer.d dVar1111 = dVar1110.f10392d;
                                dVar1111.f1190e.f1180j = false;
                                dVar1111.f1191g = false;
                                dVar1111.n();
                                androidx.constraintlayout.solver.widgets.analyzer.e eVar15 = dVar1110.f10394e;
                                eVar15.f1190e.f1180j = false;
                                eVar15.f1191g = false;
                                eVar15.m();
                            }
                            i28 = 0;
                            eVar3.f10386a = false;
                            androidx.constraintlayout.solver.widgets.analyzer.d dVar1112 = eVar3.f10392d;
                            dVar1112.f1190e.f1180j = false;
                            dVar1112.f1191g = false;
                            dVar1112.n();
                            androidx.constraintlayout.solver.widgets.analyzer.e eVar16 = eVar3.f10394e;
                            eVar16.f1190e.f1180j = false;
                            eVar16.f1191g = false;
                            eVar16.m();
                            r3.c();
                        } else {
                            i28 = 0;
                        }
                        r3.b(r3.f10619d);
                        eVar3.P = i28;
                        eVar3.Q = i28;
                        eVar3.f10392d.f1192h.d(i28);
                        eVar3.f10394e.f1192h.d(i28);
                        i29 = 1073741824;
                        if (mode == 1073741824) {
                            zE = eVar.E(i28, z4);
                            i13 = 1;
                        } else {
                            zE = true;
                            i13 = 0;
                        }
                        i30 = mode2;
                        if (i30 == 1073741824) {
                            zE &= eVar.E(1, z4);
                            i13++;
                        }
                    }
                    if (zE) {
                        if (mode == i29) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (i30 == i29) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        eVar.A(z19, z20);
                    }
                } else {
                    u0Var2 = u0Var;
                    eVar2 = eVar2;
                    arrayList = arrayList;
                    i11 = iM;
                    i12 = iJ;
                    constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                    zE = false;
                    i13 = 0;
                }
                if (zE) {
                }
                if (i10 > 0) {
                    size3 = eVar.f10416g0.size();
                    dVar7 = eVar.f10418j0;
                    i24 = 0;
                    while (i24 < size3) {
                        dVar11 = (u.d) eVar.f10416g0.get(i24);
                        if (dVar11 instanceof u.h) {
                            u0Var4 = u0Var2;
                            constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                        } else {
                            constraintWidget$DimensionBehaviourI = dVar11.i(0);
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI6 = dVar11.i(1);
                            constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                            if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour5) {
                                u0Var4 = u0Var2;
                                u0Var4.H(dVar7, dVar11, false);
                            } else {
                                u0Var4 = u0Var2;
                                u0Var4.H(dVar7, dVar11, false);
                            }
                        }
                        i24++;
                        u0Var2 = u0Var4;
                        constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour5;
                    }
                    u0Var3 = u0Var2;
                    constraintLayout = dVar7.f1291a;
                    childCount = constraintLayout.getChildCount();
                    while (i25 < childCount) {
                        childAt = constraintLayout.getChildAt(i25);
                        if (childAt instanceof Placeholder) {
                            placeholder = (Placeholder) childAt;
                            if (placeholder.f1245b == null) {
                                c cVar4 = (c) placeholder.getLayoutParams();
                                cVar = (c) placeholder.f1245b.getLayoutParams();
                                dVar8 = cVar.f1277l0;
                                dVar8.X = 0;
                                dVar9 = cVar4.f1277l0;
                                if (dVar9.J[0] != constraintWidget$DimensionBehaviour3) {
                                    dVar9.z(dVar8.m());
                                }
                                dVar10 = cVar4.f1277l0;
                                if (dVar10.J[1] != constraintWidget$DimensionBehaviour3) {
                                    dVar10.w(cVar.f1277l0.j());
                                }
                                cVar.f1277l0.X = 8;
                            }
                        }
                    }
                    size4 = constraintLayout.mConstraintHelpers.size();
                    if (size4 > 0) {
                        while (i26 < size4) {
                            ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i26)).getClass();
                        }
                    }
                } else {
                    u0Var3 = u0Var2;
                }
                i14 = eVar.f10427s0;
                size2 = arrayList.size();
                i15 = i11;
                i16 = i12;
                if (i10 > 0) {
                    u0Var3.M(eVar, i15, i16);
                }
                if (size2 > 0) {
                    constraintWidget$DimensionBehaviourArr = eVar.J;
                    z9 = false;
                    if (constraintWidget$DimensionBehaviourArr[0] == constraintWidget$DimensionBehaviour2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    u.e eVar17 = eVar2;
                    iMax = Math.max(eVar.m(), eVar17.S);
                    iMax2 = Math.max(eVar.j(), eVar17.T);
                    i18 = 0;
                    zH = false;
                    while (true) {
                        constraintAnchor$Type = ConstraintAnchor$Type.f1151d;
                        constraintAnchor$Type2 = ConstraintAnchor$Type.f1150c;
                        if (i18 < size2) {
                            break;
                            break;
                        }
                        ArrayList arrayList8 = arrayList;
                        dVar5 = (u.d) arrayList8.get(i18);
                        z16 = z12;
                        if (dVar5 instanceof u.g) {
                            z17 = z11;
                            dVar6 = dVar;
                        } else {
                            iM4 = dVar5.m();
                            z17 = z11;
                            iJ4 = dVar5.j();
                            dVar6 = dVar;
                            zH2 = zH | u0Var3.H(dVar6, dVar5, true);
                            iM5 = dVar5.m();
                            iJ5 = dVar5.j();
                            if (iM5 != iM4) {
                                dVar5.z(iM5);
                                if (z17) {
                                    iMax = Math.max(iMax, dVar5.h(constraintAnchor$Type2).c() + dVar5.n() + dVar5.L);
                                }
                                zH2 = true;
                            }
                            if (iJ5 != iJ4) {
                                dVar5.w(iJ5);
                                if (z16) {
                                    iMax2 = Math.max(iMax2, dVar5.h(constraintAnchor$Type).c() + dVar5.o() + dVar5.M);
                                }
                                zH2 = true;
                            }
                            zH = zH2 | ((u.g) dVar5).f10450o0;
                        }
                        z12 = z16;
                        dVar = dVar6;
                        z11 = z17;
                        i14 = i14;
                        i18++;
                        arrayList = arrayList8;
                    }
                    int i410 = i14;
                    z13 = z12;
                    dVar2 = dVar;
                    arrayList2 = arrayList;
                    z14 = z11;
                    i19 = 0;
                    while (i19 < 2) {
                        i20 = 0;
                        while (i20 < size2) {
                            dVar3 = (u.d) arrayList2.get(i20);
                            if (dVar3 instanceof u.i) {
                                i21 = i19;
                                if (dVar3.X == 8) {
                                    i22 = size2;
                                    i23 = i20;
                                    dVar4 = dVar2;
                                } else {
                                    iM2 = dVar3.m();
                                    iJ2 = dVar3.j();
                                    i22 = size2;
                                    int i411 = dVar3.R;
                                    i23 = i20;
                                    zH |= u0Var3.H(dVar2, dVar3, true);
                                    iM3 = dVar3.m();
                                    dVar4 = dVar2;
                                    iJ3 = dVar3.j();
                                    if (iM3 != iM2) {
                                        dVar3.z(iM3);
                                        if (z14) {
                                            iMax = Math.max(iMax, dVar3.h(constraintAnchor$Type2).c() + dVar3.n() + dVar3.L);
                                        }
                                        zH = true;
                                    }
                                    if (iJ3 != iJ2) {
                                        dVar3.w(iJ3);
                                        if (z13) {
                                            iMax2 = Math.max(iMax2, dVar3.h(constraintAnchor$Type).c() + dVar3.o() + dVar3.M);
                                        }
                                        zH = true;
                                    }
                                    if (!dVar3.f10412w) {
                                    }
                                }
                            } else {
                                i21 = i19;
                                if (dVar3.X == 8) {
                                    i22 = size2;
                                    i23 = i20;
                                    dVar4 = dVar2;
                                } else {
                                    iM2 = dVar3.m();
                                    iJ2 = dVar3.j();
                                    i22 = size2;
                                    int i412 = dVar3.R;
                                    i23 = i20;
                                    zH |= u0Var3.H(dVar2, dVar3, true);
                                    iM3 = dVar3.m();
                                    dVar4 = dVar2;
                                    iJ3 = dVar3.j();
                                    if (iM3 != iM2) {
                                        dVar3.z(iM3);
                                        if (z14) {
                                            iMax = Math.max(iMax, dVar3.h(constraintAnchor$Type2).c() + dVar3.n() + dVar3.L);
                                        }
                                        zH = true;
                                    }
                                    if (iJ3 != iJ2) {
                                        dVar3.w(iJ3);
                                        if (z13) {
                                            iMax2 = Math.max(iMax2, dVar3.h(constraintAnchor$Type).c() + dVar3.o() + dVar3.M);
                                        }
                                        zH = true;
                                    }
                                    if (!dVar3.f10412w) {
                                    }
                                }
                            }
                            i20 = i23 + 1;
                            i19 = i21;
                            size2 = i22;
                            dVar2 = dVar4;
                        }
                        int i413 = i19;
                        int i414 = size2;
                        d dVar22 = dVar2;
                        if (zH) {
                            u0Var3.M(eVar, i15, i16);
                            zH = false;
                        }
                        i19 = i413 + 1;
                        size2 = i414;
                        dVar2 = dVar22;
                    }
                    if (zH) {
                        u0Var3.M(eVar, i15, i16);
                        if (eVar.m() < iMax) {
                            eVar.z(iMax);
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (eVar.j() < iMax2) {
                            eVar.w(iMax2);
                            z15 = true;
                        }
                        if (z15) {
                            u0Var3.M(eVar, i15, i16);
                        }
                    }
                    i17 = i410;
                } else {
                    z9 = false;
                    i17 = i14;
                }
                eVar.f10427s0 = i17;
                if ((i17 & GattError.GATT_CONN_CANCEL) == 256) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                t.e.f10161p = z10;
            }
        }
        i10 = size;
        z7 = z29;
        z8 = z7 & ((mode != 1073741824 && mode2 == 1073741824) || z4);
        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1157b;
        constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1156a;
        dVar = dVar116;
        if (z8) {
            iMin = Math.min(eVar.f10410u[0], i8);
            iMin2 = Math.min(eVar.f10410u[1], i9);
            i27 = 1073741824;
            if (mode == 1073741824) {
                if (eVar.m() != iMin) {
                    eVar.z(iMin);
                    z18 = true;
                    r3.f10617b = true;
                } else {
                    z18 = true;
                }
                i27 = 1073741824;
            } else {
                z18 = true;
            }
            if (mode2 == i27) {
                if (eVar.j() != iMin2) {
                    eVar.w(iMin2);
                    r3.f10617b = z18;
                }
                i27 = 1073741824;
            }
            if (mode == i27) {
                u0Var2 = u0Var;
                eVar2 = eVar2;
                arrayList = arrayList;
                i11 = iM;
                i12 = iJ;
                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                eVar3 = r3.f10616a;
                if (r3.f10617b) {
                    arrayList3 = eVar3.f10416g0;
                    size5 = arrayList3.size();
                    i31 = 0;
                    while (i31 < size5) {
                        Object obj10 = arrayList3.get(i31);
                        i31++;
                        u.d dVar1113 = (u.d) obj10;
                        dVar1113.f10386a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.d dVar1114 = dVar1113.f10392d;
                        dVar1114.f1190e.f1180j = false;
                        dVar1114.f1191g = false;
                        dVar1114.n();
                        androidx.constraintlayout.solver.widgets.analyzer.e eVar18 = dVar1113.f10394e;
                        eVar18.f1190e.f1180j = false;
                        eVar18.f1191g = false;
                        eVar18.m();
                    }
                    i28 = 0;
                    eVar3.f10386a = false;
                    androidx.constraintlayout.solver.widgets.analyzer.d dVar1115 = eVar3.f10392d;
                    dVar1115.f1190e.f1180j = false;
                    dVar1115.f1191g = false;
                    dVar1115.n();
                    androidx.constraintlayout.solver.widgets.analyzer.e eVar19 = eVar3.f10394e;
                    eVar19.f1190e.f1180j = false;
                    eVar19.f1191g = false;
                    eVar19.m();
                    r3.c();
                } else {
                    i28 = 0;
                }
                r3.b(r3.f10619d);
                eVar3.P = i28;
                eVar3.Q = i28;
                eVar3.f10392d.f1192h.d(i28);
                eVar3.f10394e.f1192h.d(i28);
                i29 = 1073741824;
                if (mode == 1073741824) {
                    zE = eVar.E(i28, z4);
                    i13 = 1;
                } else {
                    zE = true;
                    i13 = 0;
                }
                i30 = mode2;
                if (i30 == 1073741824) {
                    zE &= eVar.E(1, z4);
                    i13++;
                }
            } else {
                u0Var2 = u0Var;
                eVar2 = eVar2;
                arrayList = arrayList;
                i11 = iM;
                i12 = iJ;
                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                eVar3 = r3.f10616a;
                if (r3.f10617b) {
                    arrayList3 = eVar3.f10416g0;
                    size5 = arrayList3.size();
                    i31 = 0;
                    while (i31 < size5) {
                        Object obj11 = arrayList3.get(i31);
                        i31++;
                        u.d dVar1116 = (u.d) obj11;
                        dVar1116.f10386a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.d dVar1117 = dVar1116.f10392d;
                        dVar1117.f1190e.f1180j = false;
                        dVar1117.f1191g = false;
                        dVar1117.n();
                        androidx.constraintlayout.solver.widgets.analyzer.e eVar110 = dVar1116.f10394e;
                        eVar110.f1190e.f1180j = false;
                        eVar110.f1191g = false;
                        eVar110.m();
                    }
                    i28 = 0;
                    eVar3.f10386a = false;
                    androidx.constraintlayout.solver.widgets.analyzer.d dVar1118 = eVar3.f10392d;
                    dVar1118.f1190e.f1180j = false;
                    dVar1118.f1191g = false;
                    dVar1118.n();
                    androidx.constraintlayout.solver.widgets.analyzer.e eVar111 = eVar3.f10394e;
                    eVar111.f1190e.f1180j = false;
                    eVar111.f1191g = false;
                    eVar111.m();
                    r3.c();
                } else {
                    i28 = 0;
                }
                r3.b(r3.f10619d);
                eVar3.P = i28;
                eVar3.Q = i28;
                eVar3.f10392d.f1192h.d(i28);
                eVar3.f10394e.f1192h.d(i28);
                i29 = 1073741824;
                if (mode == 1073741824) {
                    zE = eVar.E(i28, z4);
                    i13 = 1;
                } else {
                    zE = true;
                    i13 = 0;
                }
                i30 = mode2;
                if (i30 == 1073741824) {
                    zE &= eVar.E(1, z4);
                    i13++;
                }
            }
            if (zE) {
                if (mode == i29) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (i30 == i29) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                eVar.A(z19, z20);
            }
        } else {
            u0Var2 = u0Var;
            eVar2 = eVar2;
            arrayList = arrayList;
            i11 = iM;
            i12 = iJ;
            constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
            zE = false;
            i13 = 0;
        }
        if (zE) {
        }
        if (i10 > 0) {
            size3 = eVar.f10416g0.size();
            dVar7 = eVar.f10418j0;
            i24 = 0;
            while (i24 < size3) {
                dVar11 = (u.d) eVar.f10416g0.get(i24);
                if (dVar11 instanceof u.h) {
                    u0Var4 = u0Var2;
                    constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                } else {
                    constraintWidget$DimensionBehaviourI = dVar11.i(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI7 = dVar11.i(1);
                    constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour4;
                    if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour5) {
                        u0Var4 = u0Var2;
                        u0Var4.H(dVar7, dVar11, false);
                    } else {
                        u0Var4 = u0Var2;
                        u0Var4.H(dVar7, dVar11, false);
                    }
                }
                i24++;
                u0Var2 = u0Var4;
                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour5;
            }
            u0Var3 = u0Var2;
            constraintLayout = dVar7.f1291a;
            childCount = constraintLayout.getChildCount();
            while (i25 < childCount) {
                childAt = constraintLayout.getChildAt(i25);
                if (childAt instanceof Placeholder) {
                    placeholder = (Placeholder) childAt;
                    if (placeholder.f1245b == null) {
                        c cVar5 = (c) placeholder.getLayoutParams();
                        cVar = (c) placeholder.f1245b.getLayoutParams();
                        dVar8 = cVar.f1277l0;
                        dVar8.X = 0;
                        dVar9 = cVar5.f1277l0;
                        if (dVar9.J[0] != constraintWidget$DimensionBehaviour3) {
                            dVar9.z(dVar8.m());
                        }
                        dVar10 = cVar5.f1277l0;
                        if (dVar10.J[1] != constraintWidget$DimensionBehaviour3) {
                            dVar10.w(cVar.f1277l0.j());
                        }
                        cVar.f1277l0.X = 8;
                    }
                }
            }
            size4 = constraintLayout.mConstraintHelpers.size();
            if (size4 > 0) {
                while (i26 < size4) {
                    ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i26)).getClass();
                }
            }
        } else {
            u0Var3 = u0Var2;
        }
        i14 = eVar.f10427s0;
        size2 = arrayList.size();
        i15 = i11;
        i16 = i12;
        if (i10 > 0) {
            u0Var3.M(eVar, i15, i16);
        }
        if (size2 > 0) {
            constraintWidget$DimensionBehaviourArr = eVar.J;
            z9 = false;
            if (constraintWidget$DimensionBehaviourArr[0] == constraintWidget$DimensionBehaviour2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                z12 = true;
            } else {
                z12 = false;
            }
            u.e eVar112 = eVar2;
            iMax = Math.max(eVar.m(), eVar112.S);
            iMax2 = Math.max(eVar.j(), eVar112.T);
            i18 = 0;
            zH = false;
            while (true) {
                constraintAnchor$Type = ConstraintAnchor$Type.f1151d;
                constraintAnchor$Type2 = ConstraintAnchor$Type.f1150c;
                if (i18 < size2) {
                    break;
                    break;
                }
                ArrayList arrayList9 = arrayList;
                dVar5 = (u.d) arrayList9.get(i18);
                z16 = z12;
                if (dVar5 instanceof u.g) {
                    z17 = z11;
                    dVar6 = dVar;
                } else {
                    iM4 = dVar5.m();
                    z17 = z11;
                    iJ4 = dVar5.j();
                    dVar6 = dVar;
                    zH2 = zH | u0Var3.H(dVar6, dVar5, true);
                    iM5 = dVar5.m();
                    iJ5 = dVar5.j();
                    if (iM5 != iM4) {
                        dVar5.z(iM5);
                        if (z17) {
                            iMax = Math.max(iMax, dVar5.h(constraintAnchor$Type2).c() + dVar5.n() + dVar5.L);
                        }
                        zH2 = true;
                    }
                    if (iJ5 != iJ4) {
                        dVar5.w(iJ5);
                        if (z16) {
                            iMax2 = Math.max(iMax2, dVar5.h(constraintAnchor$Type).c() + dVar5.o() + dVar5.M);
                        }
                        zH2 = true;
                    }
                    zH = zH2 | ((u.g) dVar5).f10450o0;
                }
                z12 = z16;
                dVar = dVar6;
                z11 = z17;
                i14 = i14;
                i18++;
                arrayList = arrayList9;
            }
            int i415 = i14;
            z13 = z12;
            dVar2 = dVar;
            arrayList2 = arrayList;
            z14 = z11;
            i19 = 0;
            while (i19 < 2) {
                i20 = 0;
                while (i20 < size2) {
                    dVar3 = (u.d) arrayList2.get(i20);
                    if (dVar3 instanceof u.i) {
                        i21 = i19;
                        if (dVar3.X == 8) {
                            i22 = size2;
                            i23 = i20;
                            dVar4 = dVar2;
                        } else {
                            iM2 = dVar3.m();
                            iJ2 = dVar3.j();
                            i22 = size2;
                            int i416 = dVar3.R;
                            i23 = i20;
                            zH |= u0Var3.H(dVar2, dVar3, true);
                            iM3 = dVar3.m();
                            dVar4 = dVar2;
                            iJ3 = dVar3.j();
                            if (iM3 != iM2) {
                                dVar3.z(iM3);
                                if (z14) {
                                    iMax = Math.max(iMax, dVar3.h(constraintAnchor$Type2).c() + dVar3.n() + dVar3.L);
                                }
                                zH = true;
                            }
                            if (iJ3 != iJ2) {
                                dVar3.w(iJ3);
                                if (z13) {
                                    iMax2 = Math.max(iMax2, dVar3.h(constraintAnchor$Type).c() + dVar3.o() + dVar3.M);
                                }
                                zH = true;
                            }
                            if (!dVar3.f10412w) {
                            }
                        }
                    } else {
                        i21 = i19;
                        if (dVar3.X == 8) {
                            i22 = size2;
                            i23 = i20;
                            dVar4 = dVar2;
                        } else {
                            iM2 = dVar3.m();
                            iJ2 = dVar3.j();
                            i22 = size2;
                            int i417 = dVar3.R;
                            i23 = i20;
                            zH |= u0Var3.H(dVar2, dVar3, true);
                            iM3 = dVar3.m();
                            dVar4 = dVar2;
                            iJ3 = dVar3.j();
                            if (iM3 != iM2) {
                                dVar3.z(iM3);
                                if (z14) {
                                    iMax = Math.max(iMax, dVar3.h(constraintAnchor$Type2).c() + dVar3.n() + dVar3.L);
                                }
                                zH = true;
                            }
                            if (iJ3 != iJ2) {
                                dVar3.w(iJ3);
                                if (z13) {
                                    iMax2 = Math.max(iMax2, dVar3.h(constraintAnchor$Type).c() + dVar3.o() + dVar3.M);
                                }
                                zH = true;
                            }
                            if (!dVar3.f10412w) {
                            }
                        }
                    }
                    i20 = i23 + 1;
                    i19 = i21;
                    size2 = i22;
                    dVar2 = dVar4;
                }
                int i418 = i19;
                int i419 = size2;
                d dVar23 = dVar2;
                if (zH) {
                    u0Var3.M(eVar, i15, i16);
                    zH = false;
                }
                i19 = i418 + 1;
                size2 = i419;
                dVar2 = dVar23;
            }
            if (zH) {
                u0Var3.M(eVar, i15, i16);
                if (eVar.m() < iMax) {
                    eVar.z(iMax);
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (eVar.j() < iMax2) {
                    eVar.w(iMax2);
                    z15 = true;
                }
                if (z15) {
                    u0Var3.M(eVar, i15, i16);
                }
            }
            i17 = i415;
        } else {
            z9 = false;
            i17 = i14;
        }
        eVar.f10427s0 = i17;
        if ((i17 & GattError.GATT_CONN_CANCEL) == 256) {
            z10 = true;
        } else {
            z10 = z9;
        }
        t.e.f10161p = z10;
    }

    public void setConstraintSet(m mVar) {
        this.mConstraintSet = mVar;
    }

    public void setDesignInformation(int i3, Object obj, Object obj2) {
        if (i3 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i3) {
        this.mChildrenByIds.remove(getId());
        super.setId(i3);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i3) {
        if (i3 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i3;
        requestLayout();
    }

    public void setMaxWidth(int i3) {
        if (i3 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i3;
        requestLayout();
    }

    public void setMinHeight(int i3) {
        if (i3 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i3;
        requestLayout();
    }

    public void setMinWidth(int i3) {
        if (i3 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i3;
        requestLayout();
    }

    public void setOnConstraintsChanged(o oVar) {
        g gVar = this.mConstraintLayoutSpec;
        if (gVar != null) {
            gVar.getClass();
        }
    }

    public void setOptimizationLevel(int i3) {
        this.mOptimizationLevel = i3;
        this.mLayoutWidget.f10427s0 = i3;
        t.e.f10161p = (i3 & GattError.GATT_CONN_CANCEL) == 256;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[PHI: r4
  0x0041: PHI (r4v2 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r4v0 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
  (r4v4 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:21:0x004c, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    public void setSelfDimensionBehaviour(u.e eVar, int i3, int i6, int i7, int i8) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        int i9;
        int i10;
        d dVar = this.mMeasurer;
        int i11 = dVar.f1295e;
        int i12 = dVar.f1294d;
        int childCount = getChildCount();
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1157b;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1156a;
        if (i3 != Integer.MIN_VALUE) {
            if (i3 != 0) {
                if (i3 != 1073741824) {
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour3;
                } else {
                    i6 = Math.min(this.mMaxWidth - i12, i6);
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour3;
                }
                if (i7 != Integer.MIN_VALUE) {
                    if (i7 != 0) {
                        if (i7 != 1073741824) {
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour3;
                            i8 = 0;
                        } else {
                            i8 = Math.min(this.mMaxHeight - i11, i8);
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour3;
                        }
                    } else if (childCount == 0) {
                        i8 = Math.max(0, this.mMinHeight);
                    } else {
                        i8 = 0;
                    }
                } else if (childCount == 0) {
                    i8 = Math.max(0, this.mMinHeight);
                }
                if (i6 == eVar.m() || i8 != eVar.j()) {
                    eVar.i0.f10618c = true;
                }
                eVar.P = 0;
                eVar.Q = 0;
                int i13 = this.mMaxWidth - i12;
                int[] iArr = eVar.f10410u;
                iArr[0] = i13;
                iArr[1] = this.mMaxHeight - i11;
                eVar.S = 0;
                eVar.T = 0;
                eVar.x(constraintWidget$DimensionBehaviour);
                eVar.z(i6);
                eVar.y(constraintWidget$DimensionBehaviour2);
                eVar.w(i8);
                i9 = this.mMinWidth - i12;
                if (i9 < 0) {
                    eVar.S = 0;
                } else {
                    eVar.S = i9;
                }
                i10 = this.mMinHeight - i11;
                if (i10 < 0) {
                    eVar.T = 0;
                } else {
                    eVar.T = i10;
                }
            }
            if (childCount == 0) {
                i6 = Math.max(0, this.mMinWidth);
            } else {
                constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
            }
            i6 = 0;
            if (i7 != Integer.MIN_VALUE) {
                if (i7 != 0) {
                    if (i7 != 1073741824) {
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour3;
                        i8 = 0;
                    } else {
                        i8 = Math.min(this.mMaxHeight - i11, i8);
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour3;
                    }
                } else if (childCount == 0) {
                    i8 = Math.max(0, this.mMinHeight);
                } else {
                    i8 = 0;
                }
            } else if (childCount == 0) {
                i8 = Math.max(0, this.mMinHeight);
            }
            if (i6 == eVar.m()) {
                eVar.i0.f10618c = true;
            } else {
                eVar.i0.f10618c = true;
            }
            eVar.P = 0;
            eVar.Q = 0;
            int i14 = this.mMaxWidth - i12;
            int[] iArr2 = eVar.f10410u;
            iArr2[0] = i14;
            iArr2[1] = this.mMaxHeight - i11;
            eVar.S = 0;
            eVar.T = 0;
            eVar.x(constraintWidget$DimensionBehaviour);
            eVar.z(i6);
            eVar.y(constraintWidget$DimensionBehaviour2);
            eVar.w(i8);
            i9 = this.mMinWidth - i12;
            if (i9 < 0) {
                eVar.S = 0;
            } else {
                eVar.S = i9;
            }
            i10 = this.mMinHeight - i11;
            if (i10 < 0) {
                eVar.T = 0;
            } else {
                eVar.T = i10;
            }
        }
        if (childCount == 0) {
            i6 = Math.max(0, this.mMinWidth);
        }
        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
        if (i7 != Integer.MIN_VALUE) {
            if (i7 != 0) {
                if (i7 != 1073741824) {
                    constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour3;
                    i8 = 0;
                } else {
                    i8 = Math.min(this.mMaxHeight - i11, i8);
                    constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour3;
                }
            } else if (childCount == 0) {
                i8 = Math.max(0, this.mMinHeight);
            } else {
                i8 = 0;
            }
        } else if (childCount == 0) {
            i8 = Math.max(0, this.mMinHeight);
        }
        if (i6 == eVar.m()) {
            eVar.i0.f10618c = true;
        } else {
            eVar.i0.f10618c = true;
        }
        eVar.P = 0;
        eVar.Q = 0;
        int i15 = this.mMaxWidth - i12;
        int[] iArr3 = eVar.f10410u;
        iArr3[0] = i15;
        iArr3[1] = this.mMaxHeight - i11;
        eVar.S = 0;
        eVar.T = 0;
        eVar.x(constraintWidget$DimensionBehaviour);
        eVar.z(i6);
        eVar.y(constraintWidget$DimensionBehaviour2);
        eVar.w(i8);
        i9 = this.mMinWidth - i12;
        if (i9 < 0) {
            eVar.S = 0;
        } else {
            eVar.S = i9;
        }
        i10 = this.mMinHeight - i11;
        if (i10 < 0) {
            eVar.T = 0;
        } else {
            eVar.T = i10;
        }
    }

    public void setState(int i3, int i6, int i7) {
        g gVar = this.mConstraintLayoutSpec;
        if (gVar != null) {
            gVar.b(i6, i7, i3);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public c generateDefaultLayoutParams() {
        return new c();
    }

    @Override // android.view.ViewGroup
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new u.e();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new d(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new u.e();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 263;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new d(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        d(attributeSet, i3);
    }
}
