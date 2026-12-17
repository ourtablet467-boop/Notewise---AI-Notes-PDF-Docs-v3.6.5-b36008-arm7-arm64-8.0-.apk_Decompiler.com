package re;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends m {
    @Override // re.m
    public final HashMap b() {
        a2.b.o(n2.q.f29705a, "Provided serverTimestampBehavior value must not be null.");
        HashMap mapB = super.b();
        la.y.b(mapB != null, "Data in a QueryDocumentSnapshot should be non-null", new Object[0]);
        return mapB;
    }

    @Override // re.m
    public final Object d(Class cls) {
        Object objE = e(cls);
        la.y.b(objE != null, "Object in a QueryDocumentSnapshot should be non-null", new Object[0]);
        return objE;
    }

    @Override // re.m
    public final Object e(Class cls) {
        a2.b.o(n2.q.f29705a, "Provided serverTimestampBehavior value must not be null.");
        Object objE = super.e(cls);
        la.y.b(objE != null, "Object in a QueryDocumentSnapshot should be non-null", new Object[0]);
        return objE;
    }
}
