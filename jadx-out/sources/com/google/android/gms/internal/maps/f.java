package com.google.android.gms.internal.maps;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.location.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3629c;

    public f(Object obj) {
        super(1);
        this.f3628b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f3629c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3629c) {
            throw new NoSuchElementException();
        }
        this.f3629c = true;
        return this.f3628b;
    }
}
