package p2;

import android.net.Uri;
import androidx.media3.datasource.UdpDataSource$UdpDataSourceException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f34161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DatagramPacket f34162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Uri f34163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DatagramSocket f34164j;
    public MulticastSocket k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InetAddress f34165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34166m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f34167n;

    public q() {
        super(true);
        this.f34160f = 8000;
        byte[] bArr = new byte[2000];
        this.f34161g = bArr;
        this.f34162h = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // p2.f
    public final void close() {
        this.f34163i = null;
        MulticastSocket multicastSocket = this.k;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f34165l;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.k = null;
        }
        DatagramSocket datagramSocket = this.f34164j;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f34164j = null;
        }
        this.f34165l = null;
        this.f34167n = 0;
        if (this.f34166m) {
            this.f34166m = false;
            b();
        }
    }

    @Override // p2.f
    public final Uri getUri() {
        return this.f34163i;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // p2.f
    public final long m(h hVar) throws UdpDataSource$UdpDataSourceException {
        Uri uri = hVar.f34116a;
        this.f34163i = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f34163i.getPort();
        f();
        try {
            this.f34165l = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f34165l, port);
            if (this.f34165l.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.k = multicastSocket;
                multicastSocket.joinGroup(this.f34165l);
                this.f34164j = this.k;
            } else {
                this.f34164j = new DatagramSocket(inetSocketAddress);
            }
            this.f34164j.setSoTimeout(this.f34160f);
            this.f34166m = true;
            g(hVar);
            return -1L;
        } catch (IOException e10) {
            throw new UdpDataSource$UdpDataSourceException(e10, 2001);
        } catch (SecurityException e11) {
            throw new UdpDataSource$UdpDataSourceException(e11, 2006);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // k2.k
    public final int read(byte[] bArr, int i11, int i12) throws UdpDataSource$UdpDataSourceException {
        if (i12 == 0) {
            return 0;
        }
        int i13 = this.f34167n;
        DatagramPacket datagramPacket = this.f34162h;
        if (i13 == 0) {
            try {
                DatagramSocket datagramSocket = this.f34164j;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f34167n = length;
                a(length);
            } catch (SocketTimeoutException e10) {
                throw new UdpDataSource$UdpDataSourceException(e10, 2002);
            } catch (IOException e11) {
                throw new UdpDataSource$UdpDataSourceException(e11, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i14 = this.f34167n;
        int i15 = length2 - i14;
        int iMin = Math.min(i14, i12);
        System.arraycopy(this.f34161g, i15, bArr, i11, iMin);
        this.f34167n -= iMin;
        return iMin;
    }
}
