package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ja {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object a(Class cls, Object obj) {
        if (obj instanceof d00.a) {
            return cls.cast(obj);
        }
        if (obj instanceof d00.b) {
            return a(cls, ((d00.b) obj).b());
        }
        throw new IllegalStateException("Given component holder " + obj.getClass() + " does not implement " + d00.a.class + " or " + d00.b.class);
    }
}
