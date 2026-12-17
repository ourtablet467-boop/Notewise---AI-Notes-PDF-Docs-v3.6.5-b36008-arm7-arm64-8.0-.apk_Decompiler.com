package xe;

import com.google.protobuf.e1;
import java.util.Collections;
import java.util.List;
import tg.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45219a;

    public c(e1 e1Var) {
        this.f45219a = Collections.unmodifiableList(e1Var);
    }

    @Override // xe.p
    public final l2 a(l2 l2Var, dd.m mVar) {
        return d(l2Var);
    }

    @Override // xe.p
    public final l2 b(l2 l2Var) {
        return null;
    }

    @Override // xe.p
    public final l2 c(l2 l2Var, l2 l2Var2) {
        return d(l2Var);
    }

    public abstract l2 d(l2 l2Var);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f45219a.equals(((c) obj).f45219a);
    }

    public final int hashCode() {
        return this.f45219a.hashCode() + (getClass().hashCode() * 31);
    }
}
