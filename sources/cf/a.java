package cf;

import com.revenuecat.purchases.common.Dispatcher;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f4201c;

    public /* synthetic */ a(Throwable th2, int i11) {
        this.f4200b = i11;
        this.f4201c = th2;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f4200b) {
            case 0:
                Throwable th2 = this.f4201c;
                if (!(th2 instanceof OutOfMemoryError)) {
                    throw new RuntimeException("Internal error in Cloud Firestore (26.3.0).", th2);
                }
                OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (26.3.0) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
                outOfMemoryError.initCause(th2);
                throw outOfMemoryError;
            default:
                Dispatcher.enqueue$lambda$3$lambda$2$lambda$1(this.f4201c);
                return;
        }
    }
}
