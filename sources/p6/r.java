package p6;

import kotlin.jvm.internal.Intrinsics;
import na.fb;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f34401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34402d;

    public /* synthetic */ r(int i11, String str, long j11) {
        this.f34400b = i11;
        this.f34401c = j11;
        this.f34402d = str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f34400b) {
            case 0:
                long j11 = this.f34401c;
                String str = this.f34402d;
                p5.a _connection = (p5.a) obj;
                Intrinsics.checkNotNullParameter(_connection, "_connection");
                p5.c cVarP0 = _connection.P0("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    cVarP0.c(1, j11);
                    cVarP0.a0(2, str);
                    cVarP0.H0();
                    int iA = fb.a(_connection);
                    cVarP0.close();
                    return Integer.valueOf(iA);
                } catch (Throwable th2) {
                    cVarP0.close();
                    throw th2;
                }
            default:
                long j12 = this.f34401c;
                String str2 = this.f34402d;
                p5.a _connection2 = (p5.a) obj;
                Intrinsics.checkNotNullParameter(_connection2, "_connection");
                p5.c cVarP1 = _connection2.P0("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
                try {
                    cVarP1.c(1, j12);
                    cVarP1.a0(2, str2);
                    cVarP1.H0();
                    cVarP1.close();
                    return w.f31517a;
                } catch (Throwable th3) {
                    cVarP1.close();
                    throw th3;
                }
        }
    }
}
