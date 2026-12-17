package i6;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends v40.i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ boolean f23109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f23110c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, t40.c cVar) {
        super(2, cVar);
        this.f23110c = context;
    }

    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        l lVar = new l(this.f23110c, cVar);
        lVar.f23109b = ((Boolean) obj).booleanValue();
        return lVar;
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        l lVar = (l) create(bool, (t40.c) obj2);
        o40.w wVar = o40.w.f31517a;
        lVar.invokeSuspend(wVar);
        return wVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        u40.a aVar = u40.a.f40975b;
        sc.b(obj);
        q6.h.a(this.f23110c, RescheduleReceiver.class, this.f23109b);
        return o40.w.f31517a;
    }
}
