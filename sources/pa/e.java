package pa;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient a f34684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient com.google.android.gms.internal.mlkit_vision_digital_ink.y2 f34685c;

    public final Map a() {
        com.google.android.gms.internal.mlkit_vision_digital_ink.y2 y2Var = this.f34685c;
        if (y2Var != null) {
            return y2Var;
        }
        f fVar = (f) this;
        com.google.android.gms.internal.mlkit_vision_digital_ink.y2 y2Var2 = new com.google.android.gms.internal.mlkit_vision_digital_ink.y2(fVar, fVar.f34695d, 2);
        this.f34685c = y2Var2;
        return y2Var2;
    }

    public final Set b() {
        a aVar = this.f34684b;
        if (aVar != null) {
            return aVar;
        }
        f fVar = (f) this;
        a aVar2 = new a(fVar, fVar.f34695d);
        this.f34684b = aVar2;
        return aVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return a().equals(((e) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((com.google.android.gms.internal.mlkit_vision_digital_ink.y2) a()).f8297c.hashCode();
    }

    public final String toString() {
        return ((com.google.android.gms.internal.mlkit_vision_digital_ink.y2) a()).f8297c.toString();
    }
}
