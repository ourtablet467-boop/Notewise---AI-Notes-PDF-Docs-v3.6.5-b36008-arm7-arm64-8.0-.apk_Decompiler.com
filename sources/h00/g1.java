package h00;

import io.grpc.StatusException;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f21061g = Logger.getLogger(g1.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tc.a0 f21063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f21064c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StatusException f21066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21067f;

    public g1(long j11, tc.a0 a0Var) {
        this.f21062a = j11;
        this.f21063b = a0Var;
    }
}
