package g1;

import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f19677d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f19678e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f19679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d50.a f19680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f19681c;

    public i0(d1 serializer, d50.a coordinatorProducer, Function0 produceFile) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinatorProducer, "coordinatorProducer");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        this.f19679a = serializer;
        this.f19680b = coordinatorProducer;
        this.f19681c = produceFile;
    }
}
