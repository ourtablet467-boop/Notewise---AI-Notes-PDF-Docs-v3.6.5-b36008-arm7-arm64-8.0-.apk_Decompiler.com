package xg;

import android.text.TextUtils;
import com.google.android.gms.internal.p000firebaseauthapi.e9;
import java.util.Arrays;
import java.util.EnumMap;
import ko.h;
import p9.e0;
import yg.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f45254b;

    static {
        new EnumMap(zg.a.class);
        new EnumMap(zg.a.class);
    }

    public c(String str) {
        e0.a("One of cloud model name and base model cannot be empty", !TextUtils.isEmpty(str));
        this.f45253a = str;
        this.f45254b = i.f46367b;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (!e0.k(this.f45253a, cVar.f45253a) || !e0.k(null, null) || !e0.k(this.f45254b, cVar.f45254b)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f45253a, null, this.f45254b});
    }

    public final String toString() {
        e9 e9Var = new e9(21);
        h hVar = new h(7);
        ((h) e9Var.f5128d).f26575e = hVar;
        hVar.f26574d = this.f45253a;
        hVar.f26573c = "modelName";
        int i11 = 7;
        h hVar2 = new h(i11);
        hVar.f26575e = hVar2;
        hVar2.f26574d = null;
        hVar2.f26573c = "baseModel";
        h hVar3 = new h(i11);
        hVar2.f26575e = hVar3;
        e9Var.f5128d = hVar3;
        hVar3.f26574d = this.f45254b;
        hVar3.f26573c = "modelType";
        return e9Var.toString();
    }
}
