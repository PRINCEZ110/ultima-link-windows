package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.bluetrum.fota.OtaError;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.constant.GattError;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1374d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f1375e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1376a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1377b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1378c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1375e = sparseIntArray;
        sparseIntArray.append(76, 25);
        sparseIntArray.append(77, 26);
        sparseIntArray.append(79, 29);
        sparseIntArray.append(80, 30);
        sparseIntArray.append(86, 36);
        sparseIntArray.append(85, 35);
        sparseIntArray.append(58, 4);
        sparseIntArray.append(57, 3);
        sparseIntArray.append(55, 1);
        sparseIntArray.append(94, 6);
        sparseIntArray.append(95, 7);
        sparseIntArray.append(65, 17);
        sparseIntArray.append(66, 18);
        sparseIntArray.append(67, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(81, 32);
        sparseIntArray.append(82, 33);
        sparseIntArray.append(64, 10);
        sparseIntArray.append(63, 9);
        sparseIntArray.append(98, 13);
        sparseIntArray.append(101, 16);
        sparseIntArray.append(99, 14);
        sparseIntArray.append(96, 11);
        sparseIntArray.append(100, 15);
        sparseIntArray.append(97, 12);
        sparseIntArray.append(89, 40);
        sparseIntArray.append(74, 39);
        sparseIntArray.append(73, 41);
        sparseIntArray.append(88, 42);
        sparseIntArray.append(72, 20);
        sparseIntArray.append(87, 37);
        sparseIntArray.append(62, 5);
        sparseIntArray.append(75, 82);
        sparseIntArray.append(84, 82);
        sparseIntArray.append(78, 82);
        sparseIntArray.append(56, 82);
        sparseIntArray.append(54, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(90, 54);
        sparseIntArray.append(68, 55);
        sparseIntArray.append(91, 56);
        sparseIntArray.append(69, 57);
        sparseIntArray.append(92, 58);
        sparseIntArray.append(70, 59);
        sparseIntArray.append(59, 61);
        sparseIntArray.append(61, 62);
        sparseIntArray.append(60, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(com.umeng.ccg.c.f7655g, 65);
        sparseIntArray.append(33, 66);
        sparseIntArray.append(com.umeng.ccg.c.f7656h, 67);
        sparseIntArray.append(com.umeng.ccg.c.f7653d, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(com.umeng.ccg.c.f7652c, 68);
        sparseIntArray.append(93, 69);
        sparseIntArray.append(71, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(com.umeng.ccg.c.f7654e, 76);
        sparseIntArray.append(83, 77);
        sparseIntArray.append(108, 78);
        sparseIntArray.append(53, 80);
        sparseIntArray.append(52, 81);
    }

    public static int[] g(Barrier barrier, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i3 = 0;
        int i6 = 0;
        while (i3 < strArrSplit.length) {
            String strTrim = strArrSplit[i3].trim();
            try {
                iIntValue = p.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i6] = iIntValue;
            i3++;
            i6++;
        }
        return i6 != strArrSplit.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    public static h h(Context context, AttributeSet attributeSet) {
        h hVar = new h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1391a);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            k kVar = hVar.f1312b;
            j jVar = hVar.f1313c;
            l lVar = hVar.f1315e;
            i iVar = hVar.f1314d;
            if (index != 1 && 23 != index && 24 != index) {
                jVar.f1351a = true;
                iVar.f1319b = true;
                kVar.f1357a = true;
                lVar.f1363a = true;
            }
            SparseIntArray sparseIntArray = f1375e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    iVar.f1339p = l(typedArrayObtainStyledAttributes, index, iVar.f1339p);
                    break;
                case 2:
                    iVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.G);
                    break;
                case 3:
                    iVar.f1338o = l(typedArrayObtainStyledAttributes, index, iVar.f1338o);
                    break;
                case 4:
                    iVar.f1337n = l(typedArrayObtainStyledAttributes, index, iVar.f1337n);
                    break;
                case 5:
                    iVar.f1346w = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    iVar.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.A);
                    break;
                case 7:
                    iVar.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.B);
                    break;
                case 8:
                    iVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.H);
                    break;
                case 9:
                    iVar.f1343t = l(typedArrayObtainStyledAttributes, index, iVar.f1343t);
                    break;
                case 10:
                    iVar.f1342s = l(typedArrayObtainStyledAttributes, index, iVar.f1342s);
                    break;
                case 11:
                    iVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.M);
                    break;
                case 12:
                    iVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.N);
                    break;
                case 13:
                    iVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.J);
                    break;
                case 14:
                    iVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.L);
                    break;
                case 15:
                    iVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.O);
                    break;
                case 16:
                    iVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.K);
                    break;
                case 17:
                    iVar.f1325e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.f1325e);
                    break;
                case 18:
                    iVar.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.f);
                    break;
                case 19:
                    iVar.f1328g = typedArrayObtainStyledAttributes.getFloat(index, iVar.f1328g);
                    break;
                case 20:
                    iVar.f1344u = typedArrayObtainStyledAttributes.getFloat(index, iVar.f1344u);
                    break;
                case 21:
                    iVar.f1323d = typedArrayObtainStyledAttributes.getLayoutDimension(index, iVar.f1323d);
                    break;
                case 22:
                    int i6 = typedArrayObtainStyledAttributes.getInt(index, kVar.f1358b);
                    kVar.f1358b = i6;
                    kVar.f1358b = f1374d[i6];
                    break;
                case 23:
                    iVar.f1321c = typedArrayObtainStyledAttributes.getLayoutDimension(index, iVar.f1321c);
                    break;
                case 24:
                    iVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.D);
                    break;
                case 25:
                    iVar.f1330h = l(typedArrayObtainStyledAttributes, index, iVar.f1330h);
                    break;
                case 26:
                    iVar.f1332i = l(typedArrayObtainStyledAttributes, index, iVar.f1332i);
                    break;
                case 27:
                    iVar.C = typedArrayObtainStyledAttributes.getInt(index, iVar.C);
                    break;
                case 28:
                    iVar.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.E);
                    break;
                case 29:
                    iVar.f1333j = l(typedArrayObtainStyledAttributes, index, iVar.f1333j);
                    break;
                case 30:
                    iVar.f1335k = l(typedArrayObtainStyledAttributes, index, iVar.f1335k);
                    break;
                case 31:
                    iVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.I);
                    break;
                case 32:
                    iVar.f1340q = l(typedArrayObtainStyledAttributes, index, iVar.f1340q);
                    break;
                case 33:
                    iVar.f1341r = l(typedArrayObtainStyledAttributes, index, iVar.f1341r);
                    break;
                case 34:
                    iVar.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.F);
                    break;
                case 35:
                    iVar.m = l(typedArrayObtainStyledAttributes, index, iVar.m);
                    break;
                case 36:
                    iVar.f1336l = l(typedArrayObtainStyledAttributes, index, iVar.f1336l);
                    break;
                case 37:
                    iVar.f1345v = typedArrayObtainStyledAttributes.getFloat(index, iVar.f1345v);
                    break;
                case 38:
                    hVar.f1311a = typedArrayObtainStyledAttributes.getResourceId(index, hVar.f1311a);
                    break;
                case Command.CMD_DEV_PARAM_EXTEND /* 39 */:
                    iVar.Q = typedArrayObtainStyledAttributes.getFloat(index, iVar.Q);
                    break;
                case Command.CMD_SMALL_FILE_TRANSFER /* 40 */:
                    iVar.P = typedArrayObtainStyledAttributes.getFloat(index, iVar.P);
                    break;
                case Command.CMD_READ_ERROR_MSG /* 41 */:
                    iVar.R = typedArrayObtainStyledAttributes.getInt(index, iVar.R);
                    break;
                case 42:
                    iVar.S = typedArrayObtainStyledAttributes.getInt(index, iVar.S);
                    break;
                case 43:
                    kVar.f1360d = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1360d);
                    break;
                case 44:
                    lVar.f1373l = true;
                    lVar.m = typedArrayObtainStyledAttributes.getDimension(index, lVar.m);
                    break;
                case 45:
                    lVar.f1365c = typedArrayObtainStyledAttributes.getFloat(index, lVar.f1365c);
                    break;
                case 46:
                    lVar.f1366d = typedArrayObtainStyledAttributes.getFloat(index, lVar.f1366d);
                    break;
                case 47:
                    lVar.f1367e = typedArrayObtainStyledAttributes.getFloat(index, lVar.f1367e);
                    break;
                case Command.CMD_DATA_TRANSFER /* 48 */:
                    lVar.f = typedArrayObtainStyledAttributes.getFloat(index, lVar.f);
                    break;
                case Command.CMD_QUERY_CONNECTED_PHONE_BT_INFO /* 49 */:
                    lVar.f1368g = typedArrayObtainStyledAttributes.getDimension(index, lVar.f1368g);
                    break;
                case 50:
                    lVar.f1369h = typedArrayObtainStyledAttributes.getDimension(index, lVar.f1369h);
                    break;
                case Command.CMD_PUBLIC_SETTINGS /* 51 */:
                    lVar.f1370i = typedArrayObtainStyledAttributes.getDimension(index, lVar.f1370i);
                    break;
                case Command.CMD_TRANSLATION_MODE /* 52 */:
                    lVar.f1371j = typedArrayObtainStyledAttributes.getDimension(index, lVar.f1371j);
                    break;
                case Command.CMD_AURACAST_ASSISTANT /* 53 */:
                    lVar.f1372k = typedArrayObtainStyledAttributes.getDimension(index, lVar.f1372k);
                    break;
                case 54:
                    iVar.T = typedArrayObtainStyledAttributes.getInt(index, iVar.T);
                    break;
                case 55:
                    iVar.U = typedArrayObtainStyledAttributes.getInt(index, iVar.U);
                    break;
                case 56:
                    iVar.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.V);
                    break;
                case 57:
                    iVar.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.W);
                    break;
                case 58:
                    iVar.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.X);
                    break;
                case 59:
                    iVar.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.Y);
                    break;
                case 60:
                    lVar.f1364b = typedArrayObtainStyledAttributes.getFloat(index, lVar.f1364b);
                    break;
                case 61:
                    iVar.f1347x = l(typedArrayObtainStyledAttributes, index, iVar.f1347x);
                    break;
                case GattError.GATT_CONN_FAIL_ESTABLISH /* 62 */:
                    iVar.f1348y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.f1348y);
                    break;
                case 63:
                    iVar.f1349z = typedArrayObtainStyledAttributes.getFloat(index, iVar.f1349z);
                    break;
                case 64:
                    jVar.f1352b = l(typedArrayObtainStyledAttributes, index, jVar.f1352b);
                    break;
                case OtaError.ERROR_CODE_WRONG_DATA_LEN /* 65 */:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        jVar.f1353c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        jVar.f1353c = r.e.f9944c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    jVar.f1355e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 67:
                    jVar.f1356g = typedArrayObtainStyledAttributes.getFloat(index, jVar.f1356g);
                    break;
                case 68:
                    kVar.f1361e = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1361e);
                    break;
                case 69:
                    iVar.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    iVar.f1318a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    iVar.f1320b0 = typedArrayObtainStyledAttributes.getInt(index, iVar.f1320b0);
                    break;
                case 73:
                    iVar.f1322c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.f1322c0);
                    break;
                case 74:
                    iVar.f1327f0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 75:
                    iVar.f1334j0 = typedArrayObtainStyledAttributes.getBoolean(index, iVar.f1334j0);
                    break;
                case BluetoothConstant.APPLE_VID /* 76 */:
                    jVar.f1354d = typedArrayObtainStyledAttributes.getInt(index, jVar.f1354d);
                    break;
                case 77:
                    iVar.f1329g0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    kVar.f1359c = typedArrayObtainStyledAttributes.getInt(index, kVar.f1359c);
                    break;
                case 79:
                    jVar.f = typedArrayObtainStyledAttributes.getFloat(index, jVar.f);
                    break;
                case 80:
                    iVar.f1331h0 = typedArrayObtainStyledAttributes.getBoolean(index, iVar.f1331h0);
                    break;
                case 81:
                    iVar.i0 = typedArrayObtainStyledAttributes.getBoolean(index, iVar.i0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return hVar;
    }

    public static int l(TypedArray typedArray, int i3, int i6) {
        int resourceId = typedArray.getResourceId(i3, i6);
        return resourceId == -1 ? typedArray.getInt(i3, -1) : resourceId;
    }

    public static String m(int i3) {
        switch (i3) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(MotionLayout motionLayout) {
        int childCount = motionLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = motionLayout.getChildAt(i3);
            int id = childAt.getId();
            Integer numValueOf = Integer.valueOf(id);
            HashMap map = this.f1378c;
            if (!map.containsKey(numValueOf)) {
                Log.v("ConstraintSet", "id unknown " + no.nordicsemi.android.support.v18.scanner.b.G(childAt));
            } else {
                if (this.f1377b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id))) {
                    a.f(childAt, ((h) map.get(Integer.valueOf(id))).f);
                }
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.f1378c;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + no.nordicsemi.android.support.v18.scanner.b.G(childAt));
            } else {
                if (this.f1377b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        h hVar = (h) map.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            hVar.f1314d.f1324d0 = 1;
                        }
                        i iVar = hVar.f1314d;
                        k kVar = hVar.f1312b;
                        l lVar = hVar.f1315e;
                        int i6 = iVar.f1324d0;
                        if (i6 != -1 && i6 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(iVar.f1320b0);
                            barrier.setMargin(iVar.f1322c0);
                            barrier.setAllowsGoneWidget(iVar.f1334j0);
                            int[] iArr = iVar.f1326e0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = iVar.f1327f0;
                                if (str != null) {
                                    int[] iArrG = g(barrier, str);
                                    iVar.f1326e0 = iArrG;
                                    barrier.setReferencedIds(iArrG);
                                }
                            }
                        }
                        c cVar = (c) childAt.getLayoutParams();
                        cVar.a();
                        hVar.a(cVar);
                        a.f(childAt, hVar.f);
                        childAt.setLayoutParams(cVar);
                        if (kVar.f1359c == 0) {
                            childAt.setVisibility(kVar.f1358b);
                        }
                        childAt.setAlpha(kVar.f1360d);
                        childAt.setRotation(lVar.f1364b);
                        childAt.setRotationX(lVar.f1365c);
                        childAt.setRotationY(lVar.f1366d);
                        childAt.setScaleX(lVar.f1367e);
                        childAt.setScaleY(lVar.f);
                        if (!Float.isNaN(lVar.f1368g)) {
                            childAt.setPivotX(lVar.f1368g);
                        }
                        if (!Float.isNaN(lVar.f1369h)) {
                            childAt.setPivotY(lVar.f1369h);
                        }
                        childAt.setTranslationX(lVar.f1370i);
                        childAt.setTranslationY(lVar.f1371j);
                        childAt.setTranslationZ(lVar.f1372k);
                        if (lVar.f1373l) {
                            childAt.setElevation(lVar.m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            h hVar2 = (h) map.get(num);
            i iVar2 = hVar2.f1314d;
            int i7 = iVar2.f1324d0;
            if (i7 != -1 && i7 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = iVar2.f1326e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = iVar2.f1327f0;
                    if (str2 != null) {
                        int[] iArrG2 = g(barrier2, str2);
                        iVar2.f1326e0 = iArrG2;
                        barrier2.setReferencedIds(iArrG2);
                    }
                }
                barrier2.setType(iVar2.f1320b0);
                barrier2.setMargin(iVar2.f1322c0);
                c cVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.l();
                hVar2.a(cVarGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, cVarGenerateDefaultLayoutParams);
            }
            if (iVar2.f1317a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                c cVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                hVar2.a(cVarGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, cVarGenerateDefaultLayoutParams2);
            }
        }
    }

    public final void d(int i3, int i6) {
        Integer numValueOf = Integer.valueOf(i3);
        HashMap map = this.f1378c;
        if (map.containsKey(numValueOf)) {
            h hVar = (h) map.get(Integer.valueOf(i3));
            switch (i6) {
                case 1:
                    i iVar = hVar.f1314d;
                    iVar.f1332i = -1;
                    iVar.f1330h = -1;
                    iVar.D = -1;
                    iVar.J = -1;
                    return;
                case 2:
                    i iVar2 = hVar.f1314d;
                    iVar2.f1335k = -1;
                    iVar2.f1333j = -1;
                    iVar2.E = -1;
                    iVar2.L = -1;
                    return;
                case 3:
                    i iVar3 = hVar.f1314d;
                    iVar3.m = -1;
                    iVar3.f1336l = -1;
                    iVar3.F = -1;
                    iVar3.K = -1;
                    return;
                case 4:
                    i iVar4 = hVar.f1314d;
                    iVar4.f1337n = -1;
                    iVar4.f1338o = -1;
                    iVar4.G = -1;
                    iVar4.M = -1;
                    return;
                case 5:
                    hVar.f1314d.f1339p = -1;
                    return;
                case 6:
                    i iVar5 = hVar.f1314d;
                    iVar5.f1340q = -1;
                    iVar5.f1341r = -1;
                    iVar5.I = -1;
                    iVar5.O = -1;
                    return;
                case 7:
                    i iVar6 = hVar.f1314d;
                    iVar6.f1342s = -1;
                    iVar6.f1343t = -1;
                    iVar6.H = -1;
                    iVar6.N = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public final void e(ConstraintLayout constraintLayout) {
        m mVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = mVar.f1378c;
        map.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            c cVar = (c) childAt.getLayoutParams();
            int id = childAt.getId();
            if (mVar.f1377b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new h());
            }
            h hVar = (h) map.get(Integer.valueOf(id));
            HashMap map2 = new HashMap();
            Class<?> cls = childAt.getClass();
            HashMap map3 = mVar.f1376a;
            for (String str : map3.keySet()) {
                a aVar = (a) map3.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        map2.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                    } else {
                        map2.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                    }
                } catch (IllegalAccessException e7) {
                    e7.printStackTrace();
                } catch (NoSuchMethodException e8) {
                    e8.printStackTrace();
                } catch (InvocationTargetException e9) {
                    e9.printStackTrace();
                }
            }
            hVar.f = map2;
            k kVar = hVar.f1312b;
            i iVar = hVar.f1314d;
            l lVar = hVar.f1315e;
            hVar.b(id, cVar);
            kVar.f1358b = childAt.getVisibility();
            kVar.f1360d = childAt.getAlpha();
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
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                iVar.f1334j0 = barrier.f1229j.f10363j0;
                iVar.f1326e0 = barrier.getReferencedIds();
                iVar.f1320b0 = barrier.getType();
                iVar.f1322c0 = barrier.getMargin();
            }
            i3++;
            mVar = this;
        }
    }

    public final void f(int i3, int i6, int i7, int i8, int i9) {
        Integer numValueOf = Integer.valueOf(i3);
        HashMap map = this.f1378c;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i3), new h());
        }
        h hVar = (h) map.get(Integer.valueOf(i3));
        switch (i6) {
            case 1:
                if (i8 == 1) {
                    i iVar = hVar.f1314d;
                    iVar.f1330h = i7;
                    iVar.f1332i = -1;
                } else {
                    if (i8 != 2) {
                        throw new IllegalArgumentException("Left to " + m(i8) + " undefined");
                    }
                    i iVar2 = hVar.f1314d;
                    iVar2.f1332i = i7;
                    iVar2.f1330h = -1;
                }
                hVar.f1314d.D = i9;
                return;
            case 2:
                if (i8 == 1) {
                    i iVar3 = hVar.f1314d;
                    iVar3.f1333j = i7;
                    iVar3.f1335k = -1;
                } else {
                    if (i8 != 2) {
                        throw new IllegalArgumentException("right to " + m(i8) + " undefined");
                    }
                    i iVar4 = hVar.f1314d;
                    iVar4.f1335k = i7;
                    iVar4.f1333j = -1;
                }
                hVar.f1314d.E = i9;
                return;
            case 3:
                if (i8 == 3) {
                    i iVar5 = hVar.f1314d;
                    iVar5.f1336l = i7;
                    iVar5.m = -1;
                    iVar5.f1339p = -1;
                } else {
                    if (i8 != 4) {
                        throw new IllegalArgumentException("right to " + m(i8) + " undefined");
                    }
                    i iVar6 = hVar.f1314d;
                    iVar6.m = i7;
                    iVar6.f1336l = -1;
                    iVar6.f1339p = -1;
                }
                hVar.f1314d.F = i9;
                return;
            case 4:
                if (i8 == 4) {
                    i iVar7 = hVar.f1314d;
                    iVar7.f1338o = i7;
                    iVar7.f1337n = -1;
                    iVar7.f1339p = -1;
                } else {
                    if (i8 != 3) {
                        throw new IllegalArgumentException("right to " + m(i8) + " undefined");
                    }
                    i iVar8 = hVar.f1314d;
                    iVar8.f1337n = i7;
                    iVar8.f1338o = -1;
                    iVar8.f1339p = -1;
                }
                hVar.f1314d.G = i9;
                return;
            case 5:
                if (i8 != 5) {
                    throw new IllegalArgumentException("right to " + m(i8) + " undefined");
                }
                i iVar9 = hVar.f1314d;
                iVar9.f1339p = i7;
                iVar9.f1338o = -1;
                iVar9.f1337n = -1;
                iVar9.f1336l = -1;
                iVar9.m = -1;
                return;
            case 6:
                if (i8 == 6) {
                    i iVar10 = hVar.f1314d;
                    iVar10.f1341r = i7;
                    iVar10.f1340q = -1;
                } else {
                    if (i8 != 7) {
                        throw new IllegalArgumentException("right to " + m(i8) + " undefined");
                    }
                    i iVar11 = hVar.f1314d;
                    iVar11.f1340q = i7;
                    iVar11.f1341r = -1;
                }
                hVar.f1314d.I = i9;
                return;
            case 7:
                if (i8 == 7) {
                    i iVar12 = hVar.f1314d;
                    iVar12.f1343t = i7;
                    iVar12.f1342s = -1;
                } else {
                    if (i8 != 6) {
                        throw new IllegalArgumentException("right to " + m(i8) + " undefined");
                    }
                    i iVar13 = hVar.f1314d;
                    iVar13.f1342s = i7;
                    iVar13.f1343t = -1;
                }
                hVar.f1314d.H = i9;
                return;
            default:
                throw new IllegalArgumentException(m(i6) + " to " + m(i8) + " unknown");
        }
    }

    public final h i(int i3) {
        Integer numValueOf = Integer.valueOf(i3);
        HashMap map = this.f1378c;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i3), new h());
        }
        return (h) map.get(Integer.valueOf(i3));
    }

    public final void j(Context context, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    h hVarH = h(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        hVarH.f1314d.f1317a = true;
                    }
                    this.f1378c.put(Integer.valueOf(hVarH.f1311a), hVarH);
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            h hVarH = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (hVarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                hVarH.f1314d.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (hVarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                hVarH.f1313c.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (hVarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                hVarH.f1312b.a(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (hVarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                hVarH.f1315e.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -71750448:
                            if (name.equals("Guideline")) {
                                hVarH = h(context, Xml.asAttributeSet(xmlResourceParser));
                                i iVar = hVarH.f1314d;
                                iVar.f1317a = true;
                                iVar.f1319b = true;
                            }
                            break;
                        case 1331510167:
                            if (name.equals("Barrier")) {
                                hVarH = h(context, Xml.asAttributeSet(xmlResourceParser));
                                hVarH.f1314d.f1324d0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            } else {
                                if (hVarH == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                a.e(context, xmlResourceParser, hVarH.f);
                            }
                            break;
                        case 1803088381:
                            if (name.equals("Constraint")) {
                                hVarH = h(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                    }
                } else if (eventType != 3) {
                    continue;
                } else {
                    String name2 = xmlResourceParser.getName();
                    if ("ConstraintSet".equals(name2)) {
                        return;
                    }
                    if (name2.equalsIgnoreCase("Constraint")) {
                        this.f1378c.put(Integer.valueOf(hVarH.f1311a), hVarH);
                        hVarH = null;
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
}
