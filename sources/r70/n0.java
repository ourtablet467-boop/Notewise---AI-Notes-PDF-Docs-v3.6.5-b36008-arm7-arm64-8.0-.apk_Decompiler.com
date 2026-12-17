package r70;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f37872i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(int i11) {
        super(7);
        this.f37872i = i11;
    }

    @Override // r70.a
    public String d(Method method, int i11) {
        switch (this.f37872i) {
            case 1:
                Parameter parameter = method.getParameters()[i11];
                if (!parameter.isNamePresent()) {
                    return super.d(method, i11);
                }
                return "parameter '" + parameter.getName() + '\'';
            default:
                return super.d(method, i11);
        }
    }

    @Override // r70.a
    public final Object e(Method method, Class cls, Object obj, Object[] objArr) {
        switch (this.f37872i) {
            case 0:
                break;
        }
        return c1.l(method, cls, obj, objArr);
    }

    @Override // r70.a
    public final boolean f(Method method) {
        switch (this.f37872i) {
            case 0:
                break;
        }
        return method.isDefault();
    }
}
