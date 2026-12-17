package yd;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f46197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f46200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f46201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vd.e f46202h;

    public a(String str, String str2, ArrayList arrayList, String str3, String str4, String str5, String str6, vd.e eVar) {
        this.f46195a = str;
        this.f46196b = str2;
        this.f46197c = arrayList;
        this.f46198d = str3;
        this.f46199e = str4;
        this.f46200f = str5;
        this.f46201g = str6;
        this.f46202h = eVar;
    }

    public static a a(Context context, u uVar, String str, String str2, ArrayList arrayList, vd.e eVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strD = uVar.d();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new a(str, str2, arrayList, strD, packageName, string, str3, eVar);
    }
}
