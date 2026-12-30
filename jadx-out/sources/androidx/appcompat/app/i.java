package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements o0.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f362b;

    public i() {
        this.f362b = new int[10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public j a() {
        e eVar = (e) this.f362b;
        j jVar = new j(eVar.f287a, this.f361a);
        View view = eVar.f291e;
        h hVar = jVar.f369e;
        if (view != null) {
            hVar.f350n = view;
        } else {
            CharSequence charSequence = eVar.f290d;
            if (charSequence != null) {
                hVar.f342d = charSequence;
                TextView textView = hVar.f349l;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = eVar.f289c;
            if (drawable != null) {
                hVar.f347j = drawable;
                ImageView imageView = hVar.f348k;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    hVar.f348k.setImageDrawable(drawable);
                }
            }
        }
        if (eVar.f292g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) eVar.f288b.inflate(hVar.f354r, (ViewGroup) null);
            int i3 = eVar.f294i ? hVar.f355s : hVar.f356t;
            Object obj = eVar.f292g;
            ?? gVar = obj;
            if (obj == null) {
                gVar = new g(eVar.f287a, i3, R.id.text1, null);
            }
            hVar.f351o = gVar;
            hVar.f352p = eVar.f295j;
            if (eVar.f293h != null) {
                alertController$RecycleListView.setOnItemClickListener(new d(eVar, hVar));
            }
            if (eVar.f294i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            hVar.f343e = alertController$RecycleListView;
        }
        jVar.setCancelable(true);
        jVar.setCanceledOnTouchOutside(true);
        jVar.setOnCancelListener(null);
        jVar.setOnDismissListener(null);
        j.l lVar = eVar.f;
        if (lVar != null) {
            jVar.setOnKeyListener(lVar);
        }
        return jVar;
    }

    @Override // o0.t
    public boolean b(View view) {
        ((BottomSheetBehavior) this.f362b).C(this.f361a);
        return true;
    }

    public int c() {
        return (this.f361a & 128) != 0 ? ((int[]) this.f362b)[7] : ExifInterface.COLOR_SPACE_UNCALIBRATED;
    }

    public void d(int i3, int i6) {
        if (i3 >= 0) {
            int[] iArr = (int[]) this.f362b;
            if (i3 >= iArr.length) {
                return;
            }
            this.f361a = (1 << i3) | this.f361a;
            iArr[i3] = i6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    public int e(int i3) {
        float f = -1;
        SparseArray sparseArray = (SparseArray) this.f362b;
        int i6 = 0;
        if (-1 == i3) {
            androidx.constraintlayout.widget.r rVar = i3 == -1 ? (androidx.constraintlayout.widget.r) sparseArray.valueAt(0) : (androidx.constraintlayout.widget.r) sparseArray.get(-1);
            if (rVar != null) {
                ArrayList arrayList = rVar.f1411b;
                while (true) {
                    if (i6 >= arrayList.size()) {
                        i6 = -1;
                        break;
                    }
                    if (((androidx.constraintlayout.widget.s) arrayList.get(i6)).a(f, f)) {
                        break;
                    }
                    i6++;
                }
                if (-1 != i6) {
                    return i6 == -1 ? rVar.f1412c : ((androidx.constraintlayout.widget.s) arrayList.get(i6)).f1417e;
                }
            }
        } else {
            androidx.constraintlayout.widget.r rVar2 = (androidx.constraintlayout.widget.r) sparseArray.get(i3);
            if (rVar2 != null) {
                ArrayList arrayList2 = rVar2.f1411b;
                while (i6 < arrayList2.size()) {
                    if (((androidx.constraintlayout.widget.s) arrayList2.get(i6)).a(f, f)) {
                        return i6 == -1 ? rVar2.f1412c : ((androidx.constraintlayout.widget.s) arrayList2.get(i6)).f1417e;
                    }
                    i6++;
                }
                i6 = -1;
                if (i6 == -1) {
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2 A[Catch: IOException -> 0x0054, XmlPullParserException -> 0x0057, TryCatch #2 {IOException -> 0x0054, XmlPullParserException -> 0x0057, blocks: (B:8:0x0034, B:18:0x0048, B:44:0x00bc, B:25:0x005a, B:26:0x0062, B:42:0x00a2, B:28:0x0066, B:30:0x006e, B:32:0x0075, B:33:0x007b, B:36:0x0082, B:39:0x008b, B:41:0x0093, B:43:0x00b9), top: B:49:0x0034 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00a2, please report this as an issue */
    public i(Context context, XmlResourceParser xmlResourceParser) {
        this.f361a = -1;
        this.f362b = new SparseArray();
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.q.f1406r);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 0) {
                this.f361a = typedArrayObtainStyledAttributes.getResourceId(index, this.f361a);
            }
        }
        try {
            int eventType = xmlResourceParser.getEventType();
            androidx.constraintlayout.widget.r rVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType != 2) {
                    if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                rVar = new androidx.constraintlayout.widget.r(context, xmlResourceParser);
                                ((SparseArray) this.f362b).put(rVar.f1410a, rVar);
                            } else {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        case 1301459538:
                            if (!name.equals("LayoutDescription")) {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                androidx.constraintlayout.widget.s sVar = new androidx.constraintlayout.widget.s(context, xmlResourceParser);
                                if (rVar != null) {
                                    rVar.f1411b.add(sVar);
                                }
                            } else {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        default:
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            break;
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    public i(ArrayList arrayList) {
        this.f361a = 0;
        this.f362b = arrayList;
    }

    public i(Context context) {
        int iD = j.d(context, 0);
        this.f362b = new e(new ContextThemeWrapper(context, j.d(context, iD)));
        this.f361a = iD;
    }

    public i(int i3, k0.g[] gVarArr) {
        this.f361a = i3;
        this.f362b = gVarArr;
    }

    public i(BottomSheetBehavior bottomSheetBehavior, int i3) {
        this.f362b = bottomSheetBehavior;
        this.f361a = i3;
    }
}
