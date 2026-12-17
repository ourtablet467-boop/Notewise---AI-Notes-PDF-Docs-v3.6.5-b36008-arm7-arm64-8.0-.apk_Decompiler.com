package l10;

import java.lang.ref.Reference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import jo.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements b, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f26917c = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f26918b;

    public j() {
        m mVar = m.f26925b;
        this.f26918b = new h(new ConcurrentHashMap());
    }

    public static AssertionError i(g gVar) {
        AssertionError assertionError = new AssertionError("Thread [" + gVar.f26909b + "] opened a scope of " + gVar.f26911d + " here:");
        assertionError.setStackTrace(gVar.getStackTrace());
        return assertionError;
    }

    @Override // l10.b
    public final f b(a aVar) {
        int i11;
        f fVarB = m.f26925b.b(aVar);
        g gVar = new g(aVar);
        StackTraceElement[] stackTrace = gVar.getStackTrace();
        for (int i12 = 0; i12 < stackTrace.length; i12++) {
            StackTraceElement stackTraceElement = stackTrace[i12];
            if (stackTraceElement.getClassName().equals(a.class.getName()) && stackTraceElement.getMethodName().equals("makeCurrent") && (i11 = i12 + 2) < stackTrace.length) {
                StackTraceElement stackTraceElement2 = stackTrace[i11];
                if (stackTraceElement2.getClassName().equals("kotlin.coroutines.jvm.internal.BaseContinuationImpl") && stackTraceElement2.getMethodName().equals("resumeWith")) {
                    throw new AssertionError("Attempting to call Context.makeCurrent from inside a Kotlin coroutine. This is not allowed. Use Context.asContextElement provided by opentelemetry-extension-kotlin instead of makeCurrent.");
                }
            }
        }
        int i13 = 1;
        while (i13 < stackTrace.length) {
            String className = stackTrace[i13].getClassName();
            if (!className.startsWith("io.opentelemetry.api.") && !className.startsWith("io.opentelemetry.sdk.testing.context.SettableContextStorageProvider") && !className.startsWith("io.opentelemetry.context.")) {
                break;
            }
            i13++;
        }
        gVar.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i13, stackTrace.length));
        return new i(this, fVarB, gVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        h hVar;
        while (true) {
            hVar = this.f26918b;
            Reference referencePoll = hVar.poll();
            if (referencePoll == null) {
                break;
            } else {
                hVar.f28264b.remove(referencePoll);
            }
        }
        ConcurrentHashMap concurrentHashMap = hVar.f26913e;
        List list = (List) concurrentHashMap.values().stream().filter(new t(5)).collect(Collectors.toList());
        concurrentHashMap.clear();
        if (list.isEmpty()) {
            return;
        }
        if (list.size() > 1) {
            Level level = Level.SEVERE;
            Logger logger = f26917c;
            logger.log(level, "Multiple scopes leaked - first will be thrown as an error.");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                logger.log(Level.SEVERE, "Scope leaked", (Throwable) i((g) it.next()));
            }
        }
        throw i((g) list.get(0));
    }

    @Override // l10.b
    public final a current() {
        return m.f26925b.current();
    }
}
