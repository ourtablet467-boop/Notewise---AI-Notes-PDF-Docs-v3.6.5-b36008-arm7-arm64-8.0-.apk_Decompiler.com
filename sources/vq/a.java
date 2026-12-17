package vq;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a {
    Unrecognized(""),
    /* JADX INFO: Fake field, exist only in values array */
    Arrow("arrow"),
    /* JADX INFO: Fake field, exist only in values array */
    Rectangle("rectangle"),
    /* JADX INFO: Fake field, exist only in values array */
    Parallelogram("parallelogram"),
    /* JADX INFO: Fake field, exist only in values array */
    Star("star"),
    /* JADX INFO: Fake field, exist only in values array */
    Triangle("triangle"),
    /* JADX INFO: Fake field, exist only in values array */
    Oval("oval"),
    /* JADX INFO: Fake field, exist only in values array */
    Diamond("diamond"),
    /* JADX INFO: Fake field, exist only in values array */
    Pentagon("pentagon"),
    /* JADX INFO: Fake field, exist only in values array */
    Hexagon("hexagon"),
    /* JADX INFO: Fake field, exist only in values array */
    Curve("curve");


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f43534d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43536b;

    static {
        for (a aVar : values()) {
            f43534d.put(aVar.f43536b, aVar);
        }
    }

    a(String str) {
        this.f43536b = str;
    }
}
