package dl;

import com.huawei.hms.network.embedded.c4;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import la.d8;
import p40.a0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends Lambda implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f17012c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(m mVar, int i11) {
        super(0);
        this.f17011b = i11;
        this.f17012c = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f17011b) {
            case 0:
                StringBuilder sb2 = new StringBuilder("onesignal/");
                m mVar = this.f17012c;
                sb2.append(mVar.f17013e.getSdkBase());
                sb2.append(c4.f11942n);
                sb2.append(mVar.f17013e.getSdkBaseVersion());
                return a0.d(new o40.h(com.onesignal.core.internal.http.impl.b.HTTP_SDK_VERSION_HEADER_KEY, sb2.toString()));
            default:
                m mVar2 = this.f17012c;
                Map map = (Map) mVar2.f17014f.getValue();
                f fVar = mVar2.f17013e;
                return d8.a(map, fVar.getAppIdForHeaders(), fVar.getApiBaseUrl(), fVar.isOtelExporterLoggingEnabled());
        }
    }
}
