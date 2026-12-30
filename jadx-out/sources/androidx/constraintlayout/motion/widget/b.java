package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.i;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.j;
import androidx.constraintlayout.widget.k;
import androidx.constraintlayout.widget.l;
import androidx.constraintlayout.widget.m;
import androidx.constraintlayout.widget.q;
import com.yscoco.kanha.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;
import r.e;
import s.n;
import s.t;
import s.w;
import s.x;
import s.y;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionLayout f1107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f1108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f1109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f1111e;
    public final ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f1112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f1113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f1114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MotionEvent f1117l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f1118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1120p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1121q;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:54:0x012c A[Catch: IOException -> 0x006e, XmlPullParserException -> 0x0071, TryCatch #2 {IOException -> 0x006e, XmlPullParserException -> 0x0071, blocks: (B:3:0x0040, B:56:0x0144, B:10:0x004e, B:14:0x005d, B:16:0x0065, B:21:0x0074, B:23:0x007a, B:24:0x007f, B:27:0x0089, B:28:0x00b6, B:29:0x00c1, B:31:0x00c9, B:32:0x00d5, B:34:0x00dd, B:36:0x00e9, B:38:0x00ed, B:40:0x00f3, B:41:0x00f8, B:43:0x00fc, B:45:0x0101, B:47:0x0109, B:46:0x0104, B:48:0x010d, B:50:0x0115, B:51:0x0120, B:53:0x0128, B:54:0x012c, B:55:0x0141), top: B:62:0x0040 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x012c, please report this as an issue */
    public b(Context context, MotionLayout motionLayout, int i3) {
        y yVar = null;
        this.f1108b = null;
        this.f1109c = null;
        ArrayList arrayList = new ArrayList();
        this.f1110d = arrayList;
        this.f1111e = null;
        this.f = new ArrayList();
        this.f1112g = new SparseArray();
        this.f1113h = new HashMap();
        this.f1114i = new SparseIntArray();
        this.f1115j = 400;
        this.f1116k = 0;
        this.m = false;
        this.f1107a = motionLayout;
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name) {
                        case "ConstraintSet":
                            h(context, xml);
                            break;
                        case "KeyFrameSet":
                            yVar.f10082k.add(new s.i(xml));
                            break;
                        case "Transition":
                            yVar = new y(this, context, xml);
                            arrayList.add(yVar);
                            if (this.f1109c == null && !yVar.f10074b) {
                                this.f1109c = yVar;
                                c cVar = yVar.f10083l;
                                if (cVar != null) {
                                    cVar.b(this.f1119o);
                                }
                            }
                            if (yVar.f10074b) {
                                if (yVar.f10075c == -1) {
                                    this.f1111e = yVar;
                                } else {
                                    this.f.add(yVar);
                                }
                                arrayList.remove(yVar);
                            }
                            break;
                        case "OnClick":
                            yVar.m.add(new x(context, yVar, xml));
                            break;
                        case "OnSwipe":
                            if (yVar == null) {
                                Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i3) + ".xml:" + xml.getLineNumber() + ")");
                            }
                        case "MotionScene":
                            i(context, xml);
                            break;
                        case "StateSet":
                            this.f1108b = new i(context, xml);
                            break;
                        default:
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                    }
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
        this.f1112g.put(R.id.motion_base, new m());
        this.f1113h.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    public final boolean a(MotionLayout motionLayout, int i3) {
        if (this.f1118n == null) {
            ArrayList arrayList = this.f1110d;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                y yVar = (y) obj;
                int i7 = yVar.f10084n;
                if (i7 != 0) {
                    int i8 = yVar.f10076d;
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.f1100d;
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.f1099c;
                    MotionLayout.TransitionState transitionState3 = MotionLayout.TransitionState.f1098b;
                    if (i3 == i8 && (i7 == 4 || i7 == 2)) {
                        motionLayout.setState(transitionState);
                        motionLayout.setTransition(yVar);
                        if (yVar.f10084n == 4) {
                            motionLayout.l(1.0f);
                            motionLayout.setState(transitionState3);
                            motionLayout.setState(transitionState2);
                            return true;
                        }
                        motionLayout.setProgress(1.0f);
                        motionLayout.m(true);
                        motionLayout.setState(transitionState3);
                        motionLayout.setState(transitionState2);
                        motionLayout.setState(transitionState);
                        return true;
                    }
                    if (i3 == yVar.f10075c && (i7 == 3 || i7 == 1)) {
                        motionLayout.setState(transitionState);
                        motionLayout.setTransition(yVar);
                        if (yVar.f10084n == 3) {
                            motionLayout.l(0.0f);
                            motionLayout.setState(transitionState3);
                            motionLayout.setState(transitionState2);
                            return true;
                        }
                        motionLayout.setProgress(0.0f);
                        motionLayout.m(true);
                        motionLayout.setState(transitionState3);
                        motionLayout.setState(transitionState2);
                        motionLayout.setState(transitionState);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final m b(int i3) {
        int iE;
        i iVar = this.f1108b;
        if (iVar != null && (iE = iVar.e(i3)) != -1) {
            i3 = iE;
        }
        SparseArray sparseArray = this.f1112g;
        if (sparseArray.get(i3) != null) {
            return (m) sparseArray.get(i3);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + no.nordicsemi.android.support.v18.scanner.b.F(this.f1107a.getContext(), i3) + " In MotionScene");
        return (m) sparseArray.get(sparseArray.keyAt(0));
    }

    public final int c(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    public final Interpolator d() {
        y yVar = this.f1109c;
        int i3 = yVar.f10077e;
        if (i3 == -2) {
            return AnimationUtils.loadInterpolator(this.f1107a.getContext(), this.f1109c.f10078g);
        }
        if (i3 == -1) {
            return new w(e.c(yVar.f));
        }
        if (i3 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i3 == 1) {
            return new AccelerateInterpolator();
        }
        if (i3 == 2) {
            return new DecelerateInterpolator();
        }
        if (i3 == 4) {
            return new AnticipateInterpolator();
        }
        if (i3 != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    public final void e(n nVar) {
        y yVar = this.f1109c;
        int i3 = 0;
        if (yVar != null) {
            ArrayList arrayList = yVar.f10082k;
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((s.i) obj).a(nVar);
            }
            return;
        }
        y yVar2 = this.f1111e;
        if (yVar2 != null) {
            ArrayList arrayList2 = yVar2.f10082k;
            int size2 = arrayList2.size();
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                ((s.i) obj2).a(nVar);
            }
        }
    }

    public final float f() {
        c cVar;
        y yVar = this.f1109c;
        if (yVar == null || (cVar = yVar.f10083l) == null) {
            return 0.0f;
        }
        return cVar.f1138q;
    }

    public final int g() {
        y yVar = this.f1109c;
        if (yVar == null) {
            return -1;
        }
        return yVar.f10076d;
    }

    public final void h(Context context, XmlResourceParser xmlResourceParser) {
        m mVar = new m();
        mVar.f1377b = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iC = -1;
        int iC2 = -1;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlResourceParser.getAttributeName(i3);
            String attributeValue = xmlResourceParser.getAttributeValue(i3);
            attributeName.getClass();
            if (attributeName.equals("deriveConstraintsFrom")) {
                iC2 = c(context, attributeValue);
            } else if (attributeName.equals("id")) {
                iC = c(context, attributeValue);
                int iIndexOf = attributeValue.indexOf(47);
                if (iIndexOf >= 0) {
                    attributeValue = attributeValue.substring(iIndexOf + 1);
                }
                this.f1113h.put(attributeValue, Integer.valueOf(iC));
            }
        }
        if (iC != -1) {
            int i6 = this.f1107a.f1090t;
            mVar.k(context, xmlResourceParser);
            if (iC2 != -1) {
                this.f1114i.put(iC, iC2);
            }
            this.f1112g.put(iC, mVar);
        }
    }

    public final void i(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), q.f1401l);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 0) {
                this.f1115j = typedArrayObtainStyledAttributes.getInt(index, this.f1115j);
            } else if (index == 1) {
                this.f1116k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void j(int i3) {
        SparseIntArray sparseIntArray = this.f1114i;
        int i6 = sparseIntArray.get(i3);
        if (i6 > 0) {
            j(sparseIntArray.get(i3));
            SparseArray sparseArray = this.f1112g;
            m mVar = (m) sparseArray.get(i3);
            m mVar2 = (m) sparseArray.get(i6);
            if (mVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + no.nordicsemi.android.support.v18.scanner.b.F(this.f1107a.getContext(), i6));
                return;
            }
            HashMap map = mVar2.f1378c;
            HashMap map2 = mVar.f1378c;
            for (Integer num : map.keySet()) {
                num.getClass();
                h hVar = (h) map.get(num);
                if (!map2.containsKey(num)) {
                    map2.put(num, new h());
                }
                h hVar2 = (h) map2.get(num);
                androidx.constraintlayout.widget.i iVar = hVar2.f1314d;
                if (!iVar.f1319b) {
                    iVar.a(hVar.f1314d);
                }
                k kVar = hVar2.f1312b;
                if (!kVar.f1357a) {
                    k kVar2 = hVar.f1312b;
                    kVar.f1357a = kVar2.f1357a;
                    kVar.f1358b = kVar2.f1358b;
                    kVar.f1360d = kVar2.f1360d;
                    kVar.f1361e = kVar2.f1361e;
                    kVar.f1359c = kVar2.f1359c;
                }
                l lVar = hVar2.f1315e;
                if (!lVar.f1363a) {
                    lVar.a(hVar.f1315e);
                }
                j jVar = hVar2.f1313c;
                if (!jVar.f1351a) {
                    jVar.a(hVar.f1313c);
                }
                for (String str : hVar.f.keySet()) {
                    if (!hVar2.f.containsKey(str)) {
                        hVar2.f.put(str, hVar.f.get(str));
                    }
                }
            }
            sparseIntArray.put(i3, -1);
        }
    }

    public final void k(MotionLayout motionLayout) {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f1112g;
            if (i3 >= sparseArray.size()) {
                for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                    m mVar = (m) sparseArray.valueAt(i6);
                    HashMap map = mVar.f1378c;
                    int childCount = motionLayout.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        View childAt = motionLayout.getChildAt(i7);
                        androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) childAt.getLayoutParams();
                        int id = childAt.getId();
                        if (mVar.f1377b && id == -1) {
                            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                        }
                        if (!map.containsKey(Integer.valueOf(id))) {
                            map.put(Integer.valueOf(id), new h());
                        }
                        h hVar = (h) map.get(Integer.valueOf(id));
                        androidx.constraintlayout.widget.i iVar = hVar.f1314d;
                        k kVar = hVar.f1312b;
                        l lVar = hVar.f1315e;
                        if (!iVar.f1319b) {
                            hVar.b(id, cVar);
                            if (childAt instanceof ConstraintHelper) {
                                iVar.f1326e0 = ((ConstraintHelper) childAt).getReferencedIds();
                                if (childAt instanceof Barrier) {
                                    Barrier barrier = (Barrier) childAt;
                                    iVar.f1334j0 = barrier.f1229j.f10363j0;
                                    iVar.f1320b0 = barrier.getType();
                                    iVar.f1322c0 = barrier.getMargin();
                                }
                            }
                            iVar.f1319b = true;
                        }
                        if (!kVar.f1357a) {
                            kVar.f1358b = childAt.getVisibility();
                            kVar.f1360d = childAt.getAlpha();
                            kVar.f1357a = true;
                        }
                        if (!lVar.f1363a) {
                            lVar.f1363a = true;
                            lVar.f1364b = childAt.getRotation();
                            lVar.f1365c = childAt.getRotationX();
                            lVar.f1366d = childAt.getRotationY();
                            lVar.f1367e = childAt.getScaleX();
                            lVar.f = childAt.getScaleY();
                            float pivotX = childAt.getPivotX();
                            float pivotY = childAt.getPivotY();
                            if (pivotX != 0.0d || pivotY != 0.0d) {
                                lVar.f1368g = pivotX;
                                lVar.f1369h = pivotY;
                            }
                            lVar.f1370i = childAt.getTranslationX();
                            lVar.f1371j = childAt.getTranslationY();
                            lVar.f1372k = childAt.getTranslationZ();
                            if (lVar.f1373l) {
                                lVar.m = childAt.getElevation();
                            }
                        }
                    }
                }
                return;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            SparseIntArray sparseIntArray = this.f1114i;
            int i8 = sparseIntArray.get(iKeyAt);
            int size = sparseIntArray.size();
            while (i8 > 0) {
                if (i8 != iKeyAt) {
                    int i9 = size - 1;
                    if (size >= 0) {
                        i8 = sparseIntArray.get(i8);
                        size = i9;
                    }
                }
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            j(iKeyAt);
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    public final void l(int i3, int i6) {
        int iE;
        int iE2;
        ArrayList arrayList;
        int size;
        int i7;
        int i8;
        ArrayList arrayList2;
        int size2;
        y yVar;
        y yVar2;
        y yVar3;
        y yVar4;
        int i9;
        c cVar;
        i iVar = this.f1108b;
        if (iVar != null) {
            iE = iVar.e(i3);
            if (iE == -1) {
                iE = i3;
            }
            iE2 = this.f1108b.e(i6);
            if (iE2 == -1) {
            }
            arrayList = this.f1110d;
            size = arrayList.size();
            i7 = 0;
            i8 = 0;
            while (true) {
                if (i8 < size) {
                    arrayList2 = this.f;
                    size2 = arrayList2.size();
                    yVar = this.f1111e;
                    while (i7 < size2) {
                        Object obj = arrayList2.get(i7);
                        i7++;
                        yVar3 = (y) obj;
                        if (yVar3.f10075c == i6) {
                            yVar = yVar3;
                        }
                    }
                    yVar2 = new y(this, yVar);
                    yVar2.f10076d = iE;
                    yVar2.f10075c = iE2;
                    if (iE != -1) {
                        arrayList.add(yVar2);
                    }
                    this.f1109c = yVar2;
                    return;
                }
                Object obj2 = arrayList.get(i8);
                i8++;
                yVar4 = (y) obj2;
                i9 = yVar4.f10075c;
                if ((i9 != iE2 && yVar4.f10076d == iE) || (i9 == i6 && yVar4.f10076d == i3)) {
                    break;
                }
            }
            this.f1109c = yVar4;
            cVar = yVar4.f10083l;
            if (cVar != null) {
                cVar.b(this.f1119o);
            }
        }
        iE = i3;
        iE2 = i6;
        arrayList = this.f1110d;
        size = arrayList.size();
        i7 = 0;
        i8 = 0;
        while (true) {
            if (i8 < size) {
                arrayList2 = this.f;
                size2 = arrayList2.size();
                yVar = this.f1111e;
                while (i7 < size2) {
                    Object obj3 = arrayList2.get(i7);
                    i7++;
                    yVar3 = (y) obj3;
                    if (yVar3.f10075c == i6) {
                        yVar = yVar3;
                    }
                }
                yVar2 = new y(this, yVar);
                yVar2.f10076d = iE;
                yVar2.f10075c = iE2;
                if (iE != -1) {
                    arrayList.add(yVar2);
                }
                this.f1109c = yVar2;
                return;
            }
            Object obj4 = arrayList.get(i8);
            i8++;
            yVar4 = (y) obj4;
            i9 = yVar4.f10075c;
            if (i9 != iE2) {
            }
        }
        this.f1109c = yVar4;
        cVar = yVar4.f10083l;
        if (cVar != null) {
            cVar.b(this.f1119o);
        }
    }

    public final boolean m() {
        ArrayList arrayList = this.f1110d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((y) obj).f10083l != null) {
                return true;
            }
        }
        y yVar = this.f1109c;
        return (yVar == null || yVar.f10083l == null) ? false : true;
    }
}
