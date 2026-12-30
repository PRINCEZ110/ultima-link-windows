package y4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f10992d;

    public s(ArrayList arrayList, Matrix matrix) {
        this.f10991c = arrayList;
        this.f10992d = matrix;
    }

    @Override // y4.y
    public final void a(Matrix matrix, x4.a aVar, int i3, Canvas canvas) {
        ArrayList arrayList = this.f10991c;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((y) obj).a(this.f10992d, aVar, i3, canvas);
        }
    }
}
