package uc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v4 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f41343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f41344c;

    public v4(Object obj, Object obj2) {
        obj.getClass();
        this.f41343b = obj;
        this.f41344c = obj2 == null ? this : obj2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        String string;
        synchronized (this.f41344c) {
            string = this.f41343b.toString();
        }
        return string;
    }
}
