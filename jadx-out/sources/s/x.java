package s;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.bluetrum.fota.OtaConstants;
import com.jieli.bluetooth.constant.GattError;

/* JADX INFO: loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f10070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10072c;

    public x(Context context, y yVar, XmlResourceParser xmlResourceParser) {
        this.f10071b = -1;
        this.f10072c = 17;
        this.f10070a = yVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.q.f1402n);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 1) {
                this.f10071b = typedArrayObtainStyledAttributes.getResourceId(index, this.f10071b);
            } else if (index == 0) {
                this.f10072c = typedArrayObtainStyledAttributes.getInt(index, this.f10072c);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(MotionLayout motionLayout, int i3, y yVar) {
        int i6 = this.f10071b;
        View viewFindViewById = motionLayout;
        if (i6 != -1) {
            viewFindViewById = motionLayout.findViewById(i6);
        }
        if (viewFindViewById == null) {
            Log.e("MotionScene", "OnClick could not find id " + i6);
            return;
        }
        int i7 = yVar.f10076d;
        int i8 = yVar.f10075c;
        if (i7 == -1) {
            viewFindViewById.setOnClickListener(this);
            return;
        }
        int i9 = this.f10072c;
        int i10 = i9 & 1;
        boolean z4 = false;
        boolean z6 = (i10 != 0 && i3 == i7) | (i10 != 0 && i3 == i7) | ((i9 & GattError.GATT_CONN_CANCEL) != 0 && i3 == i7) | ((i9 & 16) != 0 && i3 == i8);
        if ((i9 & OtaConstants.DEFAULT_BLOCK_SIZE) != 0 && i3 == i8) {
            z4 = true;
        }
        if (z6 || z4) {
            viewFindViewById.setOnClickListener(this);
        }
    }

    public final void b(MotionLayout motionLayout) {
        int i3 = this.f10071b;
        if (i3 == -1) {
            return;
        }
        View viewFindViewById = motionLayout.findViewById(i3);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
            return;
        }
        Log.e("MotionScene", " (*)  could not find id " + i3);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y yVar = this.f10070a;
        androidx.constraintlayout.motion.widget.b bVar = yVar.f10081j;
        MotionLayout motionLayout = bVar.f1107a;
        if (motionLayout.f1079i) {
            if (yVar.f10076d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.y(yVar.f10075c);
                    return;
                }
                y yVar2 = new y(bVar, yVar);
                yVar2.f10076d = currentState;
                yVar2.f10075c = yVar.f10075c;
                motionLayout.setTransition(yVar2);
                motionLayout.l(1.0f);
                return;
            }
            y yVar3 = bVar.f1109c;
            int i3 = this.f10072c;
            int i6 = i3 & 1;
            boolean z4 = false;
            boolean z6 = true;
            boolean z7 = (i6 == 0 && (i3 & GattError.GATT_CONN_CANCEL) == 0) ? false : true;
            int i7 = i3 & 16;
            if (i7 == 0 && (i3 & OtaConstants.DEFAULT_BLOCK_SIZE) == 0) {
                z6 = false;
            }
            if (z7 && z6) {
                if (yVar3 != yVar) {
                    motionLayout.setTransition(yVar);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z6 = false;
                    z4 = z7;
                }
            } else {
                z4 = z7;
            }
            if (yVar != yVar3) {
                int i8 = yVar.f10075c;
                int i9 = yVar.f10076d;
                if (i9 != -1) {
                    int i10 = motionLayout.f1072e;
                    if (i10 != i9 && i10 != i8) {
                        return;
                    }
                } else if (motionLayout.f1072e == i8) {
                    return;
                }
            }
            if (z4 && i6 != 0) {
                motionLayout.setTransition(yVar);
                motionLayout.l(1.0f);
                return;
            }
            if (z6 && i7 != 0) {
                motionLayout.setTransition(yVar);
                motionLayout.l(0.0f);
            } else if (z4 && (i3 & GattError.GATT_CONN_CANCEL) != 0) {
                motionLayout.setTransition(yVar);
                motionLayout.setProgress(1.0f);
            } else {
                if (!z6 || (i3 & OtaConstants.DEFAULT_BLOCK_SIZE) == 0) {
                    return;
                }
                motionLayout.setTransition(yVar);
                motionLayout.setProgress(0.0f);
            }
        }
    }
}
