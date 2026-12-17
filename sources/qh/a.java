package qh;

import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import lh.g;
import nh.c;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f36782c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f36783a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36784b = "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile";

    @Override // lh.g
    public final String a() {
        return "en";
    }

    @Override // lh.g
    public final String b() {
        return true != g() ? "play-services-mlkit-text-recognition" : "text-recognition";
    }

    @Override // lh.g
    public final Executor c() {
        return null;
    }

    @Override // lh.g
    public final int d() {
        return 1;
    }

    @Override // lh.g
    public final String e() {
        return this.f36784b;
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
        return "optional-module-text-latin";
    }

    @Override // lh.g
    public final boolean g() {
        return c.a(this.f36783a, "com.google.mlkit.dynamite.text.latin");
    }

    @Override // lh.g
    public final int h() {
        return g() ? 24317 : 24306;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null});
    }

    @Override // lh.g
    public final String i() {
        return true != g() ? "com.google.android.gms.vision.ocr" : "com.google.mlkit.dynamite.text.latin";
    }
}
