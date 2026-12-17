package h6;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f22128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y.h f22129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f22130e;

    public /* synthetic */ t(AtomicBoolean atomicBoolean, y.h hVar, Function0 function0, int i11) {
        this.f22127b = i11;
        this.f22128c = atomicBoolean;
        this.f22129d = hVar;
        this.f22130e = function0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22127b) {
            case 0:
                y.h hVar = this.f22129d;
                Function0 function0 = this.f22130e;
                if (!this.f22128c.get()) {
                    try {
                        hVar.a(function0.invoke());
                    } catch (Throwable th2) {
                        hVar.c(th2);
                        return;
                    }
                }
                break;
            default:
                y.h hVar2 = this.f22129d;
                Function0 function1 = this.f22130e;
                if (!this.f22128c.get()) {
                    try {
                        hVar2.a(function1.invoke());
                    } catch (Throwable th3) {
                        hVar2.c(th3);
                    }
                }
                break;
        }
    }
}
