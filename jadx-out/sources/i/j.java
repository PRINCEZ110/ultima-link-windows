package i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.o1;
import androidx.exifinterface.media.ExifInterface;
import com.bluetrum.fota.OtaConstants;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f8626e;
    public static final Class[] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f8627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f8628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8630d;

    static {
        Class[] clsArr = {Context.class};
        f8626e = clsArr;
        f = clsArr;
    }

    public j(Context context) {
        super(context);
        this.f8629c = context;
        Object[] objArr = {context};
        this.f8627a = objArr;
        this.f8628b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i3;
        ColorStateList colorStateList;
        i iVar = new i(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i3 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z4 = false;
        boolean z6 = false;
        String str = null;
        while (!z4) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i3) {
                if (!z6) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.f8629c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f8362r);
                        iVar.f8603b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        iVar.f8604c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        iVar.f8605d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        iVar.f8606e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        iVar.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        iVar.f8607g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        u0 u0VarI = u0.I(context, attributeSet, e.a.f8363s);
                        TypedArray typedArray = (TypedArray) u0VarI.f423c;
                        iVar.f8609i = typedArray.getResourceId(2, 0);
                        iVar.f8610j = (typedArray.getInt(5, iVar.f8604c) & (-65536)) | (typedArray.getInt(6, iVar.f8605d) & ExifInterface.COLOR_SPACE_UNCALIBRATED);
                        iVar.f8611k = typedArray.getText(7);
                        iVar.f8612l = typedArray.getText(8);
                        iVar.m = typedArray.getResourceId(0, 0);
                        String string = typedArray.getString(9);
                        iVar.f8613n = string == null ? (char) 0 : string.charAt(0);
                        iVar.f8614o = typedArray.getInt(16, OtaConstants.DEFAULT_BLOCK_SIZE);
                        String string2 = typedArray.getString(10);
                        iVar.f8615p = string2 == null ? (char) 0 : string2.charAt(0);
                        iVar.f8616q = typedArray.getInt(20, OtaConstants.DEFAULT_BLOCK_SIZE);
                        if (typedArray.hasValue(11)) {
                            iVar.f8617r = typedArray.getBoolean(11, false) ? 1 : 0;
                        } else {
                            iVar.f8617r = iVar.f8606e;
                        }
                        iVar.f8618s = typedArray.getBoolean(3, false);
                        iVar.f8619t = typedArray.getBoolean(4, iVar.f);
                        iVar.f8620u = typedArray.getBoolean(1, iVar.f8607g);
                        iVar.f8621v = typedArray.getInt(21, -1);
                        iVar.f8624y = typedArray.getString(12);
                        iVar.f8622w = typedArray.getResourceId(13, 0);
                        iVar.f8623x = typedArray.getString(15);
                        String string3 = typedArray.getString(14);
                        boolean z7 = string3 != null;
                        if (z7 && iVar.f8622w == 0 && iVar.f8623x == null) {
                            iVar.f8625z = (n0.d) iVar.a(string3, f, this.f8628b);
                        } else {
                            if (z7) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            iVar.f8625z = null;
                        }
                        iVar.A = typedArray.getText(17);
                        iVar.B = typedArray.getText(22);
                        if (typedArray.hasValue(19)) {
                            iVar.D = o1.c(typedArray.getInt(19, -1), iVar.D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            iVar.D = null;
                        }
                        if (typedArray.hasValue(18)) {
                            iVar.C = u0VarI.x(18);
                        } else {
                            iVar.C = colorStateList;
                        }
                        u0VarI.L();
                        iVar.f8608h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        iVar.f8608h = true;
                        SubMenu subMenuAddSubMenu = iVar.f8602a.addSubMenu(iVar.f8603b, iVar.f8609i, iVar.f8610j, iVar.f8611k);
                        iVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z6 = true;
                    }
                }
                z4 = z4;
            } else if (eventType != 3) {
                z4 = z4;
            } else {
                String name3 = xmlPullParser.getName();
                if (z6 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z6 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        iVar.f8603b = 0;
                        iVar.f8604c = 0;
                        iVar.f8605d = 0;
                        iVar.f8606e = 0;
                        iVar.f = true;
                        iVar.f8607g = true;
                    } else if (name3.equals("item")) {
                        if (!iVar.f8608h) {
                            n0.d dVar = iVar.f8625z;
                            if (dVar == null || !((j.n) dVar).f8810b.hasSubMenu()) {
                                iVar.f8608h = true;
                                iVar.b(iVar.f8602a.add(iVar.f8603b, iVar.f8609i, iVar.f8610j, iVar.f8611k));
                            } else {
                                iVar.f8608h = true;
                                iVar.b(iVar.f8602a.addSubMenu(iVar.f8603b, iVar.f8609i, iVar.f8610j, iVar.f8611k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z4 = true;
                    }
                    z4 = z4;
                }
            }
            eventType = xmlPullParser.next();
            i3 = 2;
            z4 = z4;
            z6 = z6;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i3, Menu menu) {
        if (!(menu instanceof j.k)) {
            super.inflate(i3, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f8629c.getResources().getLayout(i3);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e7) {
                    throw new InflateException("Error inflating menu XML", e7);
                }
            } catch (XmlPullParserException e8) {
                throw new InflateException("Error inflating menu XML", e8);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
