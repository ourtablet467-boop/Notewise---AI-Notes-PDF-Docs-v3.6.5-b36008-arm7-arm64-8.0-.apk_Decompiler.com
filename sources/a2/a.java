package a2;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Lambda implements d50.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f34c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f35d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36b;

    static {
        int i11 = 1;
        f34c = new a(i11, 0);
        f35d = new a(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i11, int i12) {
        super(i11);
        this.f36b = i12;
    }

    @Override // d50.a
    public final Object invoke(Object obj) {
        switch (this.f36b) {
            case 0:
                c entry = (c) obj;
                Intrinsics.checkNotNullParameter(entry, "entry");
                return Boolean.valueOf(entry.f39c);
            default:
                c entry2 = (c) obj;
                Intrinsics.checkNotNullParameter(entry2, "entry");
                e eVar = entry2.f38b;
                return Boolean.valueOf(eVar == null || eVar.f48b.s() != LongCompanionObject.MAX_VALUE);
        }
    }
}
