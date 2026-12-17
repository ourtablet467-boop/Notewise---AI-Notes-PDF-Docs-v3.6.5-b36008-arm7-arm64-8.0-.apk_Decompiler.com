package kg;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f26464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m1 f26465b;

    public x0(l1 timeProvider, m1 uuidGenerator) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f26464a = timeProvider;
        this.f26465b = uuidGenerator;
    }

    public final p0 a(p0 p0Var) {
        String str;
        this.f26465b.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        String string = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = k50.r.D(string, com.huawei.hms.network.ai.a0.f11194n, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new p0(lowerCase, (p0Var == null || (str = p0Var.f26418b) == null) ? lowerCase : str, p0Var != null ? p0Var.f26419c + 1 : 0, this.f26464a.a().f26399b);
    }
}
