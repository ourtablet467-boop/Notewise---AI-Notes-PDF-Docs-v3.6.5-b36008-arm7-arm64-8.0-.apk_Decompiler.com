package r50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements q50.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p50.e f37742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37743c;

    public l(p50.e eVar, int i11) {
        this.f37742b = eVar;
        this.f37743c = i11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (n50.e0.C(r0) == r1) goto L21;
     */
    @Override // q50.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.Object r6, t40.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof r50.k
            if (r0 == 0) goto L13
            r0 = r7
            r50.k r0 = (r50.k) r0
            int r1 = r0.f37741d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37741d = r1
            goto L18
        L13:
            r50.k r0 = new r50.k
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f37739b
            u40.a r1 = u40.a.f40975b
            int r2 = r0.f37741d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            na.sc.b(r7)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            na.sc.b(r7)
            goto L4b
        L36:
            na.sc.b(r7)
            p40.w r7 = new p40.w
            int r2 = r5.f37743c
            r7.<init>(r2, r6)
            r0.f37741d = r4
            p50.e r6 = r5.f37742b
            java.lang.Object r6 = r6.c(r7, r0)
            if (r6 != r1) goto L4b
            goto L53
        L4b:
            r0.f37741d = r3
            java.lang.Object r6 = n50.e0.C(r0)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            o40.w r6 = o40.w.f31517a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: r50.l.c(java.lang.Object, t40.c):java.lang.Object");
    }
}
