package l10;

import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f26914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f26915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f26916d;

    public i(j jVar, f fVar, g gVar) {
        this.f26916d = jVar;
        this.f26914b = fVar;
        this.f26915c = gVar;
        jVar.f26918b.c(this, gVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.f26915c.f26912e = true;
        h hVar = this.f26916d.f26918b;
        hVar.getClass();
        m10.c cVarB = hVar.b(this);
        try {
            hVar.f28264b.remove(cVarB);
            hVar.d(cVarB);
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            for (int i11 = 0; i11 < stackTrace.length; i11++) {
                StackTraceElement stackTraceElement = stackTrace[i11];
                if (stackTraceElement.getClassName().equals(i.class.getName()) && stackTraceElement.getMethodName().equals("close")) {
                    int i12 = i11 + 2;
                    int i13 = i11 + 1;
                    if (i13 < stackTrace.length) {
                        StackTraceElement stackTraceElement2 = stackTrace[i13];
                        if (stackTraceElement2.getClassName().equals("kotlin.jdk7.AutoCloseableKt") && stackTraceElement2.getMethodName().equals("closeFinally") && i12 < stackTrace.length) {
                            i12 = i11 + 3;
                        }
                    }
                    if (stackTrace[i12].getMethodName().equals("invokeSuspend")) {
                        i12++;
                    }
                    if (i12 < stackTrace.length) {
                        StackTraceElement stackTraceElement3 = stackTrace[i12];
                        if (stackTraceElement3.getClassName().equals("kotlin.coroutines.jvm.internal.BaseContinuationImpl") && stackTraceElement3.getMethodName().equals("resumeWith")) {
                            throw new AssertionError("Attempting to close a Scope created by Context.makeCurrent from inside a Kotlin coroutine. This is not allowed. Use Context.asContextElement provided by opentelemetry-extension-kotlin instead of makeCurrent.");
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (Thread.currentThread().getId() != this.f26915c.f26910c) {
                throw new IllegalStateException(q.j("Thread [", this.f26915c.f26909b, "] opened scope, but thread [", Thread.currentThread().getName(), "] closed it"), this.f26915c);
            }
            this.f26914b.close();
        } catch (Throwable th2) {
            hVar.d(cVarB);
            throw th2;
        }
    }

    public final String toString() {
        String message = this.f26915c.getMessage();
        return message != null ? message : super.toString();
    }
}
