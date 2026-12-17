package q50;

import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f36506c;

    public /* synthetic */ a0(Ref.ObjectRef objectRef, int i11) {
        this.f36505b = i11;
        this.f36506c = objectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) {
        switch (this.f36505b) {
            case 0:
                this.f36506c.element = obj;
                throw new AbortFlowException(this);
            default:
                this.f36506c.element = obj;
                throw new AbortFlowException(this);
        }
    }
}
