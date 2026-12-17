package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends s0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f17804l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String name, a0 generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generatedSerializer, "generatedSerializer");
        this.f17804l = true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, o40.e] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, o40.e] */
    @Override // e60.s0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            c60.f fVar = (c60.f) obj;
            if (Intrinsics.areEqual(this.f17884a, fVar.a())) {
                b0 b0Var = (b0) obj;
                if (b0Var.f17804l && Arrays.equals((c60.f[]) this.f17893j.getValue(), (c60.f[]) b0Var.f17893j.getValue())) {
                    int iF = fVar.f();
                    int i11 = this.f17886c;
                    if (i11 == iF) {
                        for (int i12 = 0; i12 < i11; i12++) {
                            if (Intrinsics.areEqual(i(i12).a(), fVar.i(i12).a()) && Intrinsics.areEqual(i(i12).e(), fVar.i(i12).e())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // e60.s0
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // e60.s0, c60.f
    public final boolean isInline() {
        return this.f17804l;
    }
}
