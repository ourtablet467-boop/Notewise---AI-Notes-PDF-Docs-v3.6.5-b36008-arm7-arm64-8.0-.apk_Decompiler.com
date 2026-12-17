package k8;

import androidx.graphics.surface.JniBindings;
import androidx.graphics.surface.SurfaceControlCompat$TransactionCompletedListener;
import androidx.hardware.SyncFenceV19;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements SurfaceControlCompat$TransactionCompletedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f26007b;

    public m(ArrayList arrayList) {
        this.f26006a = 1;
        this.f26007b = arrayList;
    }

    public void a(l lVar) {
        if (this.f26007b == null) {
            this.f26007b = new ArrayList();
        }
        for (int i11 = 0; i11 < this.f26007b.size(); i11++) {
            if (((l) this.f26007b.get(i11)).f25993a.f26014b > lVar.f25993a.f26014b) {
                this.f26007b.add(i11, lVar);
                return;
            }
        }
        this.f26007b.add(lVar);
    }

    public void b(m mVar) {
        if (mVar.f26007b == null) {
            return;
        }
        if (this.f26007b == null) {
            this.f26007b = new ArrayList(mVar.f26007b.size());
        }
        ArrayList arrayList = mVar.f26007b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            a((l) obj);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // androidx.graphics.surface.SurfaceControlCompat$TransactionCompletedListener
    public void onTransactionCompleted(long j11) {
        d50.a aVar;
        ArrayList arrayList = this.f26007b;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            while (true) {
                if (i11 >= size) {
                    this.f26007b.clear();
                    return;
                }
                Object obj = arrayList.get(i11);
                i11++;
                y1.f fVar = (y1.f) obj;
                androidx.graphics.surface.a aVar2 = fVar.f45818a;
                d50.a aVar3 = fVar.f45819b;
                synchronized (aVar2) {
                    try {
                        aVar = aVar2.f981b;
                        aVar2.f981b = aVar3;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (aVar != null) {
                    aVar.invoke(new a2.e(new SyncFenceV19(JniBindings.f977a.nGetPreviousReleaseFenceFd(aVar2.f980a.f983a, j11))));
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f26006a) {
            case 0:
                if (this.f26007b == null) {
                    return "";
                }
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = this.f26007b;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    sb2.append(((l) obj).toString());
                    sb2.append('\n');
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public m() {
        this.f26006a = 0;
        this.f26007b = null;
    }
}
