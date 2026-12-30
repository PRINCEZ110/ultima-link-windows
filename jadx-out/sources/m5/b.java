package m5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f9057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9060d;

    public b(MapBuilder mapBuilder, int i3) {
        this.f9060d = i3;
        s5.d.e(mapBuilder, "map");
        this.f9057a = mapBuilder;
        this.f9059c = -1;
        a();
    }

    public final void a() {
        while (true) {
            int i3 = this.f9058b;
            MapBuilder mapBuilder = this.f9057a;
            if (i3 >= mapBuilder.length) {
                return;
            }
            int[] iArr = mapBuilder.presenceArray;
            int i6 = this.f9058b;
            if (iArr[i6] >= 0) {
                return;
            } else {
                this.f9058b = i6 + 1;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9058b < this.f9057a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f9060d) {
            case 0:
                int i3 = this.f9058b;
                MapBuilder mapBuilder = this.f9057a;
                if (i3 >= mapBuilder.length) {
                    throw new NoSuchElementException();
                }
                int i6 = this.f9058b;
                this.f9058b = i6 + 1;
                this.f9059c = i6;
                c cVar = new c(mapBuilder, i6);
                a();
                return cVar;
            case 1:
                int i7 = this.f9058b;
                MapBuilder mapBuilder2 = this.f9057a;
                if (i7 >= mapBuilder2.length) {
                    throw new NoSuchElementException();
                }
                int i8 = this.f9058b;
                this.f9058b = i8 + 1;
                this.f9059c = i8;
                Object obj = mapBuilder2.keysArray[this.f9059c];
                a();
                return obj;
            default:
                int i9 = this.f9058b;
                MapBuilder mapBuilder3 = this.f9057a;
                if (i9 >= mapBuilder3.length) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f9058b;
                this.f9058b = i10 + 1;
                this.f9059c = i10;
                Object[] objArr = mapBuilder3.valuesArray;
                s5.d.b(objArr);
                Object obj2 = objArr[this.f9059c];
                a();
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f9059c == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        MapBuilder mapBuilder = this.f9057a;
        mapBuilder.h();
        mapBuilder.r(this.f9059c);
        this.f9059c = -1;
    }
}
