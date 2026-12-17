package v40;

import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends g implements FunctionBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42150b;

    public h(int i11, t40.c cVar) {
        super(cVar);
        this.f42150b = i11;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return this.f42150b;
    }

    @Override // v40.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strRenderLambdaToString = Reflection.renderLambdaToString(this);
        Intrinsics.checkNotNullExpressionValue(strRenderLambdaToString, "renderLambdaToString(...)");
        return strRenderLambdaToString;
    }
}
