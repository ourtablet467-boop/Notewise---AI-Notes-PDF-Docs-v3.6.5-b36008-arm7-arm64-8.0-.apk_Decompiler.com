package f00;

import android.os.Parcel;
import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzck;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import na.di;
import na.fi;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements com.google.android.gms.common.api.internal.l, ma.b1, tc.y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18745c;

    public /* synthetic */ c(String str, int i11) {
        this.f18744b = i11;
        this.f18745c = str;
    }

    @Override // com.google.android.gms.common.api.internal.l
    public void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        di diVar = (di) ((fi) ((ih.e) obj).n());
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.mlkit.vision.docscan.ui.aidls.IDocumentScannerService");
        parcelObtain.writeString(this.f18745c);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            diVar.f30110a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain.recycle();
            parcelObtain2.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th2) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            throw th2;
        }
    }

    @Override // tc.y
    public Iterator c(com.google.android.gms.common.api.internal.n nVar, CharSequence charSequence) {
        return new tc.x(this, nVar, charSequence, 1);
    }

    public String toString() {
        switch (this.f18744b) {
            case 0:
                return this.f18745c;
            default:
                return super.toString();
        }
    }

    @Override // ma.b1
    public Object zza() {
        throw new zzck(this.f18745c);
    }
}
