package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1307b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1308c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f1309d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f1310e = new SparseArray();

    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[Catch: IOException -> 0x0050, XmlPullParserException -> 0x0052, TryCatch #2 {IOException -> 0x0050, XmlPullParserException -> 0x0052, blocks: (B:3:0x0020, B:36:0x00a1, B:10:0x002f, B:11:0x0037, B:34:0x0087, B:13:0x003b, B:15:0x0043, B:17:0x004a, B:22:0x0054, B:25:0x005d, B:28:0x0066, B:30:0x006e, B:31:0x007b, B:33:0x0083, B:35:0x009e), top: B:41:0x0020 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0087, please report this as an issue */
    public g(Context context, ConstraintLayout constraintLayout, int i3) {
        this.f1306a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            e eVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                a(context, xml);
                            } else {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                eVar = new e(context, xml);
                                this.f1309d.put(eVar.f1297a, eVar);
                            } else {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                f fVar = new f(context, xml);
                                if (eVar != null) {
                                    eVar.f1298b.add(fVar);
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
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        m mVar = new m();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            if ("id".equals(xmlResourceParser.getAttributeName(i3))) {
                String attributeValue = xmlResourceParser.getAttributeValue(i3);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                mVar.k(context, xmlResourceParser);
                this.f1310e.put(identifier, mVar);
                return;
            }
        }
    }

    public final void b(float f, float f3, int i3) {
        int i6 = this.f1307b;
        int i7 = 0;
        ConstraintLayout constraintLayout = this.f1306a;
        SparseArray sparseArray = this.f1309d;
        if (i6 == i3) {
            e eVar = i3 == -1 ? (e) sparseArray.valueAt(0) : (e) sparseArray.get(i6);
            int i8 = this.f1308c;
            if (i8 == -1 || !((f) eVar.f1298b.get(i8)).a(f, f3)) {
                ArrayList arrayList = eVar.f1298b;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        i7 = -1;
                        break;
                    } else if (((f) arrayList.get(i7)).a(f, f3)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                ArrayList arrayList2 = eVar.f1298b;
                if (this.f1308c == i7) {
                    return;
                }
                m mVar = i7 == -1 ? null : ((f) arrayList2.get(i7)).f;
                if (i7 != -1) {
                    int i9 = ((f) arrayList2.get(i7)).f1305e;
                }
                if (mVar == null) {
                    return;
                }
                this.f1308c = i7;
                mVar.b(constraintLayout);
                return;
            }
            return;
        }
        this.f1307b = i3;
        e eVar2 = (e) sparseArray.get(i3);
        ArrayList arrayList3 = eVar2.f1298b;
        while (true) {
            if (i7 >= arrayList3.size()) {
                i7 = -1;
                break;
            } else if (((f) arrayList3.get(i7)).a(f, f3)) {
                break;
            } else {
                i7++;
            }
        }
        ArrayList arrayList4 = eVar2.f1298b;
        m mVar2 = i7 == -1 ? eVar2.f1300d : ((f) arrayList4.get(i7)).f;
        if (i7 != -1) {
            int i10 = ((f) arrayList4.get(i7)).f1305e;
        }
        if (mVar2 != null) {
            this.f1308c = i7;
            mVar2.b(constraintLayout);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i3 + ", dim =" + f + ", " + f3);
    }
}
