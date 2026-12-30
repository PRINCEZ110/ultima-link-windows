package d0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.appcompat.app.l0;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f8277a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f8278b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f8279c = new Object();

    public static Typeface a(Context context, int i3) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i3, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    public static Typeface b(Context context, int i3, TypedValue typedValue, int i6, b bVar, boolean z4, boolean z6) {
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i3) + "\" (" + Integer.toHexString(i3) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i7 = typedValue.assetCookie;
            p.f fVar = e0.g.f8381b;
            Typeface typeface = (Typeface) fVar.a(e0.g.b(resources, i3, string, i7, i6));
            if (typeface != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new l0(11, bVar, typeface));
                }
                typefaceA = typeface;
            } else if (!z6) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        e eVarI = b.i(resources.getXml(i3), resources);
                        if (eVarI == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (bVar != null) {
                                bVar.a(-3);
                            }
                        } else {
                            typefaceA = e0.g.a(context, eVarI, resources, i3, string, typedValue.assetCookie, i6, bVar, z4);
                        }
                    } else {
                        int i8 = typedValue.assetCookie;
                        Typeface typefaceM = e0.g.f8380a.m(context, resources, i3, string, i6);
                        if (typefaceM != null) {
                            fVar.b(e0.g.b(resources, i3, string, i8, i6), typefaceM);
                        }
                        if (bVar != null) {
                            if (typefaceM != null) {
                                new Handler(Looper.getMainLooper()).post(new l0(11, bVar, typefaceM));
                            } else {
                                bVar.a(-3);
                            }
                        }
                        typefaceA = typefaceM;
                    }
                } catch (IOException e7) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e7);
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                } catch (XmlPullParserException e8) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e8);
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                }
            }
        } else if (bVar != null) {
            bVar.a(-3);
        }
        if (typefaceA != null || bVar != null || z6) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i3) + " could not be retrieved.");
    }
}
