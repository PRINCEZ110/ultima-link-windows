package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes.dex */
public enum PolystarShape$Type {
    STAR(1),
    /* JADX INFO: Fake field, exist only in values array */
    POLYGON(2);

    private final int value;

    PolystarShape$Type(int i3) {
        this.value = i3;
    }

    public static PolystarShape$Type a(int i3) {
        for (PolystarShape$Type polystarShape$Type : values()) {
            if (polystarShape$Type.value == i3) {
                return polystarShape$Type;
            }
        }
        return null;
    }
}
