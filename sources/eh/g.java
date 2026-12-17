package eh;

import com.google.android.gms.internal.mlkit_vision_digital_ink.z4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18119a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public g(z4 z4Var) {
        if (z4Var == null) {
            throw new NullPointerException("Null points");
        }
        this.f18119a = z4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof g) && this.f18119a.equals(((g) obj).f18119a);
    }

    public final int hashCode() {
        return this.f18119a.hashCode() ^ (-721379959);
    }

    public final String toString() {
        return df.f.l("Stroke{properties=null, points=", this.f18119a.toString(), "}");
    }
}
