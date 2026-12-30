package s;

import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f9987b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9988a = new HashMap();

    static {
        HashMap map = new HashMap();
        f9987b = map;
        try {
            map.put("KeyAttribute", b.class.getConstructor(null));
            map.put("KeyPosition", j.class.getConstructor(null));
            map.put("KeyCycle", c.class.getConstructor(null));
            map.put("KeyTimeCycle", k.class.getConstructor(null));
            map.put("KeyTrigger", l.class.getConstructor(null));
        } catch (NoSuchMethodException e7) {
            Log.e("KeyFrames", "unable to load", e7);
        }
    }

    public i(XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    HashMap map = f9987b;
                    if (map.containsKey(name)) {
                        try {
                            if (((Constructor) map.get(name)).newInstance(null) != null) {
                                throw new ClassCastException();
                            }
                            Xml.asAttributeSet(xmlResourceParser);
                            throw null;
                        } catch (Exception e7) {
                            Log.e("KeyFrames", "unable to create ", e7);
                            eventType = xmlResourceParser.next();
                        }
                    } else {
                        name.equalsIgnoreCase("CustomAttribute");
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        } catch (XmlPullParserException e9) {
            e9.printStackTrace();
        }
    }

    public final void a(n nVar) {
        Integer numValueOf = Integer.valueOf(nVar.f10010b);
        HashMap map = this.f9988a;
        ArrayList arrayList = (ArrayList) map.get(numValueOf);
        if (arrayList != null) {
            nVar.f10027u.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) map.get(-1);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                String str = ((androidx.constraintlayout.widget.c) nVar.f10009a.getLayoutParams()).U;
                throw null;
            }
        }
    }
}
