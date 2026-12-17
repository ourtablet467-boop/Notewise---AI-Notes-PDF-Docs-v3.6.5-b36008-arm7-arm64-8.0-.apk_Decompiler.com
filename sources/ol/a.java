package ol;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private final Map<String, String> identities;
    private final f properties;
    private final pi.b rywData;
    private final List<h> subscriptions;

    public a(Map<String, String> identities, f properties, List<h> subscriptions, pi.b bVar) {
        Intrinsics.checkNotNullParameter(identities, "identities");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
        this.identities = identities;
        this.properties = properties;
        this.subscriptions = subscriptions;
        this.rywData = bVar;
    }

    public final Map<String, String> getIdentities() {
        return this.identities;
    }

    public final f getProperties() {
        return this.properties;
    }

    public final pi.b getRywData() {
        return this.rywData;
    }

    public final List<h> getSubscriptions() {
        return this.subscriptions;
    }

    public /* synthetic */ a(Map map, f fVar, List list, pi.b bVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, fVar, list, (i11 & 8) != 0 ? null : bVar);
    }
}
