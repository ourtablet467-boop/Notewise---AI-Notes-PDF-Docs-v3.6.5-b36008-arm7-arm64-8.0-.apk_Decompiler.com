package h5;

import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements q50.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f21958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q50.i f21959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f21960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f21961e;

    public t0(Ref.ObjectRef objectRef, q50.i iVar, String[] strArr, int[] iArr) {
        this.f21958b = objectRef;
        this.f21959c = iVar;
        this.f21960d = strArr;
        this.f21961e = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r6.c(r15, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r6.c(r15, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        r14 = r14;
        r14 = r14;
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // q50.i
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(int[] r14, t40.c r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof h5.s0
            if (r0 == 0) goto L13
            r0 = r15
            h5.s0 r0 = (h5.s0) r0
            int r1 = r0.f21957e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21957e = r1
            goto L18
        L13:
            h5.s0 r0 = new h5.s0
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f21955c
            u40.a r1 = u40.a.f40975b
            int r2 = r0.f21957e
            kotlin.jvm.internal.Ref$ObjectRef r3 = r13.f21958b
            r4 = 1
            r4 = 2
            r5 = 4
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            goto L33
        L2b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L33:
            int[] r14 = r0.f21954b
            na.sc.b(r15)
            goto L96
        L39:
            na.sc.b(r15)
            T r15 = r3.element
            java.lang.String[] r2 = r13.f21960d
            q50.i r6 = r13.f21959c
            if (r15 != 0) goto L53
            java.util.Set r15 = p40.i.A(r2)
            r0.f21954b = r14
            r0.f21957e = r5
            java.lang.Object r15 = r6.c(r15, r0)
            if (r15 != r1) goto L96
            goto L95
        L53:
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            int r5 = r2.length
            r7 = 1
            r7 = 0
            r8 = r7
        L5c:
            if (r7 >= r5) goto L81
            r9 = r2[r7]
            int r10 = r8 + 1
            T r11 = r3.element
            if (r11 == 0) goto L79
            int[] r11 = (int[]) r11
            int[] r12 = r13.f21961e
            r8 = r12[r8]
            r11 = r11[r8]
            r8 = r14[r8]
            if (r11 == r8) goto L75
            r15.add(r9)
        L75:
            int r7 = r7 + 1
            r8 = r10
            goto L5c
        L79:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Required value was null."
            r14.<init>(r15)
            throw r14
        L81:
            boolean r2 = r15.isEmpty()
            if (r2 != 0) goto L96
            java.util.Set r15 = p40.p.X(r15)
            r0.f21954b = r14
            r0.f21957e = r4
            java.lang.Object r15 = r6.c(r15, r0)
            if (r15 != r1) goto L96
        L95:
            return r1
        L96:
            r3.element = r14
            o40.w r14 = o40.w.f31517a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.t0.c(int[], t40.c):java.lang.Object");
    }
}
