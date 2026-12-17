package u4;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f40867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f40869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f40870d;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public i(p0 type, boolean z5, Object obj, boolean z11) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!type.f40927a && z5) {
            throw new IllegalArgumentException(type.b().concat(" does not allow nullable values").toString());
        }
        if (!z5 && z11 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + type.b() + " has null value but is not nullable.").toString());
        }
        this.f40867a = type;
        this.f40868b = z5;
        this.f40870d = obj;
        this.f40869c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            Object obj2 = iVar.f40870d;
            if (this.f40868b == iVar.f40868b && this.f40869c == iVar.f40869c && Intrinsics.areEqual(this.f40867a, iVar.f40867a)) {
                Object obj3 = this.f40870d;
                if (obj3 != null) {
                    return Intrinsics.areEqual(obj3, obj2);
                }
                if (obj2 == null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f40867a.hashCode() * 31) + (this.f40868b ? 1 : 0)) * 31) + (this.f40869c ? 1 : 0)) * 31;
        Object obj = this.f40870d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Reflection.getOrCreateKotlinClass(i.class).getSimpleName());
        sb2.append(" Type: " + this.f40867a);
        sb2.append(" Nullable: " + this.f40868b);
        if (this.f40869c) {
            sb2.append(" DefaultValue: " + this.f40870d);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
