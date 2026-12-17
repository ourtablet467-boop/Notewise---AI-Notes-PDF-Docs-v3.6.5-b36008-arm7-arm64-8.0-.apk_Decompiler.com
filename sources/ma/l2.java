package ma;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Pattern;
import rs.tYZV.rDwfgPvJwavdOj;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class l2 implements Closeable, Flushable {
    public static final Pattern k = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f28801l = new String[128];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringWriter f28802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f28803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f28805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f28807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f28810j;

    public l2(StringWriter stringWriter) {
        int[] iArr = new int[32];
        this.f28803c = iArr;
        boolean z5 = false;
        this.f28804d = 0;
        if (iArr.length == 0) {
            this.f28803c = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f28803c;
        int i11 = this.f28804d;
        this.f28804d = i11 + 1;
        iArr2[i11] = 6;
        this.f28809i = 2;
        this.f28802b = stringWriter;
        x xVar = x.f29090d;
        Objects.requireNonNull(xVar);
        String str = xVar.f29091a;
        this.f28805e = xVar;
        this.f28807g = ",";
        if (xVar.f29093c) {
            this.f28806f = ": ";
            if (str.isEmpty()) {
                this.f28807g = ", ";
            }
        } else {
            this.f28806f = ":";
        }
        if (str.isEmpty() && xVar.f29092b.isEmpty()) {
            z5 = true;
        }
        this.f28808h = z5;
    }

    public final void A() throws IOException {
        if (this.f28810j != null) {
            int iS = s();
            if (iS == 5) {
                this.f28802b.write(this.f28807g);
            } else if (iS != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            w();
            this.f28803c[this.f28804d - 1] = 4;
            z(this.f28810j);
            this.f28810j = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f28802b.close();
        int i11 = this.f28804d;
        if (i11 > 1 || (i11 == 1 && this.f28803c[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f28804d = 0;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.f28804d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f28802b.flush();
    }

    public final int s() {
        int i11 = this.f28804d;
        if (i11 != 0) {
            return this.f28803c[i11 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void t(int i11, int i12, char c8) throws IOException {
        int iS = s();
        if (iS != i12 && iS != i11) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.f28810j;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.f28804d--;
        if (iS == i12) {
            w();
        }
        this.f28802b.write(c8);
    }

    public final void u() throws IOException {
        int iS = s();
        if (iS == 1) {
            this.f28803c[this.f28804d - 1] = 2;
            w();
            return;
        }
        StringWriter stringWriter = this.f28802b;
        if (iS == 2) {
            stringWriter.append((CharSequence) this.f28807g);
            w();
        } else {
            if (iS == 4) {
                stringWriter.append((CharSequence) this.f28806f);
                this.f28803c[this.f28804d - 1] = 5;
                return;
            }
            if (iS != 6) {
                if (iS != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f28809i != 1) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f28803c[this.f28804d - 1] = 7;
        }
    }

    public final void w() throws IOException {
        if (this.f28808h) {
            return;
        }
        x xVar = this.f28805e;
        String str = xVar.f29091a;
        StringWriter stringWriter = this.f28802b;
        stringWriter.write(str);
        int i11 = this.f28804d;
        for (int i12 = 1; i12 < i11; i12++) {
            stringWriter.write(xVar.f29092b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public final void z(String str) throws IOException {
        String str2;
        StringWriter stringWriter = this.f28802b;
        stringWriter.write(34);
        int length = str.length();
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = f28801l[cCharAt];
                if (str2 != null) {
                    if (i12 < i11) {
                        stringWriter.write(str, i12, i11 - i12);
                    }
                    stringWriter.write(str2);
                    i12 = i13;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i12 < i11) {
                    stringWriter.write(str, i12, i11 - i12);
                }
                stringWriter.write(str2);
                i12 = i13;
            }
            i11 = i13;
        }
        if (i12 < length) {
            stringWriter.write(str, i12, length - i12);
        }
        stringWriter.write(34);
    }

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f28801l[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f28801l;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = rDwfgPvJwavdOj.YHIKNVk;
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }
}
