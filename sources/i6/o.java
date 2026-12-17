package i6;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements q5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f23121b;

    public /* synthetic */ o(Context context) {
        this.f23121b = context;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // q5.b
    public q5.c j(n2.g0 configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Context context = this.f23121b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = (String) configuration.f29678d;
        kb.d callback = (kb.d) configuration.f29679e;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (callback == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.");
        }
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        Intrinsics.checkNotNullParameter(new n2.g0(context, str, callback, true, true), "configuration");
        return new r5.h(context, str, callback, true, true);
    }
}
