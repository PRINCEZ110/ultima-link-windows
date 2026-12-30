package com.github.gzuliyujiang.wheelpicker.widget;

import a3.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.jieli.bluetooth.constant.AttrAndFunCode;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import r2.b;
import r2.e;
import s2.a;

/* JADX INFO: loaded from: classes.dex */
public class LinkageWheelLayout extends BaseWheelLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WheelView f3298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WheelView f3299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WheelView f3300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f3301e;
    public TextView f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f3302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProgressBar f3303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f3306k;

    public LinkageWheelLayout(Context context) {
        super(context);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout, v2.a
    public final void a(WheelView wheelView, int i3) {
        int id = wheelView.getId();
        if (id == R.id.wheel_picker_linkage_first_wheel) {
            this.f3299c.setEnabled(i3 == 0);
            this.f3300d.setEnabled(i3 == 0);
        } else if (id == R.id.wheel_picker_linkage_second_wheel) {
            this.f3298b.setEnabled(i3 == 0);
            this.f3300d.setEnabled(i3 == 0);
        } else if (id == R.id.wheel_picker_linkage_third_wheel) {
            this.f3298b.setEnabled(i3 == 0);
            this.f3299c.setEnabled(i3 == 0);
        }
    }

    @Override // v2.a
    public final void d(WheelView wheelView, int i3) {
        int i6 = i3;
        int id = wheelView.getId();
        if (id != R.id.wheel_picker_linkage_first_wheel) {
            if (id == R.id.wheel_picker_linkage_second_wheel) {
                this.f3305j = i6;
                this.f3306k.getClass();
                return;
            }
            return;
        }
        this.f3304i = i6;
        byte b3 = 0;
        this.f3305j = 0;
        WheelView wheelView2 = this.f3299c;
        ((a) this.f3306k).getClass();
        ArrayList arrayList = new ArrayList();
        if (i6 == -1) {
            i6 = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        Collections.addAll(arrayList2, a.f10128a);
        String str = (String) arrayList2.get(i6);
        str.getClass();
        switch (str.hashCode()) {
            case 20113:
                if (!str.equals("云")) {
                    b3 = -1;
                }
                break;
            case 20140:
                b3 = str.equals("京") ? (byte) 1 : (byte) -1;
                break;
            case 20864:
                b3 = str.equals("冀") ? (byte) 2 : (byte) -1;
                break;
            case 21513:
                b3 = str.equals("吉") ? (byte) 3 : (byte) -1;
                break;
            case 23425:
                b3 = str.equals("宁") ? (byte) 4 : (byte) -1;
                break;
            case 24029:
                b3 = str.equals("川") ? (byte) 5 : (byte) -1;
                break;
            case 26032:
                b3 = str.equals("新") ? (byte) 6 : (byte) -1;
                break;
            case 26187:
                b3 = str.equals("晋") ? (byte) 7 : (byte) -1;
                break;
            case 26690:
                b3 = str.equals("桂") ? (byte) 8 : (byte) -1;
                break;
            case 27818:
                b3 = str.equals("沪") ? (byte) 9 : (byte) -1;
                break;
            case 27941:
                b3 = str.equals("津") ? (byte) 10 : (byte) -1;
                break;
            case 27993:
                b3 = str.equals("浙") ? (byte) 11 : (byte) -1;
                break;
            case 28189:
                b3 = str.equals("渝") ? (byte) 12 : (byte) -1;
                break;
            case 28248:
                b3 = str.equals("湘") ? (byte) 13 : (byte) -1;
                break;
            case 29756:
                b3 = str.equals("琼") ? (byte) 14 : (byte) -1;
                break;
            case 29976:
                b3 = str.equals("甘") ? (byte) 15 : (byte) -1;
                break;
            case 30358:
                b3 = str.equals("皖") ? (byte) 16 : (byte) -1;
                break;
            case 31908:
                b3 = str.equals("粤") ? (byte) 17 : (byte) -1;
                break;
            case 33487:
                b3 = str.equals("苏") ? (byte) 18 : (byte) -1;
                break;
            case 33945:
                b3 = str.equals("蒙") ? (byte) 19 : (byte) -1;
                break;
            case 34255:
                b3 = str.equals("藏") ? (byte) 20 : (byte) -1;
                break;
            case 35947:
                b3 = str.equals("豫") ? (byte) 21 : (byte) -1;
                break;
            case 36149:
                b3 = str.equals("贵") ? (byte) 22 : (byte) -1;
                break;
            case 36195:
                b3 = str.equals("赣") ? (byte) 23 : (byte) -1;
                break;
            case 36797:
                b3 = str.equals("辽") ? (byte) 24 : (byte) -1;
                break;
            case 37122:
                b3 = str.equals("鄂") ? (byte) 25 : (byte) -1;
                break;
            case 38397:
                b3 = str.equals("闽") ? AttrAndFunCode.SYS_INFO_ATTR_AI : (byte) -1;
                break;
            case 38485:
                b3 = str.equals("陕") ? AttrAndFunCode.SYS_INFO_ATTR_DOUBLE_CONNECT : (byte) -1;
                break;
            case 38738:
                b3 = str.equals("青") ? (byte) 28 : (byte) -1;
                break;
            case 40065:
                b3 = str.equals("鲁") ? (byte) 29 : (byte) -1;
                break;
            case 40657:
                b3 = str.equals("黑") ? (byte) 30 : (byte) -1;
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                arrayList.add("A-V");
                for (char cB = 'A'; cB <= 'S'; cB = (char) n.b(cB, arrayList, cB, 1)) {
                }
                arrayList.remove("B");
                arrayList.remove("I");
                arrayList.remove("O");
                break;
            case 1:
                for (char cB2 = 'A'; cB2 <= 'M'; cB2 = (char) n.b(cB2, arrayList, cB2, 1)) {
                }
                arrayList.remove("I");
                arrayList.add("Y");
                break;
            case 2:
                for (char cB3 = 'A'; cB3 <= 'H'; cB3 = (char) n.b(cB3, arrayList, cB3, 1)) {
                }
                arrayList.add("J");
                arrayList.add("R");
                arrayList.add(ExifInterface.LATITUDE_SOUTH);
                arrayList.add(ExifInterface.GPS_DIRECTION_TRUE);
                break;
            case 3:
            case 26:
                for (char cB4 = 'A'; cB4 <= 'K'; cB4 = (char) n.b(cB4, arrayList, cB4, 1)) {
                }
                arrayList.remove("I");
                break;
            case 4:
            case 14:
                for (char cB5 = 'A'; cB5 <= 'E'; cB5 = (char) n.b(cB5, arrayList, cB5, 1)) {
                }
                break;
            case 5:
                for (char cB6 = 'A'; cB6 <= 'Z'; cB6 = (char) n.b(cB6, arrayList, cB6, 1)) {
                }
                arrayList.remove("G");
                arrayList.remove("I");
                arrayList.remove("O");
                break;
            case 6:
            case 30:
                for (char cB7 = 'A'; cB7 <= 'R'; cB7 = (char) n.b(cB7, arrayList, cB7, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                break;
            case 7:
                for (char cB8 = 'A'; cB8 <= 'M'; cB8 = (char) n.b(cB8, arrayList, cB8, 1)) {
                }
                arrayList.remove("G");
                arrayList.remove("I");
                break;
            case 8:
                for (char cB9 = 'A'; cB9 <= 'P'; cB9 = (char) n.b(cB9, arrayList, cB9, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                arrayList.add("R");
                break;
            case 9:
                for (char cB10 = 'A'; cB10 <= 'D'; cB10 = (char) n.b(cB10, arrayList, cB10, 1)) {
                }
                arrayList.add("R");
                break;
            case 10:
            case 28:
                for (char cB11 = 'A'; cB11 <= 'H'; cB11 = (char) n.b(cB11, arrayList, cB11, 1)) {
                }
                break;
            case 11:
                for (char cB12 = 'A'; cB12 <= 'L'; cB12 = (char) n.b(cB12, arrayList, cB12, 1)) {
                }
                arrayList.remove("I");
                break;
            case 12:
                for (char cB13 = 'A'; cB13 <= 'D'; cB13 = (char) n.b(cB13, arrayList, cB13, 1)) {
                }
                arrayList.remove("D");
                arrayList.remove(ExifInterface.LONGITUDE_EAST);
                break;
            case 13:
                for (char cB14 = 'A'; cB14 <= 'N'; cB14 = (char) n.b(cB14, arrayList, cB14, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                arrayList.add("U");
                break;
            case 15:
            case 24:
                for (char cB15 = 'A'; cB15 <= 'P'; cB15 = (char) n.b(cB15, arrayList, cB15, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                break;
            case 16:
            case 25:
                for (char cB16 = 'A'; cB16 <= 'S'; cB16 = (char) n.b(cB16, arrayList, cB16, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                break;
            case 17:
                for (char cB17 = 'A'; cB17 <= 'Z'; cB17 = (char) n.b(cB17, arrayList, cB17, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                break;
            case 18:
                for (char cB18 = 'A'; cB18 <= 'N'; cB18 = (char) n.b(cB18, arrayList, cB18, 1)) {
                }
                arrayList.remove("I");
                break;
            case 19:
            case 23:
                for (char cB19 = 'A'; cB19 <= 'M'; cB19 = (char) n.b(cB19, arrayList, cB19, 1)) {
                }
                arrayList.remove("I");
                break;
            case 20:
            case 22:
                for (char cB20 = 'A'; cB20 <= 'J'; cB20 = (char) n.b(cB20, arrayList, cB20, 1)) {
                }
                arrayList.remove("I");
                break;
            case 21:
                for (char cB21 = 'A'; cB21 <= 'U'; cB21 = (char) n.b(cB21, arrayList, cB21, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                break;
            case 27:
                for (char cB22 = 'A'; cB22 <= 'K'; cB22 = (char) n.b(cB22, arrayList, cB22, 1)) {
                }
                arrayList.remove("I");
                arrayList.add(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
                break;
            case 29:
                for (char cB23 = 'A'; cB23 <= 'V'; cB23 = (char) n.b(cB23, arrayList, cB23, 1)) {
                }
                arrayList.remove("I");
                arrayList.remove("O");
                arrayList.add("Y");
                break;
        }
        wheelView2.setData(arrayList);
        this.f3299c.setDefaultPosition(this.f3305j);
        this.f3306k.getClass();
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public void g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q2.a.f9913d);
        setFirstVisible(typedArrayObtainStyledAttributes.getBoolean(1, true));
        setThirdVisible(typedArrayObtainStyledAttributes.getBoolean(4, true));
        String string = typedArrayObtainStyledAttributes.getString(0);
        String string2 = typedArrayObtainStyledAttributes.getString(2);
        String string3 = typedArrayObtainStyledAttributes.getString(3);
        typedArrayObtainStyledAttributes.recycle();
        this.f3301e.setText(string);
        this.f.setText(string2);
        this.f3302g.setText(string3);
    }

    public final TextView getFirstLabelView() {
        return this.f3301e;
    }

    public final WheelView getFirstWheelView() {
        return this.f3298b;
    }

    public final ProgressBar getLoadingView() {
        return this.f3303h;
    }

    public final TextView getSecondLabelView() {
        return this.f;
    }

    public final WheelView getSecondWheelView() {
        return this.f3299c;
    }

    public final TextView getThirdLabelView() {
        return this.f3302g;
    }

    public final WheelView getThirdWheelView() {
        return this.f3300d;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public void h(Context context) {
        this.f3298b = (WheelView) findViewById(R.id.wheel_picker_linkage_first_wheel);
        this.f3299c = (WheelView) findViewById(R.id.wheel_picker_linkage_second_wheel);
        this.f3300d = (WheelView) findViewById(R.id.wheel_picker_linkage_third_wheel);
        this.f3301e = (TextView) findViewById(R.id.wheel_picker_linkage_first_label);
        this.f = (TextView) findViewById(R.id.wheel_picker_linkage_second_label);
        this.f3302g = (TextView) findViewById(R.id.wheel_picker_linkage_third_label);
        this.f3303h = (ProgressBar) findViewById(R.id.wheel_picker_linkage_loading);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final int i() {
        return R.layout.wheel_picker_linkage;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final List j() {
        return Arrays.asList(this.f3298b, this.f3299c, this.f3300d);
    }

    public void setData(b bVar) {
        bVar.getClass();
        setFirstVisible(true);
        byte b3 = 0;
        setThirdVisible(false);
        this.f3306k = bVar;
        WheelView wheelView = this.f3298b;
        ArrayList arrayList = new ArrayList();
        String[] strArr = a.f10128a;
        Collections.addAll(arrayList, strArr);
        wheelView.setData(arrayList);
        this.f3298b.setDefaultPosition(this.f3304i);
        WheelView wheelView2 = this.f3299c;
        b bVar2 = this.f3306k;
        int i3 = this.f3304i;
        ((a) bVar2).getClass();
        ArrayList arrayList2 = new ArrayList();
        if (i3 == -1) {
            i3 = 0;
        }
        ArrayList arrayList3 = new ArrayList();
        Collections.addAll(arrayList3, strArr);
        String str = (String) arrayList3.get(i3);
        str.getClass();
        switch (str.hashCode()) {
            case 20113:
                if (!str.equals("云")) {
                    b3 = -1;
                }
                break;
            case 20140:
                b3 = str.equals("京") ? (byte) 1 : (byte) -1;
                break;
            case 20864:
                b3 = str.equals("冀") ? (byte) 2 : (byte) -1;
                break;
            case 21513:
                b3 = str.equals("吉") ? (byte) 3 : (byte) -1;
                break;
            case 23425:
                b3 = str.equals("宁") ? (byte) 4 : (byte) -1;
                break;
            case 24029:
                b3 = str.equals("川") ? (byte) 5 : (byte) -1;
                break;
            case 26032:
                b3 = str.equals("新") ? (byte) 6 : (byte) -1;
                break;
            case 26187:
                b3 = str.equals("晋") ? (byte) 7 : (byte) -1;
                break;
            case 26690:
                b3 = str.equals("桂") ? (byte) 8 : (byte) -1;
                break;
            case 27818:
                b3 = str.equals("沪") ? (byte) 9 : (byte) -1;
                break;
            case 27941:
                b3 = str.equals("津") ? (byte) 10 : (byte) -1;
                break;
            case 27993:
                b3 = str.equals("浙") ? (byte) 11 : (byte) -1;
                break;
            case 28189:
                b3 = str.equals("渝") ? (byte) 12 : (byte) -1;
                break;
            case 28248:
                b3 = str.equals("湘") ? (byte) 13 : (byte) -1;
                break;
            case 29756:
                b3 = str.equals("琼") ? (byte) 14 : (byte) -1;
                break;
            case 29976:
                b3 = str.equals("甘") ? (byte) 15 : (byte) -1;
                break;
            case 30358:
                b3 = str.equals("皖") ? (byte) 16 : (byte) -1;
                break;
            case 31908:
                b3 = str.equals("粤") ? (byte) 17 : (byte) -1;
                break;
            case 33487:
                b3 = str.equals("苏") ? (byte) 18 : (byte) -1;
                break;
            case 33945:
                b3 = str.equals("蒙") ? (byte) 19 : (byte) -1;
                break;
            case 34255:
                b3 = str.equals("藏") ? (byte) 20 : (byte) -1;
                break;
            case 35947:
                b3 = str.equals("豫") ? (byte) 21 : (byte) -1;
                break;
            case 36149:
                b3 = str.equals("贵") ? (byte) 22 : (byte) -1;
                break;
            case 36195:
                b3 = str.equals("赣") ? (byte) 23 : (byte) -1;
                break;
            case 36797:
                b3 = str.equals("辽") ? (byte) 24 : (byte) -1;
                break;
            case 37122:
                b3 = str.equals("鄂") ? (byte) 25 : (byte) -1;
                break;
            case 38397:
                b3 = str.equals("闽") ? AttrAndFunCode.SYS_INFO_ATTR_AI : (byte) -1;
                break;
            case 38485:
                b3 = str.equals("陕") ? AttrAndFunCode.SYS_INFO_ATTR_DOUBLE_CONNECT : (byte) -1;
                break;
            case 38738:
                b3 = str.equals("青") ? (byte) 28 : (byte) -1;
                break;
            case 40065:
                b3 = str.equals("鲁") ? (byte) 29 : (byte) -1;
                break;
            case 40657:
                b3 = str.equals("黑") ? (byte) 30 : (byte) -1;
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                arrayList2.add("A-V");
                for (char cB = 'A'; cB <= 'S'; cB = (char) n.b(cB, arrayList2, cB, 1)) {
                }
                arrayList2.remove("B");
                arrayList2.remove("I");
                arrayList2.remove("O");
                break;
            case 1:
                for (char cB2 = 'A'; cB2 <= 'M'; cB2 = (char) n.b(cB2, arrayList2, cB2, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.add("Y");
                break;
            case 2:
                for (char cB3 = 'A'; cB3 <= 'H'; cB3 = (char) n.b(cB3, arrayList2, cB3, 1)) {
                }
                arrayList2.add("J");
                arrayList2.add("R");
                arrayList2.add(ExifInterface.LATITUDE_SOUTH);
                arrayList2.add(ExifInterface.GPS_DIRECTION_TRUE);
                break;
            case 3:
            case 26:
                for (char cB4 = 'A'; cB4 <= 'K'; cB4 = (char) n.b(cB4, arrayList2, cB4, 1)) {
                }
                arrayList2.remove("I");
                break;
            case 4:
            case 14:
                for (char cB5 = 'A'; cB5 <= 'E'; cB5 = (char) n.b(cB5, arrayList2, cB5, 1)) {
                }
                break;
            case 5:
                for (char cB6 = 'A'; cB6 <= 'Z'; cB6 = (char) n.b(cB6, arrayList2, cB6, 1)) {
                }
                arrayList2.remove("G");
                arrayList2.remove("I");
                arrayList2.remove("O");
                break;
            case 6:
            case 30:
                for (char cB7 = 'A'; cB7 <= 'R'; cB7 = (char) n.b(cB7, arrayList2, cB7, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                break;
            case 7:
                for (char cB8 = 'A'; cB8 <= 'M'; cB8 = (char) n.b(cB8, arrayList2, cB8, 1)) {
                }
                arrayList2.remove("G");
                arrayList2.remove("I");
                break;
            case 8:
                for (char cB9 = 'A'; cB9 <= 'P'; cB9 = (char) n.b(cB9, arrayList2, cB9, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                arrayList2.add("R");
                break;
            case 9:
                for (char cB10 = 'A'; cB10 <= 'D'; cB10 = (char) n.b(cB10, arrayList2, cB10, 1)) {
                }
                arrayList2.add("R");
                break;
            case 10:
            case 28:
                for (char cB11 = 'A'; cB11 <= 'H'; cB11 = (char) n.b(cB11, arrayList2, cB11, 1)) {
                }
                break;
            case 11:
                for (char cB12 = 'A'; cB12 <= 'L'; cB12 = (char) n.b(cB12, arrayList2, cB12, 1)) {
                }
                arrayList2.remove("I");
                break;
            case 12:
                for (char cB13 = 'A'; cB13 <= 'D'; cB13 = (char) n.b(cB13, arrayList2, cB13, 1)) {
                }
                arrayList2.remove("D");
                arrayList2.remove(ExifInterface.LONGITUDE_EAST);
                break;
            case 13:
                for (char cB14 = 'A'; cB14 <= 'N'; cB14 = (char) n.b(cB14, arrayList2, cB14, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                arrayList2.add("U");
                break;
            case 15:
            case 24:
                for (char cB15 = 'A'; cB15 <= 'P'; cB15 = (char) n.b(cB15, arrayList2, cB15, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                break;
            case 16:
            case 25:
                for (char cB16 = 'A'; cB16 <= 'S'; cB16 = (char) n.b(cB16, arrayList2, cB16, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                break;
            case 17:
                for (char cB17 = 'A'; cB17 <= 'Z'; cB17 = (char) n.b(cB17, arrayList2, cB17, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                break;
            case 18:
                for (char cB18 = 'A'; cB18 <= 'N'; cB18 = (char) n.b(cB18, arrayList2, cB18, 1)) {
                }
                arrayList2.remove("I");
                break;
            case 19:
            case 23:
                for (char cB19 = 'A'; cB19 <= 'M'; cB19 = (char) n.b(cB19, arrayList2, cB19, 1)) {
                }
                arrayList2.remove("I");
                break;
            case 20:
            case 22:
                for (char cB20 = 'A'; cB20 <= 'J'; cB20 = (char) n.b(cB20, arrayList2, cB20, 1)) {
                }
                arrayList2.remove("I");
                break;
            case 21:
                for (char cB21 = 'A'; cB21 <= 'U'; cB21 = (char) n.b(cB21, arrayList2, cB21, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                break;
            case 27:
                for (char cB22 = 'A'; cB22 <= 'K'; cB22 = (char) n.b(cB22, arrayList2, cB22, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.add(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
                break;
            case 29:
                for (char cB23 = 'A'; cB23 <= 'V'; cB23 = (char) n.b(cB23, arrayList2, cB23, 1)) {
                }
                arrayList2.remove("I");
                arrayList2.remove("O");
                arrayList2.add("Y");
                break;
        }
        wheelView2.setData(arrayList2);
        this.f3299c.setDefaultPosition(this.f3305j);
        this.f3306k.getClass();
    }

    public void setFirstVisible(boolean z4) {
        if (z4) {
            this.f3298b.setVisibility(0);
            this.f3301e.setVisibility(0);
        } else {
            this.f3298b.setVisibility(8);
            this.f3301e.setVisibility(8);
        }
    }

    public void setThirdVisible(boolean z4) {
        if (z4) {
            this.f3300d.setVisibility(0);
            this.f3302g.setVisibility(0);
        } else {
            this.f3300d.setVisibility(8);
            this.f3302g.setVisibility(8);
        }
    }

    public LinkageWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LinkageWheelLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    public void setOnLinkageSelectedListener(e eVar) {
    }
}
