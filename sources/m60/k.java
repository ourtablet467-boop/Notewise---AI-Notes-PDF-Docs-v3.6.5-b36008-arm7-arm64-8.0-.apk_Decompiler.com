package m60;

import java.io.IOException;
import kotlin.jvm.internal.Ref;
import l60.e0;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28539b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f28540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f28541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f28542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l60.j f28543f;

    public /* synthetic */ k(Ref.ObjectRef objectRef, e0 e0Var, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        this.f28540c = objectRef;
        this.f28543f = e0Var;
        this.f28541d = objectRef2;
        this.f28542e = objectRef3;
    }

    /* JADX WARN: Type inference failed for: r12v12, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v14, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v16, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v27, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r12v29, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r13v12, types: [T, java.lang.Long] */
    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.f28539b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue == 21589) {
                    if (jLongValue < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    l60.j jVar = this.f28543f;
                    byte b11 = jVar.readByte();
                    boolean z5 = (b11 & 1) == 1;
                    boolean z11 = (b11 & 2) == 2;
                    boolean z12 = (b11 & 4) == 4;
                    long j11 = z5 ? 5L : 1L;
                    if (z11) {
                        j11 += 4;
                    }
                    if (z12) {
                        j11 += 4;
                    }
                    if (jLongValue < j11) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z5) {
                        this.f28540c.element = Integer.valueOf(jVar.r0());
                    }
                    if (z11) {
                        this.f28541d.element = Integer.valueOf(jVar.r0());
                    }
                    if (z12) {
                        this.f28542e.element = Integer.valueOf(jVar.r0());
                    }
                }
                return w.f31517a;
            default:
                e0 e0Var = (e0) this.f28543f;
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 == 1) {
                    Ref.ObjectRef objectRef = this.f28540c;
                    if (objectRef.element != 0) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (jLongValue2 != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    objectRef.element = Long.valueOf(e0Var.s());
                    this.f28541d.element = Long.valueOf(e0Var.s());
                    this.f28542e.element = Long.valueOf(e0Var.s());
                }
                return w.f31517a;
        }
    }

    public /* synthetic */ k(l60.j jVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        this.f28543f = jVar;
        this.f28540c = objectRef;
        this.f28541d = objectRef2;
        this.f28542e = objectRef3;
    }
}
