package am;

import android.content.Context;
import android.os.Handler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f424c;

    public /* synthetic */ h(p pVar, int i11) {
        this.f423b = i11;
        this.f424c = pVar;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, o40.e] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, o40.e] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f423b) {
            case 0:
                return new e(this.f424c);
            case 1:
                p pVar = this.f424c;
                a aVar = v.f484a;
                Context context = pVar.f466b;
                Intrinsics.checkNotNullParameter(context, "context");
                v vVar = v.f485b;
                if (vVar == null) {
                    synchronized (aVar) {
                        try {
                            vVar = v.f485b;
                            if (vVar == null) {
                                vVar = new v();
                                v.f485b = vVar;
                                Intrinsics.checkNotNullExpressionValue(context.getSharedPreferences("com.skydoves.balloon", 0), "getSharedPreferences(...)");
                                break;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return vVar;
            default:
                p pVar2 = this.f424c;
                pVar2.f471g = false;
                pVar2.f469e.dismiss();
                pVar2.f470f.dismiss();
                ((Handler) pVar2.f473i.getValue()).removeCallbacks((e) pVar2.f474j.getValue());
                return o40.w.f31517a;
        }
    }
}
