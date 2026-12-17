package g60;

import android.text.TextUtils;
import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzck;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import ma.b1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class u implements b1, n1.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f20348b;

    public /* synthetic */ u(String str, byte b11) {
        this.f20348b = str;
    }

    public static CharSequence f(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // n1.o
    public boolean a(CharSequence charSequence, int i11, int i12, n1.u uVar) {
        if (!TextUtils.equals(charSequence.subSequence(i11, i12), this.f20348b)) {
            return true;
        }
        uVar.f29618c = (uVar.f29618c & 3) | 4;
        return false;
    }

    public void b(StringBuilder sb2, Iterator it) {
        try {
            if (it.hasNext()) {
                sb2.append(f(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) this.f20348b);
                    sb2.append(f(it.next()));
                }
            }
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public void c(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void d(String message, Exception throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public String e(Collection collection) {
        Iterator it = collection.iterator();
        StringBuilder sb2 = new StringBuilder();
        b(sb2, it);
        return sb2.toString();
    }

    @Override // ma.b1
    public Object zza() {
        throw new zzck(this.f20348b);
    }

    public u(String discriminator, int i11) {
        switch (i11) {
            case 4:
                discriminator.getClass();
                this.f20348b = discriminator;
                break;
            default:
                Intrinsics.checkNotNullParameter(discriminator, "discriminator");
                this.f20348b = discriminator;
                break;
        }
    }

    @Override // n1.o
    public Object getResult() {
        return this;
    }
}
