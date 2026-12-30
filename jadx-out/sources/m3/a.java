package m3;

import a3.n;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.Spanned;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.s0;
import com.bytedance.tools.codelocator.model.ExtraAction;
import com.bytedance.tools.codelocator.model.ExtraInfo;
import com.bytedance.tools.codelocator.model.WApplication;
import com.bytedance.tools.codelocator.model.WFile;
import com.bytedance.tools.codelocator.model.WFragment;
import com.bytedance.tools.codelocator.model.WView;
import com.bytedance.tools.codelocator.processer.ICodeLocatorProcessor;
import i2.c;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f9050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f9051b;

    public static void a(WApplication wApplication, Activity activity, boolean z4) {
        List<Fragment> arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (activity instanceof FragmentActivity) {
            List listE = ((FragmentActivity) activity).getSupportFragmentManager().f1823c.e();
            if (!listE.isEmpty()) {
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList2.add(f((androidx.fragment.app.Fragment) it.next(), z4));
                    } catch (Throwable th) {
                        n.w(th, new StringBuilder("convertFragmentToWFragment error, stackTrace: "), "CodeLocator");
                    }
                }
            }
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                arrayList = fragmentManager.getFragments();
            } else {
                try {
                    arrayList = (List) com.bytedance.tools.codelocator.utils.a.a(fragmentManager.getClass(), "mAdded").get(fragmentManager);
                } catch (Throwable unused) {
                    arrayList = new ArrayList<>();
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator<Fragment> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    try {
                        arrayList2.add(e(it2.next(), z4));
                    } catch (Throwable th2) {
                        n.w(th2, new StringBuilder("convertFragmentToWFragment error, stackTrace: "), "CodeLocator");
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        wApplication.a().c(arrayList2);
    }

    public static void b(WView wView, ImageView imageView) {
        Integer num;
        String resourceName;
        wView.l0(2);
        wView.N(imageView.getScaleType().ordinal());
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || (num = (Integer) c.f8643h.get(Integer.valueOf(System.identityHashCode(drawable)))) == null || (resourceName = imageView.getContext().getResources().getResourceName(num.intValue())) == null) {
            return;
        }
        wView.m(resourceName.replace(imageView.getContext().getPackageName(), ""));
    }

    public static void c(WView wView, TextView textView) {
        wView.l0(1);
        wView.d0((String) ((textView.getText() == null || textView.getText().length() == 0) ? textView.getHint() : textView.getText()));
        try {
            wView.f0(e.H(textView.getCurrentTextColor()));
            wView.g0(m2.a.N((int) textView.getTextSize()));
            wView.b0(textView.getLineSpacingExtra());
            wView.y(textView.getLineHeight());
            wView.U(textView.getShadowDx());
            wView.V(textView.getShadowDy());
            wView.W(textView.getShadowRadius());
            wView.T(e.H(textView.getShadowColor()));
            CharSequence text = textView.getText();
            if (text instanceof Spanned) {
                Object[] spans = ((Spanned) text).getSpans(0, text.length(), Object.class);
                if (spans != null && spans.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (Object obj : spans) {
                        Class<?> superclass = obj.getClass();
                        while (superclass.getName().contains("$")) {
                            superclass = superclass.getSuperclass();
                        }
                        if (superclass != Object.class) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("[");
                            sb.append(superclass.getSimpleName());
                            sb.append("] : ");
                            sb.append(text.subSequence(((Spanned) text).getSpanStart(obj), ((Spanned) text).getSpanEnd(obj)));
                        }
                    }
                    wView.c0(sb.toString());
                }
            }
        } catch (Throwable unused) {
        }
        wView.e0(textView.getTextAlignment());
    }

    public static WFile d(File file, boolean z4) {
        WFile wFile = new WFile();
        wFile.k(file.getName());
        wFile.g(true);
        wFile.h(z4);
        wFile.f(file.isDirectory());
        wFile.d(file.getAbsolutePath());
        wFile.j(file.length());
        wFile.i(file.lastModified());
        if (file.isDirectory()) {
            wFile.e(new ArrayList());
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    wFile.b().add(d(file2, z4));
                }
            }
        }
        Set set = c.f8641e.f3257t;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    ((ICodeLocatorProcessor) it.next()).processFile(wFile, file);
                } catch (Throwable th) {
                    n.w(th, new StringBuilder("Process Error "), "CodeLocator");
                }
            }
        }
        return wFile;
    }

    public static WFragment e(Fragment fragment, boolean z4) {
        FragmentManager childFragmentManager;
        WFragment wFragment = new WFragment();
        wFragment.c(fragment.getClass().getName());
        wFragment.e(e.o(fragment));
        wFragment.a(fragment.isAdded());
        wFragment.i(fragment.isVisible());
        wFragment.g(fragment.getUserVisibleHint());
        wFragment.f(fragment.getTag());
        wFragment.d(fragment.getId());
        if (fragment.getView() != null) {
            wFragment.h(e.o(fragment.getView()));
        }
        List<Fragment> fragments = null;
        if (z4) {
            childFragmentManager = fragment.getChildFragmentManager();
        } else {
            try {
                childFragmentManager = (FragmentManager) com.bytedance.tools.codelocator.utils.a.a(fragment.getClass(), "mChildFragmentManager").get(fragment);
            } catch (Throwable th) {
                n.w(th, new StringBuilder("get mChildFragmentManager error, stackTrace: "), "CodeLocator");
                childFragmentManager = null;
            }
        }
        if (childFragmentManager != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                fragments = childFragmentManager.getFragments();
            } else {
                Field fieldA = com.bytedance.tools.codelocator.utils.a.a(childFragmentManager.getClass(), "mAdded");
                if (fieldA != null) {
                    try {
                        fragments = (List) fieldA.get(childFragmentManager);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (fragments != null && !fragments.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<Fragment> it = fragments.iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next(), z4));
            }
            if (!fragments.isEmpty()) {
                wFragment.b(arrayList);
            }
        }
        return wFragment;
    }

    public static WFragment f(androidx.fragment.app.Fragment fragment, boolean z4) {
        WFragment wFragment = new WFragment();
        wFragment.c(fragment.getClass().getName());
        wFragment.e(e.o(fragment));
        wFragment.a(fragment.isAdded());
        wFragment.i(fragment.isVisible());
        wFragment.g(fragment.getUserVisibleHint());
        wFragment.f(fragment.getTag());
        wFragment.d(fragment.getId());
        if (fragment.getView() != null) {
            wFragment.h(e.o(fragment.getView()));
        }
        List listE = null;
        if (z4) {
            s0 childFragmentManager = fragment.getChildFragmentManager();
            if (childFragmentManager != null) {
                listE = childFragmentManager.f1823c.e();
            }
        } else {
            try {
                listE = ((s0) com.bytedance.tools.codelocator.utils.a.a(fragment.getClass(), "mChildFragmentManager").get(fragment)).f1823c.e();
            } catch (Throwable th) {
                n.w(th, new StringBuilder("get childFragmentManager fragments error, stackTrace: "), "CodeLocator");
            }
        }
        if (listE != null && !listE.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(f((androidx.fragment.app.Fragment) it.next(), z4));
            }
            if (!listE.isEmpty()) {
                wFragment.b(arrayList);
            }
        }
        return wFragment;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:105:0x031b A[Catch: all -> 0x038a, TryCatch #4 {all -> 0x038a, blocks: (B:103:0x030b, B:105:0x031b, B:107:0x032d, B:110:0x034a), top: B:135:0x030b }] */
    /* JADX WARN: Code duplicated, block: B:107:0x032d A[Catch: all -> 0x038a, TryCatch #4 {all -> 0x038a, blocks: (B:103:0x030b, B:105:0x031b, B:107:0x032d, B:110:0x034a), top: B:135:0x030b }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0390  */
    /* JADX WARN: Code duplicated, block: B:116:0x039a  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f8 A[EDGE_INSN: B:139:0x02f8->B:99:0x02f8 BREAK  A[LOOP:0: B:96:0x02e1->B:98:0x02ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ea A[LOOP:0: B:96:0x02e1->B:98:0x02ea, LOOP_END] */
    public static WView g(View view, Rect rect) {
        Set set;
        Iterator it;
        Object obj;
        Field fieldA;
        Rect rect2;
        Field fieldA2;
        Rect rect3;
        WView wViewA;
        ArrayList arrayList;
        ViewGroup viewGroup;
        String str;
        String resourcePackageName;
        WView wView = new WView();
        wView.s(view.getId());
        wView.j(view.getClass().getName());
        wView.E(e.o(view));
        wView.h0(rect == null ? view.getTop() : rect.top);
        wView.x(rect == null ? view.getLeft() : rect.left);
        wView.M(rect == null ? view.getRight() : rect.right);
        wView.g(rect == null ? view.getBottom() : rect.bottom);
        wView.Q(view.getScrollX());
        wView.R(view.getScrollY());
        wView.O(view.getScaleX());
        wView.P(view.getScaleY());
        wView.J(view.getPivotX());
        wView.K(view.getPivotY());
        wView.j0(view.getTranslationX());
        wView.k0(view.getTranslationY());
        wView.e(view.getAlpha());
        Drawable background = view.getBackground();
        if (background instanceof ColorDrawable) {
            wView.f(e.H(((ColorDrawable) background).getColor()));
        }
        if (view.getTag(2131204496) != null) {
            wView.f((String) view.getTag(2131204496));
        } else if (background != null && !(background instanceof ColorDrawable)) {
            wView.f(background.toString());
            int iLastIndexOf = wView.b().lastIndexOf(46);
            if (iLastIndexOf > -1) {
                wView.f(wView.b().substring(iLastIndexOf + 1));
            }
        }
        Field fieldA3 = com.bytedance.tools.codelocator.utils.a.a(View.class, "mViewFlags");
        if (fieldA3 != null) {
            try {
                wView.p(((Integer) fieldA3.get(view)).intValue());
            } catch (Throwable unused) {
            }
        }
        wView.n(view.isEnabled());
        wView.l(view.isClickable());
        wView.z(view.isLongClickable());
        wView.r(view.isFocused());
        wView.q(view.isFocusable());
        wView.L(view.isPressed());
        wView.S(view.isSelected());
        int visibility = view.getVisibility();
        if (visibility == 0) {
            wView.n0('V');
        } else if (visibility != 4) {
            wView.n0('G');
        } else {
            wView.n0('I');
        }
        wView.F(view.getPaddingBottom());
        wView.G(view.getPaddingLeft());
        wView.H(view.getPaddingRight());
        wView.I(view.getPaddingTop());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            wView.B(marginLayoutParams.leftMargin);
            wView.C(marginLayoutParams.rightMargin);
            wView.D(marginLayoutParams.topMargin);
            wView.A(marginLayoutParams.bottomMargin);
        }
        if (layoutParams != null) {
            wView.w(layoutParams.width);
            wView.u(layoutParams.height);
        }
        c.f8641e.f3250l.getClass();
        int i3 = 0;
        wView.h(false);
        int id = view.getId();
        if (id != -1) {
            Resources resources = view.getResources();
            if (id > 0 && (id >> 24) != 0 && resources != null) {
                int i6 = (-16777216) & id;
                if (i6 == 2130706432) {
                    resourcePackageName = "app";
                } else if (i6 == 16777216) {
                    resourcePackageName = "android";
                } else {
                    try {
                        resourcePackageName = resources.getResourcePackageName(id);
                    } catch (Resources.NotFoundException unused2) {
                    }
                }
                wView.t(resourcePackageName + ":" + resources.getResourceEntryName(id));
            }
        }
        wView.k((String) view.getTag(2131204501));
        View.OnClickListener onClickListener = null;
        try {
            Object obj2 = com.bytedance.tools.codelocator.utils.a.a(View.class, "mListenerInfo").get(view);
            if (obj2 != null) {
                onClickListener = (View.OnClickListener) com.bytedance.tools.codelocator.utils.a.a(obj2.getClass(), "mOnClickListener").get(obj2);
            }
        } catch (Exception e7) {
            Log.d("CodeLocator", "getViewOnClickListener Failed " + Log.getStackTraceString(e7));
        }
        if (onClickListener != null && (str = (String) c.f8644i.get(Integer.valueOf(System.identityHashCode(onClickListener)))) != null) {
            if (wView.c() == null) {
                wView.k(str);
            } else if (!wView.c().contains(str)) {
                wView.k(str + "|" + wView.c());
            }
        }
        wView.o((String) view.getTag(2131204500));
        wView.o0((String) view.getTag(2131204507));
        wView.m((String) view.getTag(2131204498));
        wView.i0((String) view.getTag(2131204502));
        wView.m0((String) view.getTag(2131204506));
        wView.d((String) view.getTag(2131204504));
        wView.v(view.isLayoutRequested());
        try {
            try {
                if (!(view instanceof TextView)) {
                    if (view instanceof ImageView) {
                        b(wView, (ImageView) view);
                    } else if (view instanceof LinearLayout) {
                        wView.l0(3);
                    } else if (view instanceof FrameLayout) {
                        wView.l0(4);
                    } else if (view instanceof RelativeLayout) {
                        wView.l0(5);
                    }
                    if (view instanceof ViewGroup) {
                        arrayList = new ArrayList();
                        while (true) {
                            viewGroup = (ViewGroup) view;
                            if (i3 < viewGroup.getChildCount()) {
                                break;
                            }
                            arrayList.add(h(viewGroup.getChildAt(i3)));
                            i3++;
                        }
                        if (arrayList.size() > 0) {
                            wView.i(arrayList);
                        }
                    }
                    obj = com.bytedance.tools.codelocator.utils.a.a(view.getClass(), "mTouchDelegate").get(view);
                    fieldA = com.bytedance.tools.codelocator.utils.a.a(obj.getClass(), "mBounds");
                    if (fieldA != null) {
                        rect2 = (Rect) fieldA.get(obj);
                        fieldA2 = com.bytedance.tools.codelocator.utils.a.a(obj.getClass(), "mDelegateView");
                        if (fieldA2 != null) {
                            View view2 = (View) fieldA2.get(obj);
                            rect3 = new Rect();
                            view2.setEnabled(true);
                            view2.getHitRect(rect3);
                            wViewA = wView.a(e.o(view2));
                            if (rect2 != null && wViewA != null) {
                                wViewA.Y(m2.a.N(Math.abs(rect2.left - rect3.left)));
                                wViewA.a0(m2.a.N(Math.abs(rect2.top - rect3.top)));
                                wViewA.X(m2.a.N(Math.abs(rect2.bottom - rect3.bottom)));
                                wViewA.Z(m2.a.N(Math.abs(rect2.right - rect3.right)));
                            }
                        }
                    }
                    set = c.f8641e.f3257t;
                    if (set != null) {
                        it = set.iterator();
                        while (it.hasNext()) {
                            try {
                                ((ICodeLocatorProcessor) it.next()).processView(wView, view);
                            } catch (Throwable th) {
                                n.w(th, new StringBuilder("Process Error "), "CodeLocator");
                            }
                        }
                    }
                    return wView;
                }
                c(wView, (TextView) view);
                obj = com.bytedance.tools.codelocator.utils.a.a(view.getClass(), "mTouchDelegate").get(view);
                fieldA = com.bytedance.tools.codelocator.utils.a.a(obj.getClass(), "mBounds");
                if (fieldA != null) {
                    rect2 = (Rect) fieldA.get(obj);
                    fieldA2 = com.bytedance.tools.codelocator.utils.a.a(obj.getClass(), "mDelegateView");
                    if (fieldA2 != null) {
                        View view3 = (View) fieldA2.get(obj);
                        rect3 = new Rect();
                        view3.setEnabled(true);
                        view3.getHitRect(rect3);
                        wViewA = wView.a(e.o(view3));
                        if (rect2 != null) {
                            wViewA.Y(m2.a.N(Math.abs(rect2.left - rect3.left)));
                            wViewA.a0(m2.a.N(Math.abs(rect2.top - rect3.top)));
                            wViewA.X(m2.a.N(Math.abs(rect2.bottom - rect3.bottom)));
                            wViewA.Z(m2.a.N(Math.abs(rect2.right - rect3.right)));
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
        if (view instanceof ViewGroup) {
            arrayList = new ArrayList();
            while (true) {
                viewGroup = (ViewGroup) view;
                if (i3 < viewGroup.getChildCount()) {
                    break;
                    break;
                }
                arrayList.add(h(viewGroup.getChildAt(i3)));
                i3++;
            }
            if (arrayList.size() > 0) {
                wView.i(arrayList);
            }
        }
        set = c.f8641e.f3257t;
        if (set != null) {
            it = set.iterator();
            while (it.hasNext()) {
                ((ICodeLocatorProcessor) it.next()).processView(wView, view);
            }
        }
        return wView;
    }

    public static WView h(View view) {
        String strTrim;
        Method methodB;
        c.f8641e.f3250l.getClass();
        WView wViewG = g(view, null);
        z2.e eVar = c.f8641e.f3250l;
        c.e();
        eVar.getClass();
        try {
            Set setF = c.f();
            LinkedList linkedList = null;
            if (setF != null) {
                HashSet<String> hashSet = (HashSet) setF;
                if (!hashSet.isEmpty()) {
                    Class<?> cls = view.getClass();
                    LinkedList linkedList2 = null;
                    for (String str : hashSet) {
                        if (str != null && !str.isEmpty()) {
                            String strTrim2 = str.trim();
                            String string = "null";
                            if (strTrim2.toLowerCase().startsWith("f:")) {
                                String strTrim3 = strTrim2.substring(2).trim();
                                Field fieldA = com.bytedance.tools.codelocator.utils.a.a(cls, strTrim3);
                                if (fieldA != null) {
                                    Object obj = fieldA.get(view);
                                    if (obj != null) {
                                        string = obj.toString();
                                    }
                                    ExtraInfo extraInfo = new ExtraInfo(strTrim3, new ExtraAction(string, strTrim3));
                                    if (linkedList2 == null) {
                                        linkedList2 = new LinkedList();
                                    }
                                    linkedList2.add(extraInfo);
                                }
                            } else if (strTrim2.toLowerCase().startsWith("m:") && (methodB = com.bytedance.tools.codelocator.utils.a.b(cls, (strTrim = strTrim2.substring(2).trim()), null)) != null) {
                                Object objInvoke = methodB.invoke(view, null);
                                if (objInvoke != null) {
                                    string = objInvoke.toString();
                                }
                                ExtraInfo extraInfo2 = new ExtraInfo(strTrim, new ExtraAction(string, strTrim));
                                if (linkedList2 == null) {
                                    linkedList2 = new LinkedList();
                                }
                                linkedList2.add(extraInfo2);
                            }
                        }
                    }
                    linkedList = linkedList2;
                }
            }
            if (view != null && view.getTag(2131204503) != null) {
                Object tag = view.getTag(2131204503);
                ExtraInfo extraInfo3 = new ExtraInfo("CodeLocatorExtra", new ExtraAction(tag instanceof String ? tag.toString() : o2.c.f9395a.toJson(tag), "CodeLocatorExtra"));
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(extraInfo3);
            }
        } catch (Throwable th) {
            Log.e("CodeLocator", "processViewExtra error, " + Log.getStackTraceString(th));
        }
        return wViewG;
    }

    public static void i(View view, ArrayList arrayList) {
        Field fieldA;
        if (!(view instanceof ViewGroup) || (fieldA = com.bytedance.tools.codelocator.utils.a.a(ViewGroup.class, "mFirstTouchTarget")) == null) {
            return;
        }
        try {
            Object obj = fieldA.get(view);
            Field fieldA2 = com.bytedance.tools.codelocator.utils.a.a(obj.getClass(), "child");
            if (fieldA2 == null) {
                return;
            }
            View view2 = (View) fieldA2.get(obj);
            if (arrayList.size() == 0 || arrayList.get(arrayList.size() - 1) != view) {
                arrayList.add(view);
            }
            arrayList.add(view2);
            i(view2, arrayList);
        } catch (Throwable th) {
            n.u("获取点击View失败, 错误信息: ", "CodeLocator", th);
        }
    }

    public static void j(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i3 = configuration.colorMode & 3;
        int i6 = configuration2.colorMode & 3;
        if (i3 != i6) {
            configuration3.colorMode |= i6;
        }
        int i7 = configuration.colorMode & 12;
        int i8 = configuration2.colorMode & 12;
        if (i7 != i8) {
            configuration3.colorMode |= i8;
        }
    }

    public static List k(Activity activity, int i3, int i6) {
        int i7;
        ArrayList arrayList = new ArrayList();
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        View decorView = activity.getWindow().getDecorView();
        if (decorView != null) {
            arrayList.add(decorView);
        }
        try {
            Object obj = com.bytedance.tools.codelocator.utils.a.a(windowManager.getClass(), "mGlobal").get(windowManager);
            List list = (List) com.bytedance.tools.codelocator.utils.a.a(obj.getClass(), "mRoots").get(obj);
            IBinder iBinder = activity.getWindow().getAttributes().token;
            if (list != null && !list.isEmpty()) {
                for (Object obj2 : list) {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) com.bytedance.tools.codelocator.utils.a.a(obj2.getClass(), "mWindowAttributes").get(obj2);
                    if (layoutParams == null || layoutParams.token == iBinder || (i7 = layoutParams.type) == 1000 || i7 == 2038) {
                        View view = (View) com.bytedance.tools.codelocator.utils.a.a(obj2.getClass(), "mView").get(obj2);
                        if (decorView == null || view != decorView) {
                            arrayList.add(view);
                        }
                    }
                }
            }
            int iIndexOf = arrayList.indexOf(decorView);
            if (iIndexOf > -1) {
                arrayList.add((View) arrayList.remove(iIndexOf));
            }
        } catch (Exception e7) {
            n.t("getDialogWindow Fail ", e7, "CodeLocator");
        }
        ArrayList arrayList2 = new ArrayList();
        MotionEvent motionEventObtain = (i3 <= -1 || i6 <= -1) ? null : MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, i3, i6, 0);
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList.get(i9);
            i9++;
            View view2 = (View) obj3;
            if (motionEventObtain != null) {
                view2.dispatchTouchEvent(motionEventObtain);
            }
            i(view2, arrayList2);
            if (!arrayList2.isEmpty()) {
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            arrayList3.add(e.o((View) obj4));
        }
        return arrayList3;
    }

    public static boolean l(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable th) {
            n.w(th, new StringBuilder("检测是否Debug错误 "), "CodeLocator");
            return false;
        }
    }

    public static synchronized boolean m(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f9050a;
        if (context2 != null && (bool = f9051b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f9051b = null;
        if (Build.VERSION.SDK_INT >= 26) {
            f9051b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f9051b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f9051b = Boolean.FALSE;
            }
        }
        f9050a = applicationContext;
        return f9051b.booleanValue();
    }

    public static void n(WFile wFile, File file, boolean z4) {
        String absolutePath = file.getAbsolutePath();
        int iLastIndexOf = file.getAbsolutePath().lastIndexOf(File.separatorChar);
        if (iLastIndexOf <= 0) {
            wFile.b().add(d(file, z4));
        }
        String[] strArrSplit = absolutePath.substring(1, iLastIndexOf).split(File.separator);
        int length = strArrSplit.length;
        int i3 = 0;
        while (i3 < length) {
            String str = strArrSplit[i3];
            WFile wFile2 = new WFile();
            wFile2.g(false);
            wFile2.h(z4);
            wFile2.k(str);
            wFile2.f(true);
            if (File.separator.equals(wFile.a())) {
                wFile2.d(wFile.a() + wFile2.c());
            } else {
                wFile2.d(wFile.a() + File.separatorChar + wFile2.c());
            }
            if (wFile.b() == null) {
                wFile.e(new ArrayList());
            }
            wFile.b().add(wFile2);
            i3++;
            wFile = wFile2;
        }
        if (wFile.b() == null) {
            wFile.e(new ArrayList());
        }
        wFile.b().add(d(file, z4));
    }
}
