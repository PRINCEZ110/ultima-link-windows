package a0;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatActivity f4b;

    public a0(AppCompatActivity appCompatActivity) {
        this.f4b = appCompatActivity;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f3a.iterator();
    }
}
