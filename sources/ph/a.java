package ph;

import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import lh.g;
import nh.c;
import p9.e0;
import v00.EMc.BQOEwofRsxA;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f35456a = new AtomicReference();

    @Override // lh.g
    public final String a() {
        return "ko";
    }

    @Override // lh.g
    public final String b() {
        return true != g() ? BQOEwofRsxA.ICejm : "text-recognition-korean";
    }

    @Override // lh.g
    public final Executor c() {
        return null;
    }

    @Override // lh.g
    public final int d() {
        return 5;
    }

    @Override // lh.g
    public final String e() {
        return "taser_tflite_gocrkorean_and_latin_mbv2_aksara_layout_gcn_mobile";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return e0.k(null, null);
        }
        return false;
    }

    @Override // lh.g
    public final String f() {
        return "optional-module-text-korean";
    }

    @Override // lh.g
    public final boolean g() {
        return c.a(this.f35456a, "com.google.mlkit.dynamite.text.korean");
    }

    @Override // lh.g
    public final int h() {
        return g() ? 24319 : 24333;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null});
    }

    @Override // lh.g
    public final String i() {
        return true != g() ? "com.google.android.gms.mlkit_ocr_korean" : "com.google.mlkit.dynamite.text.korean";
    }
}
