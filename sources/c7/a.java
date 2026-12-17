package c7;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4143c;

    public /* synthetic */ a(Object obj, int i11) {
        this.f4142b = i11;
        this.f4143c = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String t(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append('\n');
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
                throw th2;
            }
        }
        try {
            bufferedReader.close();
        } catch (Exception unused2) {
        }
        return sb2.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f4142b) {
            case 0:
                ((HttpURLConnection) this.f4143c).disconnect();
                break;
            default:
                ((z10.a) this.f4143c).close();
                break;
        }
    }

    public String s() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f4143c;
        boolean z5 = false;
        try {
            try {
                if (httpURLConnection.getResponseCode() / 100 == 2) {
                    z5 = true;
                }
            } catch (NullPointerException e10) {
                e = e10;
            }
        } catch (IOException unused) {
        }
        if (z5) {
            return null;
        }
        try {
            return "Unable to fetch " + httpURLConnection.getURL() + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + t(httpURLConnection);
        } catch (IOException e11) {
            e = e11;
        }
        f7.c.c("get error failed ", e);
        return e.getMessage();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public byte[] u() throws IOException {
        int i11;
        RandomAccessFile randomAccessFile = ((z10.a) this.f4143c).f47329b;
        int i12 = 0;
        try {
            i11 = randomAccessFile.read();
            if (i11 == -1) {
                i11 = 0;
            } else if ((i11 & 128) != 0) {
                i11 &= 127;
                int i13 = 7;
                while (true) {
                    if (i13 < 32) {
                        int i14 = randomAccessFile.read();
                        if (i14 == -1) {
                            throw new IllegalStateException();
                        }
                        i11 |= (i14 & 127) << i13;
                        if ((i14 & 128) == 0) {
                            break;
                        }
                        i13 += 7;
                    } else {
                        while (true) {
                            if (i13 >= 64) {
                                throw new IllegalStateException();
                            }
                            int i15 = randomAccessFile.read();
                            if (i15 == -1) {
                                throw new IllegalStateException();
                            }
                            if ((i15 & 128) == 0) {
                                break;
                            }
                            i13 += 7;
                        }
                    }
                }
            }
        } catch (IOException unused) {
        }
        if (i11 >= 1) {
            byte[] bArr = new byte[i11];
            do {
                int i16 = randomAccessFile.read(bArr, i12, i11 - i12);
                i12 += i16;
                if (i16 == -1) {
                    break;
                }
            } while (i12 < i11);
            if (i12 == i11) {
                return bArr;
            }
        }
        return null;
    }
}
