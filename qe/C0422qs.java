package qe;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: qe.qs, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0422qs implements Iterator<String> {
    public String UU;
    public boolean bU;
    final /* synthetic */ EW gU;
    public final Iterator<C0265Xv> kU;

    public C0422qs(EW ew) throws IOException {
        C0378lv c0378lv;
        this.gU = ew;
        C0501yv c0501yv = ew.vU;
        synchronized (c0501yv) {
            c0501yv.PWU();
            c0378lv = new C0378lv(c0501yv);
        }
        this.kU = c0378lv;
    }

    public static int[] QU(byte[] bArr) {
        int length = bArr.length;
        int iUU = ZK.UU();
        int i = (iUU | 1651574957) & ((~iUU) | (~1651574957));
        int i2 = length % i;
        int length2 = bArr.length / i;
        int i3 = 1;
        while (i3 != 0) {
            int i4 = i2 ^ i3;
            i3 = (i2 & i3) << 1;
            i2 = i4;
        }
        int i5 = (454717952 ^ 1316512432) ^ 1432490162;
        int i6 = i2 + 8 > i ? (1702465890 | 1702465888) & ((~1702465890) | (~1702465888)) : 1;
        IntBuffer intBufferAllocate = IntBuffer.allocate(((length2 & i6) + (length2 | i6)) * 16);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int length3 = bArr.length;
        int iUU2 = KK.UU();
        int i7 = ((~674552512) & 1045199020) | ((~1045199020) & 674552512);
        int i8 = ((~i7) & iUU2) | ((~iUU2) & i7);
        int i9 = length3 / i8;
        for (int i10 = 0; i10 < i9; i10++) {
            intBufferAllocate.put(byteBufferWrap.getInt());
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i8);
        ByteBuffer byteBufferPut = byteBufferAllocate.put(byteBufferWrap);
        int i11 = (938990385 | 1346463933) & ((~938990385) | (~1346463933));
        byteBufferPut.put(((i11 | (-1740026868)) & ((~i11) | (~(-1740026868)))) == true ? (byte) 1 : (byte) 0).rewind();
        intBufferAllocate.put(byteBufferAllocate.getInt());
        intBufferAllocate.position(intBufferAllocate.capacity() - i5);
        long length4 = bArr.length;
        long j = ((~3887393634595579582L) & 166127377545003515L) | ((~166127377545003515L) & 3887393634595579582L);
        long j2 = length4 * ((j | 4016357724607915853L) & ((~j) | (~4016357724607915853L)));
        int iUU3 = Xe.UU();
        intBufferAllocate.put((int) (j2 >>> ((iUU3 | (-430314943)) & ((~iUU3) | (~(-430314943))))));
        intBufferAllocate.put((int) j2);
        return intBufferAllocate.array();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    private Object Rrz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2516:
                boolean z = true;
                if (this.UU == null) {
                    this.bU = false;
                    while (true) {
                        if (this.kU.hasNext()) {
                            C0265Xv next = this.kU.next();
                            try {
                                this.UU = ((InterfaceC0353jw) HV.Jdz(303856, next.gU[0])).qcU();
                            } catch (IOException unused) {
                            } finally {
                                next.close();
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3035:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                String str = this.UU;
                this.UU = null;
                this.bU = true;
                return str;
            case 4079:
                if (this.bU) {
                    this.kU.remove();
                    return null;
                }
                int iUU = C0333iU.UU();
                short s = (short) (((~429) & iUU) | ((~iUU) & 429));
                short sUU = (short) (C0333iU.UU() ^ 11486);
                int[] iArr = new int["\n}\u0007\n\u0012\u0002EG?\u0003\u0007\t\u0013\u0017\u000bF\u0016\u000e\"\u001fSU".length()];
                Xr xr = new Xr("\n}\u0007\n\u0012\u0002EG?\u0003\u0007\t\u0013\u0017\u000bF\u0016\u000e\"\u001fSU");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s2)) - sUU);
                    s2 = (s2 & 1) + (s2 | 1);
                }
                throw new IllegalStateException(new String(iArr, 0, s2));
            default:
                return null;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return ((Boolean) Rrz(64316, new Object[0])).booleanValue();
    }

    public Object mnz(int i, Object... objArr) {
        return Rrz(i, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.lang.String] */
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ String next() {
        return Rrz(33935, new Object[0]);
    }

    @Override // java.util.Iterator
    public void remove() {
        Rrz(431529, new Object[0]);
    }
}
