package pa;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends oa.lg implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f34803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.mlkit_vision_digital_ink.c3 f34804d;

    public l(Object obj, com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var) {
        super(1, false);
        this.f34803c = obj;
        this.f34804d = c3Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f34803c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f34804d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
